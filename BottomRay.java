package com.sxt;

//初始化地雷
public class BottomRay {
    //存放坐标，该数组中相连两个数表示一个雷的坐标
     static int[] rays= new int[GameUtil.RAY_MAX*2];
    //地雷坐标
    int x,y;
    //是否放置
    boolean isPlace=true;

    //生成雷
    void newRay() {

        for(int i=0;i<GameUtil.RAY_MAX*2;i=i+2){
            x= (int) (Math.random()*GameUtil.MAP_W+1);
            y= (int) (Math.random()*GameUtil.MAP_H+1);

            rays[i]=x;
            rays[i+1]=y;
            //判断雷坐标是否重复
            for(int j=0;j<i;j=j+2){
                if(x==rays[j]&&y==rays[j+1]){
                    i=i-2;
                    isPlace=false;
                    break;
                }
            }
            //放入坐标
            if(isPlace){
                rays[i]=x;
                rays[i+1]=y;
            }
            isPlace=true;
        }

        for(int i=0;i<GameUtil.RAY_MAX*2;i=i+2){
            GameUtil.DATA_BOTTOM[rays[i]][rays[i+1]]=-1;
        }
    }

}
