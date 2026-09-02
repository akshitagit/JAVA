package binarysearch.java.main;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SearchBinaryRecusirve {

    private static final Logger log = Logger.getLogger(SearchBinaryRecusirve.class.getName());

    public static void main(String[] args) {
        final int maxSize = 1000;

        executeSearchAndLog(6, generateValue(maxSize));
    }

    public static int[] generateValue(int size) {
        int[] value = new int[size];
        for (int i = 0; i < value.length; i++) {
            value[i] = i + 1;
        }
        return value;
    }

    public static int search(int target, int[] value) {
        return searchRecursive(target, value, 0, value.length - 1);
    }

    private static int searchRecursive(int target, int[] value, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        if (value[mid] == target) {
            return mid;
        } else if (value[mid] < target) {
            return searchRecursive(target, value, mid + 1, right);
        } else {
            return searchRecursive(target, value, left, mid - 1);
        }
    }

    public static void executeSearchAndLog(int target, int[] size) {
        int index = search(target, size);

        if (index != -1) {
            log.log(Level.INFO, "Target {0} found at index {1}.", new Object[]{target, index});
        } else {
            log.log(Level.INFO, "Target {0} not found in the array.", target);
        }
    }
}
