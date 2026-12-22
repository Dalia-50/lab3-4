public class Lake {
    private final String name;
    private Barge barge;

    public Lake(String name) {
        this.name = name;
    }

    public void placeBarge(Barge barge) {
        barge.takeToLake();
        this.barge = barge;
        barge.anchor();
        System.out.println("Баржа установлена на озере " + name + ".");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Lake)) return false;
        Lake other = (Lake) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + ": " + barge;
    }
}
