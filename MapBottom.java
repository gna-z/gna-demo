package com.sxt;

//此类为底层地图，绘制游戏相关组件

import java.awt.*;

public class MapBottom {

    BottomRay bottomRay=new BottomRay();
    BottomNum bottomNum=new BottomNum();

    {
    bottomRay.newRay();
    bottomNum.newNum();
    }

    //重置游戏
    void reGame(){
        for(int i=1;i<=GameUtil.MAP_W;i++){
            for (int j=1;j<=GameUtil.MAP_H;j++){
                GameUtil.DATA_BOTTOM[i][j]=0;
            }
        }
        bottomRay.newRay();
        bottomNum.newNum();
    }


    //绘制方法
    void paintSelf(Graphics g){
        g.setColor(Color.red);

        //画竖线
        for(int i=0;i<=GameUtil.MAP_W;i++){
            g.drawLine(GameUtil.OFFSET+i*GameUtil.SQUARE_LENGTH,
                    3*GameUtil.OFFSET,
                    GameUtil.OFFSET+i*GameUtil.SQUARE_LENGTH,
                    3*GameUtil.OFFSET+GameUtil.MAP_H*GameUtil.SQUARE_LENGTH);

        //画横线
        for(int j=0;j<=GameUtil.MAP_H;j++){
             g.drawLine(GameUtil.OFFSET,
                     3*GameUtil.OFFSET+j*GameUtil.SQUARE_LENGTH,
                     GameUtil.OFFSET+GameUtil.MAP_W*GameUtil.SQUARE_LENGTH,
                     3*GameUtil.OFFSET+j*GameUtil.SQUARE_LENGTH);
            }

        for(int k=1;k<=GameUtil.MAP_W;k++){
            for(int n=1;n<=GameUtil.MAP_H;n++){
                //雷
                if(GameUtil.DATA_BOTTOM[k][n]==-1){
                g.drawImage(GameUtil.lei,
                        GameUtil.OFFSET+(k-1)*GameUtil.SQUARE_LENGTH+1,
                        GameUtil.OFFSET*3+(n-1)*GameUtil.SQUARE_LENGTH+1,
                        GameUtil.SQUARE_LENGTH-2,
                        GameUtil.SQUARE_LENGTH-2,
                        null);
                }
                //数字
                if(GameUtil.DATA_BOTTOM[k][n]>+0){
                    g.drawImage(GameUtil.images[GameUtil.DATA_BOTTOM[k][n]],
                            GameUtil.OFFSET+(k-1)*GameUtil.SQUARE_LENGTH+1,
                            GameUtil.OFFSET*3+(n-1)*GameUtil.SQUARE_LENGTH+1,
                            GameUtil.SQUARE_LENGTH-2,
                            GameUtil.SQUARE_LENGTH-2,
                            null);
                }
            }
        }

        }
        switch(GameUtil.state){
            case 0:
                g.drawImage(GameUtil.smile,
                        GameUtil.OFFSET+GameUtil.SQUARE_LENGTH*(GameUtil.MAP_W/2),
                        GameUtil.OFFSET,
                        null);
                break;
            case 1:
                g.drawImage(GameUtil.win,
                        GameUtil.OFFSET+GameUtil.SQUARE_LENGTH*(GameUtil.MAP_W/2),
                        GameUtil.OFFSET,
                        null);
                break;
            case 2:
                g.drawImage(GameUtil.die,
                        GameUtil.OFFSET+GameUtil.SQUARE_LENGTH*(GameUtil.MAP_W/2),
                        GameUtil.OFFSET,
                        null);
                break;
        }



    }
}