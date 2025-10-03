public class Main {
    public static void main(String[] args) {
        Device tv = new TV();
        Device light = new Light();

        RemoteControl basicRemote = new BasicRemote(tv);
        RemoteControl advancedRemote = new AdvancedRemote(light);

        System.out.println("---- Using Basic Remote with TV ----");
        basicRemote.control();

        System.out.println("\n---- Using Advanced Remote with Light ----");
        advancedRemote.control();
    }
}