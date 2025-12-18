package CA2313.Ch5;

import java.util.Scanner;

class CircularArray {

    int[] arr;
    int size;
    int front = -1;
    int rear = -1;

    int duplicate = 0;

    CircularArray(int size) {
        this.size = size;
        arr = new int[size];
    }

    // Duplicate
    void checkDuplicate(int value) {
        duplicate = 0;

        if (front == -1)
            return;

        int i = front;

        do {
            if (arr[i] == value) {
                duplicate = 1;
                return;
            }
            i = (i + 1) % size;
        } while (i != (rear + 1) % size);
    }
    // Adding
    void add(int value) {
        if ((rear + 1) % size == front) {
            System.out.println("Queue is full");
            return;
        }

        checkDuplicate(value);

        if (duplicate == 1) {
            System.out.println("Duplicate not allowed: " + value);
            return;
        }

        if (front == -1)
            front = 0;

        rear = (rear + 1) % size;
        arr[rear] = value;
    }

    // Remove
    void remove() {
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Removed: " + arr[front]);

        if (front == rear)
            front = rear = -1;
        else
            front = (front + 1) % size;
    }

    // Display
    void display() {
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        int i = front;
        while (1 == 1) {
            System.out.print(arr[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % size;
        }
        System.out.println();
    }
    // Search
    void search(int value) {
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        int pos = 1;
        int i = front;
        while (1 == 1) {
            if (arr[i] == value) {
                System.out.println("Found at position " + pos);
                return;
            }

            if (i == rear)
                break;

            i = (i + 1) % size;
            pos++;
        }
        System.out.println("Not found");
    }



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = input.nextInt();

        CircularArray q = new CircularArray(size);

        System.out.println("Enter elements:");
        for (int i = 0; i < size; i++) {
            q.add(input.nextInt());
        }

        q.display();
        q.remove();
        q.display();

        System.out.print("Search element: ");
        q.search(input.nextInt());
    }
}
