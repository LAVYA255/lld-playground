import java.util.*;

class ElevatorController {
    List<Cabin> cabins;
    List<Level> levels;

    PickPolicy pickPolicy;
    MotionPolicy motionPolicy;

    public ElevatorController(List<Cabin> cabins, List<Level> levels,
                               PickPolicy pickPolicy, MotionPolicy motionPolicy) {
        this.cabins = cabins;
        this.levels = levels;
        this.pickPolicy = pickPolicy;
        this.motionPolicy = motionPolicy;
    }

    public void callElevator(int floor) {
        Cabin chosen = pickPolicy.chooseCabin(cabins, floor);

        if (chosen != null) {
            System.out.println("Sending Cabin " + chosen.cabinId + " to floor " + floor);
            chosen.addStop(floor);
            chosen.move();
        } else {
            System.out.println("No cabin available right now.");
        }
    }

    public void pressButton(Cabin cabin, int dest) {
        cabin.addStop(dest);
    }
}
