class Light implements Device {
    private boolean on = false;

    @Override
    public void powerOn() {
        on = true;
        System.out.println("Light is ON");
    }

    @Override
    public void powerOff() {
        on = false;
        System.out.println("Light is OFF");
    }

    @Override
    public void setVolume(int level) {
        System.out.println("Light has no volume feature.");
    }

    @Override
    public boolean isEnabled() {
        return on;
    }
}
