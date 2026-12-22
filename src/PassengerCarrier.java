import java.util.ArrayList;

public interface PassengerCarrier {
    int getCapacity();

    void transport(ArrayList<Screamer> people, Barge barge, Location destination)
            throws CapacityException;
}
