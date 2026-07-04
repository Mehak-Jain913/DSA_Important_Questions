public class ArrayMutabilityCheck {

    public static void modifyArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] *= 2; // Double each element in the array
        }
    }

    public static void Sort(int[] arr) {
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void main(String[] args){
        int[] numbers = {1, 3, 2, 4, 5};
        modifyArray(numbers);
        Sort(numbers);
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}
