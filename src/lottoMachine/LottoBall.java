package lottoMachine;

import javax.swing.*;
import java.awt.*;

class LottoBall extends JPanel {
    private int number;
    private Color bgColor;

    public LottoBall(int number, Color bgColor) {
        this.number = number;
        this.bgColor = bgColor;
        setOpaque(false); // 핵심! 네모난 바탕(배경)을 완전히 투명하게 만든다.
    }

    // 부품이 화면에 나타날 때 자바가 자동으로 호출하는 '그림 그리기' 메서드
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // 안티앨리어싱: 동그라미 테두리를 픽셀 계단 현상 없이 아주 매끄럽게 깎아준다.
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. 설정된 색상으로 꽉 찬 동그라미 그리기 (가로 80, 세로 80)
        g2d.setColor(bgColor);
        g2d.fillOval(0, 0, 80, 80);

        // 2. 공 정중앙에 숫자(텍스트) 그리기
        g2d.setColor(Color.WHITE);
        if (bgColor == Color.YELLOW) {
            g2d.setColor(Color.BLACK); // 노란색 공은 흰 글씨가 안 보이므로 검은색으로 처리
        }
        g2d.setFont(new Font("맑은 고딕", Font.BOLD, 35));

        // 글자를 정중앙에 오게 하기 위한 좌표 계산
        FontMetrics fm = g2d.getFontMetrics();
        int x = (80 - fm.stringWidth(String.valueOf(number))) / 2;
        int y = (80 - fm.getHeight()) / 2 + fm.getAscent();

        g2d.drawString(String.valueOf(number), x, y);
    }
}