import java.util.*;

public class Main {

  static class MyStack {

    // private data members
    private int arr[];
    private int capacity;
    private int top;

    // constructor
    public MyStack(int capacity) {
      this.capacity = capacity;
      this.arr = new int[capacity];
      this.top = -1;
    }

    // public methods
    public void push(int value) {
      // Overflow Case
      if(top == capacity-1) {
        System.out.println("Can't Insert Element, Stack Overflow!");
        return;
      }
      else {
        top++;
        arr[top] = value;
      }
    }

    public void pop() {
      // Underflow Case
      if(top == -1) {
        System.out.println("Can't Delete Element, Stack Underflow!");
        return;
      }
      else {
        arr[top] = -1;
        top--;
      }
    }

    public int peek() {
      if(top == -1) {
        System.out.println("No Element in Stack");
        return -1;
      }
      else {
        return arr[top];
      }
    }

    public int size() {
      return top + 1;
    }

    public int getCapacity() {
      return this.capacity;
    }

    public boolean isEmpty() {
      if(top == -1) {
        return true;
      }
      else {
        return false;
      }
    }

    // public void print(){
    //   while(!isEmpty()) {
    //     System.out.println(peek() + " ");
    //     pop();
    //   }
    // }
  }

  public static void printStack(MyStack st) {
    while(!st.isEmpty()) {
      System.out.println(st.peek() + " ");
      st.pop();
    }
  }

  public static void main(String[] args) {

    MyStack st = new MyStack(10);

    System.out.println(st.size());
    st.push(10);
    System.out.println(st.size());
    st.pop();
    System.out.println(st.size());
    st.pop();
    System.out.println(st.size());

    st.push(10);
    st.push(20);
    st.push(30);
    st.push(40);
    st.push(50);

    //st.print();
    Main.printStack(st);
  }
}
