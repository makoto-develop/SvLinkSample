package jp.ac.jec.cm0106.svlinksample;

public class RankItem {
    private int rank;      // 順位
    private String name;   // ユーザ名
    private String score;  // 得点
    private int mode = 1;  // ゲームモード

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public int getMode() {
        return mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }
}
