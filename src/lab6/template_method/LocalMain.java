package lab6.template_method;

public class LocalMain {

  //fixme данный паттерн нужен для избавления от дублирования одинакового кода в разных класссах


  abstract static class Beverage {


    public final void prepareRecipe() { //fixme все наслденики пойдут по одному пути
      boilWater();
      brew();
      pourInCup();
      if (customerWantsCondiments()) {
        addCondiments();
      }
    }


    private void boilWater() { System.out.println("Кипятим воду"); }
    private void pourInCup() { System.out.println("Наливаем в чашку"); }


    protected abstract void brew();
    protected abstract void addCondiments();


    protected boolean customerWantsCondiments() { return true; }
  }

  static class Tea extends Beverage {
    @Override protected void brew() {
      System.out.println("Завариваем чайный пакетик");
    }
    @Override protected void addCondiments() {
      System.out.println("Добавляем лимон");
    }
  }

  static class Coffee extends Beverage {
    @Override protected void brew() {
      System.out.println("Завариваем кофе в фильтре");
    }
    @Override protected void addCondiments() {
      System.out.println("Добавляем молоко и сахар");
    }

    @Override protected boolean customerWantsCondiments() {
      return false;
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Чай ===");
    new Tea().prepareRecipe();

    System.out.println("\n=== Кофе ===");
    new Coffee().prepareRecipe();
  }

}
