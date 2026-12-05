package lab6.observer;

import java.util.ArrayList;
import java.util.List;

public class LocalMain {

  interface WeatherObserver {
    void update(float temperature, float humidity, float pressure);
  }

  interface WeatherSubject {
    void registerObserver(WeatherObserver o);
    void removeObserver(WeatherObserver o);
    void notifyObservers();
  }

  static class WeatherData implements WeatherSubject {
    private final List<WeatherObserver> observers = new ArrayList<>();

    private float temperature;
    private float humidity;
    private float pressure;

    @Override
    public void registerObserver(WeatherObserver o) { observers.add(o); }

    @Override
    public void removeObserver(WeatherObserver o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
      for (WeatherObserver o : new ArrayList<>(observers)) {
        o.update(temperature, humidity, pressure);
      }
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
      this.temperature = temperature;
      this.humidity = humidity;
      this.pressure = pressure;
      notifyObservers();
    }
  }


  static class CurrentConditionsDisplay implements WeatherObserver {
    @Override
    public void update(float temperature, float humidity, float pressure) {
      System.out.printf("Текущие условия: %.1f°C, влажность %.1f%%%n",
          temperature, humidity);
    }
  }

  static class StatisticsDisplay implements WeatherObserver {
    private float maxTemp = Float.MIN_VALUE;
    @Override
    public void update(float temperature, float humidity, float pressure) {
      maxTemp = Math.max(maxTemp, temperature);
      System.out.printf("Статистика: максимум %.1f°C%n", maxTemp);
    }
  }



  //fixme: если mediator может слушать каждого участника и сообщать остальным, то observer только одного слкшает и уведомляет всех
  public static void main(String[] args) {
    WeatherData weatherData = new WeatherData();

    CurrentConditionsDisplay current = new CurrentConditionsDisplay();
    StatisticsDisplay stats = new StatisticsDisplay();

    weatherData.registerObserver(current);
    weatherData.registerObserver(stats);

    weatherData.setMeasurements(25.0f, 60, 760);

    weatherData.setMeasurements(28.0f, 55, 758);
  }

}
