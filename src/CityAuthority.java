import java.util.ArrayList;

public class CityAuthority {
    private final String name;
    private int patience;
    private boolean peaceful;

    public CityAuthority(String name, int patience) {
        this.name = name;
        this.patience = patience;
    }

    public void hearNoise(int noise) {
        if (noise > 0) {
            patience = Math.max(0, patience - noise);
            peaceful = false;
            System.out.println("Терпение властей: " + patience);
        }
    }

    public boolean shouldMove() {
        return patience == 0;
    }

    public void checkPeace(ArrayList<Screamer> people) {
        peaceful = true;
        for (Screamer person : people) {
            if (person.getLocation() == Location.SHORE) {
                peaceful = false;
                break;
            }
        }
        if (peaceful) {
            System.out.println("В городе стало тихо. Жители довольны.");
        } else {
            System.out.println("На берегу ещё есть крикуны.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CityAuthority)) return false;
        CityAuthority other = (CityAuthority) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + ": терпение = " + patience + ", тишина = " + peaceful;
    }
}
