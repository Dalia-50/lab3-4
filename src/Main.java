import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int count = 3 + random.nextInt(3);

        try {
            if (args.length > 0) {
                count = Integer.parseInt(args[0]);
            }
            if (count < 1 || count > 8) {
                throw new IllegalArgumentException("Количество крикунов: от 1 до 8");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
            return;
        }

        int patience = 1 + random.nextInt(count);
        if (args.length > 1 && args[1].equals("calm")) {
            patience = count + 1;
        }

        ArrayList<Screamer> people = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            people.add(new Screamer("Крикун " + i, 2 + random.nextInt(3)));
        }

        CityAuthority city = new CityAuthority("Городские власти", patience);
        Lake lake = new Lake("Давилонское");
        Barge barge = new Barge("Большая баржа", 8);
        Transport boat = new Boat("Лодка", 2);
        Transport steamboat = new Steamboat("Пароход", 6);

        System.out.println("В городе " + people.size() + " крикунов.");
        for (Screamer person : people) {
            city.hearNoise(person.shout());
        }

        if (!city.shouldMove()) {
            System.out.println("Власти пока не потеряли терпение. Баржа остаётся у берега.");
            return;
        }

        System.out.println("Власти решили отправить крикунов на баржу.");

        try {
            for (Screamer person : people) {
                barge.board(person);
            }
            lake.placeBarge(barge);

            for (Screamer person : people) {
                person.shout();
            }
            city.checkPeace(people);

            System.out.println("\nВечером лодка возвращает крикунов на берег.");
            takePassengers(boat, people, barge, Location.SHORE);

            System.out.println("\nНа следующее утро крикуны снова плывут на баржу.");
            for (Screamer person : people) {
                person.rest();
            }
            takePassengers(boat, people, barge, Location.BARGE);

            System.out.println("\nПозже появился пароход.");
            takePassengers(steamboat, people, barge, Location.SHORE);
            takePassengers(steamboat, people, barge, Location.BARGE);

            for (Screamer person : people) {
                person.shout();
            }
            city.checkPeace(people);
            System.out.println(lake);
        } catch (CapacityException | IllegalStateException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void takePassengers(PassengerCarrier transport, ArrayList<Screamer> people,
                                       Barge barge, Location destination) throws CapacityException {
        try {
            transport.transport(people, barge, destination);
        } catch (CapacityException e) {
            System.out.println(e.getMessage() + ". Делим пассажиров на группы.");
            for (int i = 0; i < people.size(); i += transport.getCapacity()) {
                ArrayList<Screamer> group = new ArrayList<>();
                for (int j = i; j < people.size() && j < i + transport.getCapacity(); j++) {
                    group.add(people.get(j));
                }
                transport.transport(group, barge, destination);
            }
        }
    }
}
