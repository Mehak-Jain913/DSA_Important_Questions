public class ArrayIntersection {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 5, 6, 7, 8};

        int[] intersection = findIntersection(arr1, arr2);

        System.out.print("Intersection: ");
        for (int num : intersection) {
            System.out.print(num + " ");
        }
    }


    public static int[] findIntersection(int[] arr1, int[] arr2) {
        int[] result = new int[Math.min(arr1.length, arr2.length)];
        int index = 0;

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    boolean duplicate = false;
                    for(int k = 0; k<index; k++){
                        if(result[k] == arr1[i]){
                            duplicate = true;
                            break;
                        }
                    }
                    if(!duplicate){
                        result[index++] = arr1[i];
                    }
                    break;
                }
            }
        }

        int[] finalResult = new int[index];
        for(int i = 0; i<index; i++){
            finalResult[i] = result[i];
        }
        return finalResult;
    }
}