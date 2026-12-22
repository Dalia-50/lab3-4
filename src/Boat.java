public class Boat extends Transport {
    public Boat(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public Trip move(Location destination) {
        return changeLocation(destination, 15);
    }
}
