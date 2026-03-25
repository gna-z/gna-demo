package com.sxt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//拥有了监听鼠标键盘的功能
public class GameWin extends JFrame{

    int width=2*GameUtil.OFFSET+GameUtil.MAP_W*GameUtil.SQUARE_LENGTH;
    int height=4*GameUtil.OFFSET+GameUtil.MAP_H*GameUtil.SQUARE_LENGTH;

    Image offScreenImage =null;

    MapBottom mapBottom=new MapBottom();
    MapTop mapTop=new MapTop();
    GameSelect gameSelect=new GameSelect();

    //是否开始
    boolean begin=false;

    //窗口设置
    void launch(){
        this.setVisible(true);
        if(GameUtil.state==3){
            this.setSize(500,500);
        }else {
            this.setSize(width,height);
        }
        this.setLocationRelativeTo(null);
        this.setTitle("钟级扫雷");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    //鼠标事件
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                switch (GameUtil.state) {
                    case 0:
                        if (e.getButton() == 1) {        //左键
                            GameUtil.MOUSE_X = e.getX();
                            GameUtil.MOUSE_Y = e.getY();
                            GameUtil.LEFT = true;
                        }
                        //e.g==2      表示滚轮被点击

                        if (e.getButton() == 3) {         //右键
                            GameUtil.MOUSE_X = e.getX();
                            GameUtil.MOUSE_Y = e.getY();
                            GameUtil.RIGHT = true;
                        }
                        break;
                    case 1:
                    case 2:
                        if(e.getButton()==1){
                            if(e.getX()>GameUtil.OFFSET+GameUtil.SQUARE_LENGTH*(GameUtil.MAP_W/2)
                                    &&e.getX()<GameUtil.OFFSET+GameUtil.SQUARE_LENGTH*(GameUtil.MAP_W/2)+GameUtil.SQUARE_LENGTH
                                    &&e.getY()>GameUtil.OFFSET
                                    &&e.getY()<GameUtil.OFFSET+GameUtil.SQUARE_LENGTH){

                                mapBottom.reGame();
                                mapTop.reGame();
                                GameUtil.state=0;
                                GameUtil.LEFT=false;
                                GameUtil.RIGHT=false;
                            }
                        }
                        if(e.getButton()==2){
                            GameUtil.state=3;
                            begin=true;
                        }
                        break;
                    case 3:
                        if (e.getButton() == 1) {        //左键
                            GameUtil.MOUSE_X = e.getX();
                            GameUtil.MOUSE_Y = e.getY();
                            begin=gameSelect.hard();
                        }
                }
            }
        });

        while (true){
            repaint();
            begin();
            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    void begin(){
        if(begin){
            begin=false;
            gameSelect.hard(GameUtil.level);
            dispose();
            GameWin gameWin =new GameWin();
            mapBottom.reGame();
            mapTop.reGame();
            gameWin.launch();
        }
    }

    @Override
    public void paint(Graphics g) {
        if (GameUtil.state == 3) {
            offScreenImage = this.createImage(500, 500);
            Graphics gImage = offScreenImage.getGraphics();
            g.setColor(Color.white);
            g.fillRect(0,0,500,500);
            gameSelect.paintSelf(gImage);
            g.drawImage(offScreenImage, 0, 0, null);

        } else {
            offScreenImage = this.createImage(width, height);
            Graphics gImage = offScreenImage.getGraphics();
            //设置背景颜色
            gImage.setColor(Color.orange);
            gImage.fillRect(0, 0, width, height);
            mapBottom.paintSelf(gImage);
            mapTop.paintSelf(gImage);
            g.drawImage(offScreenImage, 0, 0, null);
        }
    }

    //添加入口函数
    public static void main(String[] args){
        GameWin gameWin=new GameWin();
        gameWin.launch();
    }

}
