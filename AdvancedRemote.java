class AdvancedRemote extends RemoteControl {
    public AdvancedRemote(Device device) {
        super(device);
    }

    @Override
    public void control() {
        System.out.println("Advanced Remote in use...");
        togglePower();
        device.setVolume(50);
    }
}