package swing.ch09;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MyFrame extends JFrame {

    private JLabel backgroundMap;
    private JLabel player1;
    private JLabel player2;
    private final int INIT_PLAYER_X = 250;
    private final int INIT_PLAYER_Y = 150;
    private final int MOVE_STEP = 10;
    private int player_X = 250;
    private int player_Y = 150;
    private boolean flag = false;

    public MyFrame() {
        initData();
        setInitLayout();
        addEventListener();

    }


    private void initData() {
        setTitle("이미지 사용 연습");
        setSize(1015, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 배경 이미지 설정
        ImageIcon backgroundIcon = new ImageIcon("images/backgroundMap.png");
        backgroundMap = new JLabel(backgroundIcon);
        backgroundMap.setSize(1000, 600);
        backgroundMap.setLocation(0, 0);

        // 플레이어 설정
        ImageIcon playerIcon1 = new ImageIcon("images/playerL.png");
        player1 = new JLabel(playerIcon1);
        player1.setSize(100, 100);
        player1.setLocation(INIT_PLAYER_X, INIT_PLAYER_Y);
        ImageIcon playerIcon2 = new ImageIcon("images/playerR.png");
        player2 = new JLabel(playerIcon2);
        player2.setSize(100, 100);
    }

    private void setInitLayout() {
        setLayout(null); // 좌표 기반
        backgroundMap.add(player1);
        add(backgroundMap);
        setVisible(true);

    }

    private void addEventListener() {
        this.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();

                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    if (player_X > 190) {
                        backgroundMap.add(player1);
                        player1.setVisible(true);
                        player2.setVisible(false);
                        player1.setLocation(player_X - 10, player_Y);
                        player_X = player1.getX();
                        flag = false;

                    }

                } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    if (player_X < 720) {
                        backgroundMap.add(player2);
                        player2.setVisible(true);
                        player1.setVisible(false);
                        player2.setLocation(player_X + 10, player_Y);
                        player_X = player2.getX();
                        flag = true;
                    }

                } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    if (player_Y > 200) {
                        if (flag == false) {
                            player1.setLocation(player_X, player_Y - 120);
                            player_Y = player1.getY();
                        } else {
                            player2.setLocation(player_X, player_Y - 120);
                            player_Y = player2.getY();
                        }
                    }

                } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    if (player_Y < 500) {
                        if (flag == false) {
                            player1.setLocation(player_X, player_Y + 120);
                            player_Y = player1.getY();
                        } else {
                            player2.setLocation(player_X, player_Y + 120);
                            player_Y = player2.getY();
                        }
                    }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });
    }

    // 테스트 코드 (메인 쓰레드)
    public static void main(String[] args) {
        new MyFrame();
    }
}


// 왼쪽 방향키 누를때 L 사진이 -10 움직이기
// 오른쪽 방향키 누를때 R 사진이 +10 움직이기
// L 사진이었다가 오른쪽 방향키 누르면 L사진 삭제되고 R사진?