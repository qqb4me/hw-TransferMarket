import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FootballClub implements Runnable {
    String name;
    int bgt;
    TransferMarket mkt;
    List<FootballPlayer> sq = new ArrayList<>();
    Random rnd = new Random();

    public FootballClub(String name, int bgt, TransferMarket mkt) {
        this.name = name;
        this.bgt = bgt;
        this.mkt = mkt;
    }

    @Override
    public void run() {
        while (bgt > 0) {
            FootballPlayer p = mkt.buyPl(name, bgt);
            if (p == null) {
                break;
            }
            bgt -= p.price;
            sq.add(p);
            try {
                Thread.sleep(rnd.nextInt(50, 150));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
