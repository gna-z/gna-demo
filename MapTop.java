package com.sxt;
//顶层地图类 绘制顶层组件  判断逻辑

import java.awt.*;

public class MapTop {

    //格子位置
    int temp_x;
    int temp_y;

    //重置游戏
    void reGame(){
        for(int i=1;i<=GameUtil.MAP_W;i++){
            for (int j=1;j<=GameUtil.MAP_H;j++){
                GameUtil.DATA_TOP[i][j]=0;
            }
        }
    }

    //判断逻辑
    void logic() {

        temp_x=0;
        temp_y=0;

        if(GameUtil.MOUSE_X>GameUtil.OFFSET&&GameUtil.MOUSE_Y>3*GameUtil.OFFSET) {
            temp_x = (GameUtil.MOUSE_X - GameUtil.OFFSET) / GameUtil.SQUARE_LENGTH + 1;
            temp_y = (GameUtil.MOUSE_Y - GameUtil.OFFSET * 3) / GameUtil.SQUARE_LENGTH + 1;
        }

        if(temp_x>=1&&temp_x<=GameUtil.MAP_W
            &&temp_y>=1&&temp_y<=GameUtil.MAP_H){
            //左键.覆盖则翻开
            if (GameUtil.LEFT) {
                if(GameUtil.DATA_TOP[temp_x][temp_y]==0){
                    GameUtil.DATA_TOP[temp_x][temp_y]=-1;
                }
                spaceOpen(temp_x,temp_y);
                GameUtil.LEFT = false;
            }
            //右键
            if (GameUtil.RIGHT)  {
                //覆盖则插旗
                if(GameUtil.DATA_TOP[temp_x][temp_y]==0){
                    GameUtil.DATA_TOP[temp_x][temp_y]=1;
                }
                //插旗则取消
                else if(GameUtil.DATA_TOP[temp_x][temp_y]==1){
                    GameUtil.DATA_TOP[temp_x][temp_y]=0;
                }
                else if (GameUtil.DATA_TOP[temp_x][temp_y]==-1) {
                    numOpen(temp_x,temp_y);
                }
                GameUtil.RIGHT = false;
            }
        }
        boom();
        victory();
    }

    //数字翻开
    void numOpen(int x,int y){
        //记录旗数
        int count=0;
        if(GameUtil.DATA_BOTTOM[x][y]>0){
            for(int i=x-1;i<=x+1;i++) {
                for (int j = y - 1; j <= y + 1; j++) {
                    if (GameUtil.DATA_TOP[i][j] == 1) {
                        count++;
                    }
                }
            }
            if(count==GameUtil.DATA_BOTTOM[x][y]){
                for(int i=x-1;i<=x+1;i++) {
                    for (int j = y - 1; j <= y + 1; j++) {
                        if (GameUtil.DATA_TOP[i][j] != 1) {
                            GameUtil.DATA_TOP[i][j] = -1;
                        }
                    //必须在雷区当中
                        if (i >= 1 && j >= 1 && i <= GameUtil.MAP_W && j <= GameUtil.MAP_H) {
                            spaceOpen(i, j);
                        }
                    }
                }
            }
        }
    }

    //失败判定   true失败 false未失败
    boolean boom(){
        for(int i=1;i<=GameUtil.MAP_W;i++){
            for(int j=1;j<=GameUtil.MAP_H;j++){
                if(GameUtil.DATA_BOTTOM[i][j]==-1&&GameUtil.DATA_TOP[i][j]==-1){
                    GameUtil.state=2;
                    seeBoom();
                    return true;
                }
            }
        }
        return false;
    }
    //失败后显示所有的雷
    void seeBoom(){
        for(int i=1;i<=GameUtil.MAP_W;i++){
            for(int j=1;j<=GameUtil.MAP_H;j++){
                //雷，未插旗
                if(GameUtil.DATA_BOTTOM[i][j]==-1&&GameUtil.DATA_TOP[i][j]!=1){
                    GameUtil.DATA_TOP[i][j]=-1;
                }
                //不是雷，插旗
                if(GameUtil.DATA_BOTTOM[i][j]!=-1&&GameUtil.DATA_TOP[i][j]==1){
                    GameUtil.DATA_TOP[i][j]=2;
                }
                //雷，插旗
                if(GameUtil.DATA_BOTTOM[i][j]==-1&&GameUtil.DATA_TOP[i][j]==1){
                    GameUtil.DATA_TOP[i][j]=-1;
                }
            }
        }
    }
    //胜利判定 true胜利  false未胜利
    boolean victory(){
        //统计未打开格子数
        int count=0;
        for(int i=1;i<=GameUtil.MAP_W;i++){
            for(int j=1;j<=GameUtil.MAP_H;j++) {
                if(GameUtil.DATA_TOP[i][j]!=-1){
                    count++;
                }
            }
        }
        if(count==GameUtil.RAY_MAX){
            GameUtil.state=1;
            for(int i=1;i<=GameUtil.MAP_W;i++){
                for(int j=1;j<=GameUtil.MAP_H;j++) {
                    if(GameUtil.DATA_BOTTOM[i][j]==-1){
                        GameUtil.DATA_TOP[i][j]=1;
                    }
                }
            }
            return true;
        }
        return false;
    }


   //打开空格
   void spaceOpen(int x,int y){
        if(GameUtil.DATA_BOTTOM[x][y]==0){
            for(int i=x-1;i<=x+1;i++){
                for(int j=y-1;j<=y+1;j++){
                   if(GameUtil.DATA_TOP[i][j]!=-1){
                       GameUtil.DATA_TOP[i][j]=-1;
                       //递归
                       if(i>=1&&j>=1&&i<=GameUtil.MAP_W&&j<=GameUtil.MAP_H) {
                           spaceOpen(i, j);
                       }
                   }
                }
            }
        }
   }


   //绘制方法
    void paintSelf(Graphics g) {
        logic();

        for (int k = 1; k <= GameUtil.MAP_W; k++) {
            for (int n = 1; n <= GameUtil.MAP_H; n++) {
                //覆盖
                if (GameUtil.DATA_TOP[k][n] >= 0) {
                    g.drawImage(GameUtil.top,
                            GameUtil.OFFSET + (k - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.OFFSET * 3 + (n - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.SQUARE_LENGTH - 2,
                            GameUtil.SQUARE_LENGTH - 2,
                            null);
                }
                //插旗
                if (GameUtil.DATA_TOP[k][n] == 1) {
                    g.drawImage(GameUtil.flag,
                            GameUtil.OFFSET + (k - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.OFFSET * 3 + (n - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.SQUARE_LENGTH - 2,
                            GameUtil.SQUARE_LENGTH - 2,
                            null);
                }
                //插错旗
                if (GameUtil.DATA_TOP[k][n] == 2) {
                    g.drawImage(GameUtil.noflag,
                            GameUtil.OFFSET + (k - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.OFFSET * 3 + (n - 1) * GameUtil.SQUARE_LENGTH + 1,
                            GameUtil.SQUARE_LENGTH - 2,
                            GameUtil.SQUARE_LENGTH - 2,
                            null);
                }
            }

        }
    }
}
