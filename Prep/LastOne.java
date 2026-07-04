
//Josephus problem
import java.util.ArrayList;

public class LastOne {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        System.out.println("The Elements of ArrayList is : " + list);
        int index = 0;
        while (list.size() > 1) {
            // Move to next person (kill the next one)
            index = (index + 1) % list.size();
            list.remove(index);
        }
        System.out.println("Last person alive: " + list.get(0));
    }
}
