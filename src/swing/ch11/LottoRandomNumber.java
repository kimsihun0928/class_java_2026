package swing.ch11;

import java.util.Arrays;
import java.util.Random;

/**
 * [역할] 로또 번호 생성 전달 전담 클래스
 * <p>
 * SRP(Single Responsibility Principle) - 단일 책임의 원칙 (5가지 원칙)
 * : 클래스는 하나의 책임만 가져야 한다.
 * - 즉 이 클래스는 오직 로또 생성만 담당한다.
 */

public class LottoRandomNumber {

    static final int LOTTO_NUMBER_COUNT = 6;

    public int[] createNumber() {
        // [][][][][][]
        // 1. 이중 for문 , while (set) , 셔플 {1,2,3,~,45}
        int[] lottoWinNm = new int[LOTTO_NUMBER_COUNT];
        Random random = new Random();
        for (int i = 0; i < lottoWinNm.length; i++) {
            // 1 ~ 45 사이의 랜덤 숫자 생성
            lottoWinNm[i] = random.nextInt(45) + 1;

            // 앞에서 이미 뽑은 숫자들과 중복 비교
            for (int j = 0; j < i; j++) {
                if (lottoWinNm[j] == lottoWinNm[i]) {
                    // 중복 발견 시점 i 자리를 되돌려서 다시 뽑게함
                    i--;
                    break; // 중복 발견 시 즉시 안 쪽 for문 탈출
                }
            }
        }

        // 오름차순 정렬
        Arrays.sort(lottoWinNm); // 오름차순이 기본값

        return lottoWinNm;
    } // end of createNumber

    public static void main(String[] args) {
        LottoRandomNumber lottoRandomNumber = new LottoRandomNumber();
        int[] result = lottoRandomNumber.createNumber();

        // 무조건 처음부터 끝까지 반복시켜야할 때 많이 사용함
        for (int num : result) {
            System.out.println(num);
        }
    }
}
