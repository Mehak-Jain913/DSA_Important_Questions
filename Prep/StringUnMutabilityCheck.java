public class StringUnMutabilityCheck {

    public static void main(String[] args){
        String str = "hello";

        // str.concat(" World"); // Attempt to modify the string
        // System.out.println(str); // Output will still be "Hello"

        char[] arr = str.toCharArray();
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[i]>arr[j+1]){

                    // Strings are immutable, so we cannot swap characters directly
                    // Instead, we would need to create a new string if we wanted to change it
                    // This is just to illustrate that we cannot modify the original string
                    // char temp = str.charAt(j);
                    // str.charAt(j) = str.charAt(j+1); // This line would
                    // str.charAt(j+1) = temp; // This line would cause a compilation error not compile

                   char temp = arr[j];
                   arr[j] = arr[j+1];
                   arr[j+1] = temp;
                }
            }
        }
        String sorted = new String(arr);
        System.out.println(sorted);
    }
}
