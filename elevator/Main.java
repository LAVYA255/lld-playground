import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Cabin> cabins = Arrays.asList(
                new Cabin(1, 500),
                new Cabin(2, 600)
        );

        List<Level> levels = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            levels.add(new Level(i));
        }

        PickPolicy pickPolicy = new ClosestFirst();
        MotionPolicy motionPolicy = new QueueBased();

        ElevatorController controller = new ElevatorController(
                cabins,
                levels,
                pickPolicy,
                motionPolicy
        );

        controller.callElevator(5);
        controller.callElevator(2);
    }
}
