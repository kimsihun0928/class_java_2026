package lottoMachine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Front extends JFrame implements ActionListener {

    private JButton button1;
    LottoRandomNumber lottoMachine = new LottoRandomNumber();

    public Front() {
        initData();
        setInitLayout();
        addEventListener();
    }

    private void initData() {
        setTitle("Lotto Game");
        setSize(750, 400); // 공 6개가 넉넉히 들어가도록 가로를 넓혔다.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 요구사항 반영: 전체 창의 배경을 흰색으로 변경!
        getContentPane().setBackground(Color.WHITE);
        button1 = new JButton("Game Start");
    }

    private void setInitLayout() {
        setLayout(null);
        button1.setBounds(275, 50, 200, 50); // 버튼 중앙 상단 배치
        add(button1);
        setVisible(true);
    }

    private void addEventListener() {
        button1.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button1) {
            // 1. 화면 새로 그리기 전, 도화지를 한 번 싹 지운다.
            getContentPane().removeAll();
            add(button1); // 버튼은 날아가면 안 되니까 다시 붙임

            // 2. 로또 기계 작동 및 번호 가져오기
            lottoMachine.run();
            int[] lottoNum = lottoMachine.getLottoNum();

            // 3. 사용자가 설계한 완벽한 색상 분류 로직
            for (int i = 0; i < lottoNum.length; i++) {
                Color ballColor; // 이미지 대신 Color 객체를 담는다.

                if (lottoNum[i] >= 1 && lottoNum[i] <= 10) {
                    ballColor = Color.YELLOW;
                } else if (lottoNum[i] >= 11 && lottoNum[i] <= 20) {
                    ballColor = Color.BLUE;
                } else if (lottoNum[i] >= 21 && lottoNum[i] <= 30) {
                    ballColor = Color.RED;
                } else if (lottoNum[i] >= 31 && lottoNum[i] <= 40) {
                    ballColor = Color.GRAY;
                } else {
                    ballColor = Color.GREEN;
                }

                // 4. 직접 만든 LottoBall 부품을 생성 (숫자와 색상을 던져줌)
                LottoBall ball = new LottoBall(lottoNum[i], ballColor);

                // 5. 공의 위치를 i에 따라 옆으로 띄워서 배치 (x좌표: 40, 150, 260...)
                ball.setBounds(40 + (i * 110), 180, 80, 80);
                add(ball);
            }

            // 6. 화면 새로고침
            revalidate();
            repaint();
        }
    }

    public static void main(String[] args) {
        new Front();
        String str = "gee";
        str = "sss";
        System.out.println(str);
    }
}