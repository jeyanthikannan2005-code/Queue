import java.util.Scanner;
public class Main {
    int front = -1;
    int rear = -1;

    String[] order = new String[5];

    Scanner sc = new Scanner(System.in);
    Scanner se = new Scanner(System.in);

    public static void main(String[] args) {

        Main j1 = new Main();
        j1.menu();

    }

    void menu() {
        boolean result = true;

        do {
            System.out.println("\nChoose any one:");
            System.out.println("1. Add Order");
            System.out.println("2. Serve Order");
            System.out.println("3. View Next Order");
            System.out.println("4. Display All Orders");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter order: ");
                se.nextLine();
                String name = se.nextLine();
                add(name);
            }

            else if (choice == 2) {
                serve();
            }

            else if (choice == 3) {
                view();
            }

            else if (choice == 4) {
                display();
            }

            else {
                System.out.println("Exiting...");
                result = false;
            }

        } while (result);
    }

    void add(String name) {

        if (rear == 4) {
            System.out.println("Order queue is full");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            order[rear] = name;
            System.out.println("Order added: " + name);
        }
    }

    void serve() {

        if (front == -1 || front > rear) {
            System.out.println("No orders to serve");
        } else {
            System.out.println("Served order: " + order[front]);
            front++;
        }
    }

    void view() {

        if (front == -1 || front > rear) {
            System.out.println("No pending orders");
        } else {
            System.out.println("Next order: " + order[front]);
        }
    }

    void display() {

        if (front == -1 || front > rear) {
            System.out.println("No orders available");
        } else {
            System.out.print("Pending orders: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(order[i] + " ");
            }
            System.out.println();
        }
    }


}
