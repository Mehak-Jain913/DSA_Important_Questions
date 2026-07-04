import java.util.LinkedList;
import java.util.List;

public class BubbleLinkedList {

    // public static void bubbleSort(List<Integer> list) {
    //     int n = list.size();
    //     boolean swapped;
    //     for (int i = 0; i < n - 1; i++) {
    //         swapped = false;
    //         for (int j = 0; j < n - i - 1; j++) {
    //             if (list.get(j) > list.get(j + 1)) {
    //                 Integer temp = list.get(j);
    //                 list.set(j, list.get(j + 1));
    //                 list.set(j + 1, temp);
    //                 swapped = true;
    //             }
    //         }
    //         if (!swapped) break;
    //     }
    //     System.out.println(list);
    // }

    public static void bubbleSort(List<Integer> list){
        for(int i=0;i<list.size()-1;i++){
            for(int j=0;j<list.size()-i-1;j++){
                if(list.get(j)>list.get(j+1)){
                    int temp=list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }
        System.out.println(list);
    }

    public static void main(String[] args){
        List<Integer>list=new LinkedList<>();
        list.add(2);
        list.addFirst(1);
        list.add(4);
        list.add(3);
        list.add(9);
        System.out.println("Before Sorting");
        System.out.println(list);
        System.out.println("After Sorting");
        bubbleSort(list);
    }
}
