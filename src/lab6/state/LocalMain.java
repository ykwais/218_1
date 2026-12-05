package lab6.state;

public class LocalMain {

  interface SwitchState {
    void press(Switch sw);
  }

  static class Switch {
    private SwitchState state = new OffState();

    void changeState(SwitchState newState) { this.state = newState; }
    public void press() { state.press(this); }
  }

  static class OffState implements SwitchState {
    @Override public void press(Switch sw) {
      System.out.println("Свет включён");
      sw.changeState(new OnState());
    }
  }

  static class OnState implements SwitchState {
    @Override public void press(Switch sw) {
      System.out.println("Свет выключен");
      sw.changeState(new OffState());
    }
  }


  public static void main(String[] args) {
    Switch sw = new Switch();
    sw.press();
    sw.press();
    sw.press();
  }

}
