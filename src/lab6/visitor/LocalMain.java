package lab6.visitor;

import java.util.List;

public class LocalMain {

  interface ShapeVisitor {
    void visit(Circle c);
    void visit(Square s);
    void visit(Triangle t);
  }

  interface Shape {
    void accept(ShapeVisitor visitor);
  }

  static class Circle implements Shape {
    final double radius;
    Circle(double radius) { this.radius = radius; }

    @Override
    public void accept(ShapeVisitor visitor) {
      visitor.visit(this); // двойная диспетчеризация
    }
  }

  static class Square implements Shape {
    final double side;
    Square(double side) { this.side = side; }

    @Override
    public void accept(ShapeVisitor visitor) {
      visitor.visit(this);
    }
  }

  static class Triangle implements Shape {
    final double base, height;
    Triangle(double base, double height) { this.base = base; this.height = height; }

    @Override
    public void accept(ShapeVisitor visitor) {
      visitor.visit(this);
    }
  }


  static class AreaVisitor implements ShapeVisitor {
    double total = 0;

    @Override public void visit(Circle c)   { total += Math.PI * c.radius * c.radius; }
    @Override public void visit(Square s)   { total += s.side * s.side; }
    @Override public void visit(Triangle t) { total += 0.5 * t.base * t.height; }

    public double getTotal() { return total; }
  }

  static class ExportVisitor implements ShapeVisitor {
    private final StringBuilder sb = new StringBuilder();

    @Override public void visit(Circle c)   { sb.append("circle(r=").append(c.radius).append(")\n"); }
    @Override public void visit(Square s)   { sb.append("square(a=").append(s.side).append(")\n"); }
    @Override public void visit(Triangle t) { sb.append("triangle(b=").append(t.base)
        .append(", h=").append(t.height).append(")\n"); }

    public String getResult() { return sb.toString(); }
  }

  public static void main(String[] args) {
    List<Shape> shapes = List.of(
        new Circle(2),
        new Square(3),
        new Triangle(4, 5)
    );
    AreaVisitor area = new AreaVisitor();
    for (Shape s : shapes) s.accept(area);
    System.out.printf("Суммарная площадь: %.2f%n", area.getTotal());

    ExportVisitor export = new ExportVisitor();
    for (Shape s : shapes) s.accept(export);
    System.out.print(export.getResult());
  }

}
