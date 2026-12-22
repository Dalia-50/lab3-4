import java.util.ArrayList;

public abstract class Transport implements PassengerCarrier {
    private final String name;
    private final int capacity;
    private Location location = Location.SHORE;

    public Transport(String name, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        }
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    public abstract Trip move(Location destination);

    protected Trip changeLocation(Location destination, int minutes) {
        Trip trip = new Trip(name, location, destination, minutes);
        location = destination;
        return trip;
    }

    @Override
    public void transport(ArrayList<Screamer> people, Barge barge, Location destination)
            throws CapacityException {
        if (destination != Location.BARGE && destination != Location.SHORE) {
            throw new IllegalArgumentException("Неверное место назначения");
        }
        if (people.size() > capacity) {
            throw new CapacityException(people.size(), capacity);
        }
        if (destination == Location.BARGE && people.size() > barge.freePlaces()) {
            throw new CapacityException(people.size(), barge.freePlaces());
        }

        Location from = Location.SHORE;
        if (destination == Location.SHORE) {
            from = Location.BARGE;
        }
        for (Screamer person : people) {
            if (person.getLocation() != from) {
                throw new IllegalArgumentException("Пассажир находится не в пункте отправления");
            }
        }
        if (location != from) {
            System.out.println(move(from) + " (без пассажиров)");
        }
        System.out.println(move(destination) + ", пассажиров: " + people.size());

        for (Screamer person : people) {
            if (destination == Location.BARGE) {
                barge.board(person);
            } else {
                barge.leave(person);
            }
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Transport other = (Transport) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + ": вместимость " + capacity + ", место " + location;
    }
}
