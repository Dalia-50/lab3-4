public class CapacityException extends Exception {
    private final int requested;
    private final int available;

    public CapacityException(int requested, int available) {
        this.requested = requested;
        this.available = available;
    }

    @Override
    public String getMessage() {
        return "Не хватает мест: нужно " + requested + ", свободно " + available;
    }
}
