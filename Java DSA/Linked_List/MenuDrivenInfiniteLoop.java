class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class MenuDrivenInfiniteLoop {
    public static Node head = null;

    public static void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public static void deleteNodeValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == value) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }
    }

    public static void updateNodeValue(int oldValue, int newValue) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;
                return;
            }
            temp = temp.next;
        }
        System.out.println("Value not found in the list");
    }

    public static void displayByIndex(int index) {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            if (count == index) {
                System.out.println("Value at index " + index + " is: " + temp.data);
                return;
            }
            count++;
            temp = temp.next;
        }
        System.out.println("Index out of bounds");
    }

    public static void exitAndTerminate() {
        System.out.println("Exiting the program.");
        System.exit(0);
    }

    public static void displayList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert at End");
            System.out.println("2. Delete Node by Value");
            System.out.println("3. Update Node Value");
            System.out.println("4. Display Node by Index");
            System.out.println("5. Display List");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int insertValue = scanner.nextInt();
                    insertAtEnd(insertValue);
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    int deleteValue = scanner.nextInt();
                    deleteNodeValue(deleteValue);
                    break;
                case 3:
                    System.out.print("Enter old value to update: ");
                    int oldValue = scanner.nextInt();
                    System.out.print("Enter new value: ");
                    int newValue = scanner.nextInt();
                    updateNodeValue(oldValue, newValue);
                    break;
                case 4:
                    System.out.print("Enter index to display: ");
                    int index = scanner.nextInt();
                    displayByIndex(index);
                    break;
                case 5:
                    displayList();
                    break;
                case 6:
                    exitAndTerminate();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
