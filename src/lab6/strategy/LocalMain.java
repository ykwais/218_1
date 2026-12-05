package lab6.strategy;

public class LocalMain {

//  public void buildRoute(String type, Point a, Point b) {
//    if (type.equals("CAR"))      { /* маршрут для авто */ }
//    else if (type.equals("WALK")) { /* пешком */ }
//    else if (type.equals("BIKE")) { /* на велосипеде */ }
//    else if (type.equals("BUS"))  { /* общественный транспорт */ }
//  }
//}

  interface PaymentStrategy {
    void pay(int amount);
  }

  static class CardPayment implements PaymentStrategy {
    @Override public void pay(int amount) {
      System.out.println("Оплата картой: " + amount + " руб.");
    }
  }


  static class CashPayment implements PaymentStrategy {
    @Override public void pay(int amount) {
      System.out.println("Оплата наличными: " + amount + " руб.");
    }
  }

  static class Order {

    private PaymentStrategy payment;

    public Order(PaymentStrategy payment) {
      this.payment = payment;
    }

    public void setPayment(PaymentStrategy payment) {
      this.payment = payment;
    }

    public void checkout(int amount) {
      payment.pay(amount);
    }
  }

  public static void main(String[] args) {
    Order order = new Order(new CardPayment());
    order.checkout(1500);

    order.setPayment(new CashPayment());
    order.checkout(1500);
  }

}
