public class Level {
    int floorNo;
    boolean upPressed;
    boolean downPressed;

    public Level(int floorNo) {
        this.floorNo = floorNo;
        this.upPressed = false;
        this.downPressed = false;
    }
}
