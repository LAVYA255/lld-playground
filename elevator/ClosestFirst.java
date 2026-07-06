import java.util.*;

class ClosestFirst implements PickPolicy {
    @Override
    public Cabin chooseCabin(List<Cabin> cabins, int floor) {
        Cabin best = null;
        int minDist = Integer.MAX_VALUE;

        for (Cabin c : cabins) {
            int d = Math.abs(c.position - floor);
            if (d < minDist) {
                minDist = d;
                best = c;
            }
        }

        return best;
    }
}
