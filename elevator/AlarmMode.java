// In an emergency, always bring the cabin to ground level
class AlarmMode implements MotionPolicy {
    @Override
    public int decideNextFloor(Cabin cabin) {
        return 0;
    }
}
