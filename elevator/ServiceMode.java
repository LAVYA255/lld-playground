// During maintenance the cabin is taken out of service
class ServiceMode implements MotionPolicy {
    @Override
    public int decideNextFloor(Cabin cabin) {
        return -1;
    }
}
