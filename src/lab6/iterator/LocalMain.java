package lab6.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LocalMain {

  static class Box<T> implements Iterable<T> {
    private final Object[] items;
    private int size = 0;

    public Box(int capacity) {
      items = new Object[capacity];
    }

    public void add(T item) {
      if (size == items.length) throw new IllegalStateException("Box is full");
      items[size++] = item;
    }

    @Override
    public Iterator<T> iterator() {
      return new BoxIterator();
    }

    private class BoxIterator implements Iterator<T> {
      private int cursor = 0;

      @Override
      public boolean hasNext() {
        return cursor < size;
      }

      @Override
      public T next() {
        if (!hasNext()) throw new NoSuchElementException();
        return (T) items[cursor++];
      }
    }
  }

  public static void main(String[] args){

    Box<String> box = new Box<>(5);
    box.add("A");
    box.add("B");
    box.add("C");

    for (String s : box) {
      System.out.println(s);
    }

    Iterator<String> it = box.iterator();
    while (it.hasNext()) {
      System.out.println(it.next());
    }

  }

}
