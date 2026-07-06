class QueueBased implements MotionPolicy {
    @Override
    public int decideNextFloor(Cabin cabin) {
        Integer next = cabin.stops.peek();
        return (next != null) ? next : cabin.position;
    }
}
