import java.util.Arrays;   //SC=O(n),TC=n+n+n+n=O(n)
public class Set {
  public static void main(String[] args) {
    int arr[] = { 1, 4, -2, 5, 7, -8, 2, 9, 11 };
    // int arr[] = { 1,2,3,4,-1,-2,-3,-4,-5};
    int n = arr.length;
    int a = 0;
    int b = 0;
    for (int i = 0; i < n; i++) {
      if (arr[i] >= 0) {
        a++;
      } else if (arr[i] < 0) {
        b++;
      }
    }
    int P[] = new int[a];
    int Q[] = new int[b];
    int x = 0;
    int y = 0;
    for (int i = 0; i < n; i++) {
      if (arr[i] >= 0) {
        P[x] = arr[i];
        x++;
      } else if (arr[i] < 0) {
        Q[y] = arr[i];
        y++;
      }
    }
    System.out.println(Arrays.toString(arr));
    System.out.println(Arrays.toString(P));
    System.out.println(Arrays.toString(Q));
    int[] mergedArray = merge(P, Q);
    System.out.print("Set Array: ");
    System.out.println(Arrays.toString(mergedArray));
  }

  
  public static int[] merge(int[] arr1, int[] arr2) {
    int n1 = arr1.length;
    int n2 = arr2.length;
    int[] merged = new int[n1 + n2];
    int i = 0, j = 0, k = 0;
    int Minimum = Math.min(n1, n2);
    while (i < n1 && j < n2 && k < Minimum) {
      merged[2 * k] = arr1[i];
      merged[(2 * k) + 1] = arr2[j];
      k++;
      i++;
      j++;
    }
    int s = k + Minimum;// s=2+2=4
    while (i < n1 && s < n1 + n2) {
      // merged[k++] = arr1[i++];
      merged[s] = arr1[i];
      s++;
      i++;
    }

    while (j < n2) {
      // merged[k++] = arr2[j++];
      merged[s] = arr2[j];
      s++;
      j++;
    }
    return merged;
  }
}

// SC=O(n),TC=O(n)
// import java.util.Arrays;

// public class Set{
// public static void main(String[] args) {
// int arr[]={1,2,3,4,-1,-2,-3,-4,-5};
// int n=arr.length;

// int[] array=new int[10];
// int k=0;
// int s=1;
// for(int i=0;i<n;i++){
// if(arr[i]>=0){
// array[k]=arr[i];
// k=k+2;
// }
// }
// for(int j=0;j<n;j++){
// if(arr[j]<0){
// array[s]=arr[j];
// s=s+2;
// }
// }
// System.out.println(Arrays.toString(array));
// }
// }

/* Not Valid for all */
