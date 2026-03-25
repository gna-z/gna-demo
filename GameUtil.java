package com.sxt;

//工具类，存放静态参数，工具方法

import java.awt.*;

public class GameUtil {
    //地雷个数
    static int RAY_MAX=100;
    //格子的宽，即横着格子的数量
    static int MAP_W=36;
    //高，竖着格子的数量
    static int MAP_H=17;
    //雷区偏移量
    static int OFFSET=45;
    //格子边长
    static int SQUARE_LENGTH=50;

    //鼠标相关
    //坐标
    static int MOUSE_X;
    static int MOUSE_Y;
    //状态
    static boolean LEFT;
    static boolean RIGHT;

    //游戏状态 0游戏中   1胜利   2失败    3难度选择
    static int state=3;
    //游戏难度
    static int level=1;

    //底层元素 -1 雷  0 空   1-8表示对应数字
    static int[][] DATA_BOTTOM = new int[MAP_W+2][MAP_H+2];
    //顶层元素 -1 无覆盖  0 覆盖   1 插旗  2 插错旗
    static int[][] DATA_TOP = new int[MAP_W+2][MAP_H+2];

    //载入图片
    static Image lei=Toolkit.getDefaultToolkit().getImage("E:\\java\\EG\\imgs\\状态\\雷.gif");
    static Image flag=Toolkit.getDefaultToolkit().getImage("E:\\java\\EG\\imgs\\状态\\flag.gif");
    static Image top=Toolkit.getDefaultToolkit().getImage("E:\\java\\EG\\imgs\\状态\\正常.gif");
    static Image noflag=Toolkit.getDefaultToolkit().getImage("E:\\java\\EG\\imgs\\表情\\不笑.png");
    //图片加载:加载图片时自动调整尺寸
    static Image loadResizedImage(String path, int width, int height) {
        Image original = Toolkit.getDefaultToolkit().getImage(path);
        return original.getScaledInstance(width, height, Image.SCALE_SMOOTH);
    }


    static Image smile = loadResizedImage("E:\\\\java\\\\EG\\\\imgs\\\\表情\\\\ing.png",
            GameUtil.SQUARE_LENGTH-2, GameUtil.SQUARE_LENGTH-2);
    static Image win = loadResizedImage("E:\\\\java\\\\EG\\\\imgs\\\\表情\\\\win.jpg",
            GameUtil.SQUARE_LENGTH-2, GameUtil.SQUARE_LENGTH-2);
    static Image die = loadResizedImage("E:\\\\java\\\\EG\\\\imgs\\\\表情\\\\over.png",
            GameUtil.SQUARE_LENGTH-2, GameUtil.SQUARE_LENGTH-2);
;

    static Image[] images=new Image[9];
    static {
        for(int i=1;i<=8;i++){
            images[i]=Toolkit.getDefaultToolkit().getImage("E:\\java\\EG\\imgs\\num\\"+i+".gif");
        }
    }

    static void drawWord(Graphics g,String str, int x, int y, int size,Color color){
        g.setColor(color);
        g.setFont(new Font("仿宋",Font.BOLD,size));
        g.drawString(str,x, y);

    }


}
