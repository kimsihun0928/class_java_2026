package lottoMachine;

public class LottoRandomNumber {

    private int lottoNum[] = new int[6];

    public void setLottoNum() {

        for (int i = 0; i < lottoNum.length; i++) {
            lottoNum[i] = (int) (Math.random() * 45) + 1;
            for (int j = 0; j < i; j++) {
                if (lottoNum[j] == lottoNum[i]) {
                    i--;
                    break;
                }
            }
        }
    }

    public void sortLottoNum() {

        int temp;

        for (int i = 0; i < lottoNum.length; i++) {

            for (int j = 0; j < lottoNum.length - i - 1; j++) {

                if (lottoNum[j] > lottoNum[j + 1]) {
                    temp = lottoNum[j];
                    lottoNum[j] = lottoNum[j + 1];
                    lottoNum[j + 1] = temp;
                }
            }
        }
    }

    public void run() {
        setLottoNum();
        sortLottoNum();
    }

    public int[] getLottoNum() {
        return lottoNum;
    }
}
