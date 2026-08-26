public class MainCommand {

    public static void main(String[] args) {

        Light light = new Light();
        Fan fan = new Fan();

        Command lightOn =
                new LightOnCommand(light);

        Command lightOff =
                new LightOffCommand(light);

        Command fanOn =
                new FanOnCommand(fan);

        Command fanOff =
                new FanOffCommand(fan);

        Remote remote;

        remote = new Remote(lightOn);
        remote.pressBtn();

        remote = new Remote(fanOn);
        remote.pressBtn();

        remote = new Remote(lightOff);
        remote.pressBtn();

        remote = new Remote(fanOff);
        remote.pressBtn();
    }
}