public record Trip(String transport, Location from, Location to, int minutes) {
    @Override
    public String toString() {
        return transport + ": " + from + " -> " + to + " (" + minutes + " мин.)";
    }
}
