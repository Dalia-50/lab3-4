public class Steamboat extends Transport {
    public Steamboat(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public Trip move(Location destination) {
        return changeLocation(destination, 5);
    }
}
