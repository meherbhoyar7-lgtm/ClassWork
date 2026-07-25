package KrishnaSIR;

import java.util.Scanner;

class SimpleStack {
    int top;
    int size;
    int[] stack;

    SimpleStack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    void push(int value) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(stack[top--] + " popped");
    }

    void peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Top element: " + stack[top]);
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}

public class StackDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Stack size
        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        SimpleStack s = new SimpleStack(size);

        // Step 2: Enter elements initially
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            s.push(sc.nextInt());
        }

        int choice;
        do {
            System.out.println("\n1.Push\n2.Pop\n3.Peek\n4.Display\n5.Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    s.push(sc.nextInt());
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    s.peek();
                    break;

                case 4:
                    s.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
