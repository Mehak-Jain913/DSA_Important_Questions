import java.util.LinkedList;

public class BasicOperationLinkedList {
    public static void main(String[] args) {
        LinkedList<String> List = new LinkedList<String>();
        List.add("A");// By default add in last
        List.add("B");
        List.addLast("C");
        List.add("D");
        List.add("E");
        List.addFirst("Start");
        List.removeFirst();
        List.removeLast();
        List.remove();// By default remove from starting
        List.remove(2); // Remove element at index 2
        for (String s : List) {// Iterate through the LinkedList
            if (s.equals("C")) { // Check for a specific element
                System.out.println("Element found: " + s);

            }
        }
        for (int i = 0; i < List.size(); i++) {
            System.out.print(List.get(i) + "->");
        }
        System.out.print("null");
        int size = List.size();
        System.out.println("\nSize of the Linked List: " + size);
    }
}
