import java.util.*;

class Cabin {
    int cabinId;
    int position;        // current floor
    int weightLimit;
    ElevatorStatus status;
    Heading heading;

    Queue<Integer> stops;

    public Cabin(int cabinId, int weightLimit) {
        this.cabinId = cabinId;
        this.weightLimit = weightLimit;
        this.position = 0;
        this.status = ElevatorStatus.IDLE;
        this.heading = Heading.GOING_UP;
        this.stops = new LinkedList<>();
    }

    public void addStop(int floor) {
        stops.offer(floor);
    }

    public void openDoor() {
        System.out.println("Cabin " + cabinId + ": doors open at floor " + position);
    }

    public void closeDoor() {
        System.out.println("Cabin " + cabinId + ": doors closed");
    }

    public void move() {
        if (stops.isEmpty()) {
            status = ElevatorStatus.IDLE;
            return;
        }

        int target = stops.poll();
        status = ElevatorStatus.MOVING;

        System.out.println("Cabin " + cabinId + " going from floor " + position + " -> " + target);

        position = target;

        status = ElevatorStatus.HALTED;
        openDoor();
        closeDoor();
    }
}
