// import java.util.Arrays;
// public class Duplicate {
//     public static void main(String[] args){
//         int arr[]={1,2,5,4,4,3,4,5};
//         int n=arr.length;
//         Arrays.sort(arr);
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 if(arr[i]==arr[j]){
//                     System.out.print(arr[i]+" ");
//                 }
//             }
//         }
//     }
// }

import java.util.Arrays;

public class Duplicate {
    public static void main(String[] args){
    int[] arr={1,1,2,1,1,1,0,1,1,1};
    System.out.println("The Elements of Array are: ");
    System.out.println(Arrays.toString(arr));
    duplicates(arr);
    }
    
    public static void duplicates(int arr[]) {
        /*
         * [1, -1, 2, -1, -1, -1, 0, -1, -1, -1]
         * i = 0
         * j = 1
         */
        boolean visited;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != -1) {
                visited = true;
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        arr[j] = -1;
                        if (visited == true) {
                            System.out.println(arr[i]);
                            visited = false;
                        }
                    }

                }
            }
        }
    }
}
    
