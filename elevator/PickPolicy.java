import java.util.*;

interface PickPolicy {
    Cabin chooseCabin(List<Cabin> cabins, int floor);
}
