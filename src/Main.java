import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<FootballPlayer> players = List.of(
                new FootballPlayer("Лионель Месси", 50),
                new FootballPlayer("Криштиану Роналду", 45),
                new FootballPlayer("Килиан Мбаппе", 180),
                new FootballPlayer("Эрлинг Холанн", 170),
                new FootballPlayer("Винисиус Жуниор", 120),
                new FootballPlayer("Кевин Де Брёйне", 80),
                new FootballPlayer("Мохаммед Салах", 90),
                new FootballPlayer("Роберт Левандовски", 60),
                new FootballPlayer("Неймар", 70),
                new FootballPlayer("Харри Кейн", 100)
        );

        TransferMarket market = new TransferMarket(players);

        List<FootballClub> clubs = Arrays.asList(
                new FootballClub("Реал Мадрид", 300, market),
                new FootballClub("Барселона", 200, market),
                new FootballClub("Манчестер Сити", 400, market),
                new FootballClub("ПСЖ", 250, market),
                new FootballClub("Бавария", 180, market),
                new FootballClub("Челси", 150, market)
        );

        ExecutorService exec = Executors.newFixedThreadPool(clubs.size());
        for (FootballClub c : clubs) {
            exec.submit(c);
        }
        exec.shutdown();
        exec.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("\n--- Итоги ---");
        int total = 0;
        for (FootballClub c : clubs) {
            total += c.sq.size();
            System.out.println(c.name + " (остаток бюджета: " + c.bgt + "): " + c.sq);
        }
        System.out.println("Всего куплено: " + total);
        System.out.println("Остались на рынке: " + market.getLeft());
    }
}
