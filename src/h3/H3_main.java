package h3;

public class H3_main {
    public static void main(String[] args) {
        int[] testArray1234 = { 5, 2, 9, 1, 5, 6 };
        testArray1234 = mergeSort(testArray1234);
        printArray(testArray1234);
        test();
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    public static int test() {
        return 0;
    }

    public static int[] mergeSort(int[] array) {
        if (array.length <= 1) {
            return array;
        }
        int mid = array.length / 2;
        int[] left = new int[mid];
        int[] right = new int[array.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = array[i];
        }

        for (int i = mid; i < array.length; i++) {
            right[i - mid] = array[i];
        }
        left = mergeSort(left);
        right = mergeSort(right);
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k] = left[i];
                i++;
                k++;
            } else {
                result[k] = right[j];
                k++;
                j++;
            }
        }
        while (i < left.length) { // wenn i nicht am Ende ist
            result[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) { // wenn j nicht am Ende ist
            result[k] = right[j];
            j++;
            k++;
        }

        return result;
    }

}
