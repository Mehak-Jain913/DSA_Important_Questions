//TC=O(n)
public class MergeSortedArrays {

    public static int[] merge(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] merged = new int[n1 + n2];
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                // merged[k++] = arr1[i++];
                merged[k] = arr1[i];
                k++;
                i++;
            } else if (arr1[i] > arr2[j]) {
                // merged[k++] = arr2[j++];
                merged[k] = arr2[j];
                k++;
                j++;
            }

            else {
                merged[k] = arr2[j];
                k++;
                merged[k] = arr1[i];
                k++;
                i++;
                j++;
            }
        }

        while (i < n1) {
            // merged[k++] = arr1[i++];
            merged[k] = arr1[i];
            k++;
            i++;
        }

        while (j < n2) {
            // merged[k++] = arr2[j++];
            merged[k] = arr2[j];
            k++;
            j++;
        }

        return merged;
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 3,4,5, 7 };
        int[] arr2 = { 2, 4, 6, 8 };
        int[] mergedArray = merge(arr1, arr2);

        System.out.print("Merged Array: ");
        for (int num : mergedArray) {
            System.out.print(num + " ");
        }
    }
}

// TC=O(n)