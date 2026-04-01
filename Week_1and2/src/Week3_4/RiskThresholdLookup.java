package Week3_4;

import java.util.*;

public class RiskThresholdLookup {

    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Linear: Found (" + comparisons + " comparisons)");
        else
            System.out.println("Linear: Not found (" + comparisons + " comparisons)");
    }

    public static void binaryFloorCeil(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1, ceil = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + floor +
                ", ceiling: " + ceil +
                " (" + comparisons + " comparisons)");
    }

    public static void insertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length;
        int comparisons = 0;

        while (low < high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }

        System.out.println("Insertion index for " + target + ": " + low +
                " (" + comparisons + " comparisons)");
    }

    public static void main(String[] args) {

        int[] unsorted = {50, 10, 100, 25};
        int[] sorted = {10, 25, 50, 100};

        int target = 30;

        linearSearch(unsorted, target);

        binaryFloorCeil(sorted, target);

        insertionPoint(sorted, target);
    }
}
