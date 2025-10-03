class TV implements Device {
    private boolean on = false;
    private int volume = 30;

    @Override
    public void powerOn() {
        on = true;
        System.out.println("TV is ON");
    }

    @Override
    public void powerOff() {
        on = false;
        System.out.println("TV is OFF");
    }

    @Override
    public void setVolume(int level) {
        volume = level;
        System.out.println("TV volume set to " + volume);
    }

    @Override
    public boolean isEnabled() {
        return on;
    }
}
