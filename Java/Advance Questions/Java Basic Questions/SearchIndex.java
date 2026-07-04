//3D Array -> Find the index of a target element

import java.util.Scanner;

public class SearchIndex {
    public static void main(String[] args) {
        int[][][] arr = {
                { { 1, 2, 3 }, { 4, 5, 6 } },
                { { 7, 8, 9 ,19}, { 10, 11, 12 } },
                { { 13, 14, 15 }, { 16, 17, 18 } }
        };
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the target element to search: ");
        int target = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    if (arr[i][j][k] == target) {
                        found = true;
                        System.out.println("Found at index: [" + i + "][" + j + "][" + k + "]");
                    }
                }
            }
        }
        if (!found) {
            System.out.println("Not Found");
        } else {
            System.out.println("Element is present in the array");
        }
        sc.close();
    }
}