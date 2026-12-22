import java.util.ArrayList;

public class Barge {
    private final String name;
    private final int capacity;
    private boolean anchored;
    private Location location = Location.SHORE;
    private final ArrayList<Screamer> passengers = new ArrayList<>();

    public Barge(String name, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        }
        this.name = name;
        this.capacity = capacity;
    }
    public int freePlaces() {
        return capacity - passengers.size();
    }

    public void board(Screamer person) throws CapacityException {
        if (person.getLocation() != Location.SHORE || passengers.contains(person)) {
            throw new IllegalArgumentException("Крикун уже на барже");
        }
        if (freePlaces() == 0) {
            throw new CapacityException(1, 0);
        }
        passengers.add(person);
        person.moveTo(Location.BARGE);
    }

    public void leave(Screamer person) {
        if (!passengers.remove(person)) {
            throw new IllegalArgumentException("Крикун не на барже");
        }
        person.moveTo(Location.SHORE);
    }

    public void takeToLake() {
        if (anchored) {
            throw new IllegalStateException("Баржа уже закреплена");
        }
        location = Location.LAKE;
        System.out.println(name + " находится в центре озера.");
    }

    public void anchor() {
        if (location != Location.LAKE) {
            throw new IllegalStateException("Баржа ещё у берега");
        }
        anchored = true;
        System.out.println("Баржа закреплена на якорях.");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Barge)) return false;
        Barge other = (Barge) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + ": пассажиров " + passengers.size()
                + "/" + capacity + ", место: " + location + ", якорь: " + anchored;
    }
}