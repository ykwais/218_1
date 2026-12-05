package lab6.memento;

import java.util.Stack;
import lab6.memento.LocalMain.Editor.Memento;

public class LocalMain {

  static class Editor {
    private String text = "";
    private int cursorPosition = 0;

    public void type(String newText) {
      text = text + newText;
      cursorPosition = text.length();
    }

    public String getText() {
      return text;
    }
    public int getCursorPosition() {
      return cursorPosition;
    }

    public Memento save() {
      return new Memento(text, cursorPosition);
    }

    public void restore(Memento memento) {
      this.text = memento.text;
      this.cursorPosition = memento.cursorPosition;
    }

    public static final class Memento {
      private final String text;
      private final int cursorPosition;

      private Memento(String text, int cursorPosition) {
        this.text = text;
        this.cursorPosition = cursorPosition;
      }
    }
  }

  static class History {
    private final Stack<Memento> undoStack = new Stack<>();

    public void push(Memento memento) {
      undoStack.push(memento);
    }

    public Memento pop() {
      return undoStack.isEmpty() ? null : undoStack.pop();
    }

    public boolean isEmpty() {
      return undoStack.isEmpty();
    }
  }


  public static void main(String[] args) {
    Editor editor = new Editor();
    History history = new History();

    editor.type("Hello");
    history.push(editor.save());

    editor.type(", world");
    history.push(editor.save());

    editor.type("!!!");
    System.out.println("Сейчас: " + editor.getText());

    editor.restore(history.pop());
    System.out.println("После undo: " + editor.getText());

    editor.restore(history.pop());
    System.out.println("После undo: " + editor.getText());
  }

}
