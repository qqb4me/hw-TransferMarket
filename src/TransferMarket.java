import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public class TransferMarket {
    private final List<FootballPlayer> pls;
    private final ReentrantLock lock = new ReentrantLock();
    private final Random rnd = new Random();

    public TransferMarket(List<FootballPlayer> pls) {
        this.pls = new ArrayList<>(pls);
    }

    public FootballPlayer buyPl(String clName, int bgt) {
        lock.lock();
        try {
            List<FootballPlayer> aff = new ArrayList<>();
            for (FootballPlayer p : pls) {
                if (p.price <= bgt) {
                    aff.add(p);
                }
            }
            if (aff.isEmpty()) {
                return null;
            }
            FootballPlayer p = aff.get(rnd.nextInt(aff.size()));
            pls.remove(p);
            System.out.println("[" + Thread.currentThread().getName() + "] " + clName + " купил " + p.name + " за " + p.price + " (осталось на рынке: " + pls.size() + ")");
            return p;
        } finally {
            lock.unlock();
        }
    }

    public List<FootballPlayer> getLeft() {
        lock.lock();
        try {
            return new ArrayList<>(pls);
        } finally {
            lock.unlock();
        }
    }
}
