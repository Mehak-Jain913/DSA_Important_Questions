import java.util.LinkedList;

public class UsingCollectionFramework {
    public static void main(String[] args) {
        LinkedList<String> List = new LinkedList<>();
        List.addFirst("Name");
        List.addFirst("My");
        List.addFirst("a");
        List.add("is");
        List.addLast("Mehak");
        List.add("MunMun");
        List.add("Jain");
        List.removeFirst();
        List.remove(2);
        List.removeLast();
        for (int i = 0; i < List.size(); i++) {
            System.out.print(List.get(i) + "->");
        }
        System.out.println("null");
        for (String s : List) {
            if (s.equals("Mehak")) {
                System.out.println(" Found " + s);
            }
        }
    }
}
