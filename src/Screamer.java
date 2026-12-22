public class Screamer {
    private final String name;
    private int energy;
    private Location location = Location.SHORE;

    public Screamer(String name, int energy) {
        if (energy < 0) {
            throw new IllegalArgumentException("Энергия не может быть отрицательной");
        }
        this.name = name;
        this.energy = energy;
    }

    public Location getLocation() {
        return location;
    }

    public void moveTo(Location location) {
        this.location = location;
    }

    public int shout() {
        if (energy > 0) {
            energy--;
            System.out.println(name + " кричит. Место: "
                    + location + ", энергия: " + energy);
            return 1;
        } else {
            System.out.println(name + " устал.");
            return 0;
        }
    }
    public void rest() {
        energy = 3;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Screamer)) return false;
        Screamer other = (Screamer) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + location + ", энергия: " + energy + ")";
    }
}
