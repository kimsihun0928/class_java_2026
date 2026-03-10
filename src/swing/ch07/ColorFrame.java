    package swing.ch07;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;

    public class ColorFrame extends JFrame implements ActionListener {
        // 이전에 했던 코드를 한 번 더 복습
        private JButton button1;
        private JButton button2;
        private JButton button3;
        private JButton button4;
        private JButton button5;
        private JButton button6;
        private JButton button7;
        private JPanel panel1;

        public ColorFrame() {
            initData();
            setInitLayer();
            addEventListener();
        }

        private void initData() {
            setSize(300, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            button1 = new JButton("빨강");
            button2 = new JButton("주황");
            button3 = new JButton("노랑");
            button4 = new JButton("초록");
            button5 = new JButton("파랑");
            button6 = new JButton("남색");
            button7 = new JButton("보라");
            panel1 = new JPanel();
        }

        private void setInitLayer() {
            setLayout(new BorderLayout());
            panel1.setBackground(Color.BLACK);
            add(panel1);
            panel1.add(button1);
            panel1.add(button2);
            panel1.add(button3);
            panel1.add(button4);
            panel1.add(button5);
            panel1.add(button6);
            panel1.add(button7);
            setVisible(true);

        }

        private void addEventListener() {
            button1.addActionListener(this);
            button2.addActionListener(this);
            button3.addActionListener(this);
            button4.addActionListener(this);
            button5.addActionListener(this);
            button6.addActionListener(this);
            button7.addActionListener(this);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == button1) {
                System.out.println("빨간색으로 변경되었습니다.");
                panel1.setBackground(Color.RED);
            } else if (e.getSource() == button2) {
                System.out.println("주황색으로 변경되었습니다.");
                panel1.setBackground(new Color(255,127,0));
            } else if (e.getSource() == button3) {
                System.out.println("노란색으로 변경되었습니다.");
                panel1.setBackground(Color.YELLOW);
            } else if (e.getSource() == button4) {
                System.out.println("초록색으로 변경되었습니다.");
                panel1.setBackground(Color.GREEN);
            } else if (e.getSource() == button5) {
                System.out.println("파란색으로 변경되었습니다.");
                panel1.setBackground(Color.BLUE);
            } else if (e.getSource() == button6) {
                System.out.println("남색으로 변경되었습니다.");
                panel1.setBackground(new Color(0,0,128));
            } else if (e.getSource() == button7) {
                System.out.println("보라색으로 변경되었습니다.");
                panel1.setBackground(new Color(75,0,130));
            }
        }
    }
