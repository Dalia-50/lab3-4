public enum Location {
    SHORE("берег"), LAKE("озеро"), BARGE("баржа");

    private final String title;

    Location(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
