package lab6.command;

public class LocalMain {

  public static class Light {
    public void on()  { System.out.println("Свет включён"); }
    public void off() { System.out.println("Свет выключен"); }
  }

  interface Command {
    void execute();
    void undo();
  }

  static class LightOnCommand implements Command {
    private final Light light;

    public LightOnCommand(Light light) {
      this.light = light;
    }

    @Override
    public void execute() {
      light.on();
    }
    @Override
    public void undo()    {
      light.off();
    }

  }

  static class LightOffCommand implements Command {
    private final Light light;

    public LightOffCommand(Light light) {
      this.light = light;
    }

    @Override
    public void execute() {
      light.off();
    }
    @Override
    public void undo()    {
      light.on();
    }
  }


  static class RemoteControl {
    private final Command[] onCommands  = new Command[2];
    private final Command[] offCommands = new Command[2];
    private Command lastCommand;

    public void setCommand(int slot, Command on, Command off) {
      onCommands[slot]  = on;
      offCommands[slot] = off;
    }

    public void pressOn(int slot) {
      onCommands[slot].execute();
      lastCommand = onCommands[slot];
    }

    public void pressOff(int slot) {
      offCommands[slot].execute();
      lastCommand = offCommands[slot];
    }

    public void pressUndo() {
      if (lastCommand != null) lastCommand.undo();
    }
  }


  public static void main(String[] args){

    Light light = new Light();
    RemoteControl remote = new RemoteControl();

    remote.setCommand(0, new LightOnCommand(light), new LightOffCommand(light));

    remote.pressOn(0);
    remote.pressOff(0);
    remote.pressUndo();

  }

}
