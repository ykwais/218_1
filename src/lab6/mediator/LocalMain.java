package lab6.mediator;

import java.util.ArrayList;
import java.util.List;

public class LocalMain {

  interface ATCMediator {
    void registerAircraft(Aircraft aircraft);
    void requestLanding(Aircraft aircraft);
  }

  abstract static class Aircraft {
    protected final String callSign;
    protected final ATCMediator mediator;

    protected Aircraft(String callSign, ATCMediator mediator) {
      this.callSign = callSign;
      this.mediator = mediator;
      mediator.registerAircraft(this);
    }

    public String getCallSign() { return callSign; }

    public abstract void receive(String message);
  }

  static class PassengerPlane extends Aircraft {
    public PassengerPlane(String callSign, ATCMediator mediator) {
      super(callSign, mediator);
    }

    public void requestLanding() {
      System.out.println(callSign + ": запрашиваю посадку");
      mediator.requestLanding(this);
    }

    @Override
    public void receive(String message) {
      System.out.println(callSign + " получил: " + message);
    }
  }

  static class ControlTower implements ATCMediator {

    private final List<Aircraft> aircrafts = new ArrayList<>();

    @Override
    public void registerAircraft(Aircraft aircraft) {
      aircrafts.add(aircraft);
    }

    @Override
    public void requestLanding(Aircraft requester) {
      System.out.println("[Вышка] " + requester.getCallSign() + " садится, полоса занята");
      for (Aircraft a : aircrafts) {
        if (a != requester) {
          a.receive("ждите, полоса занята бортом " + requester.getCallSign());
        }
      }
    }
  }


  public static void main(String[] args) {
    ATCMediator tower = new ControlTower();

    PassengerPlane a1 = new PassengerPlane("SU-100", tower);
    PassengerPlane a2 = new PassengerPlane("SU-200", tower);
    PassengerPlane a3 = new PassengerPlane("SU-300", tower);

    a1.requestLanding();
  }

}
