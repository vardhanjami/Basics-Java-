public class MergeSortExample {

    public static void mergeSort(int arr[]) {
        int len = arr.length;
        if (len <= 1) return; // Base case

        int mid = len / 2;
        int[] leftArr = new int[mid];
        int[] rightArr = new int[len - mid];

        // Split array into left and right
        for (int i = 0; i < mid; i++) {
            leftArr[i] = arr[i];
        }
        for (int i = mid; i < len; i++) {
            rightArr[i - mid] = arr[i];
        }

        // Recursive calls
        mergeSort(leftArr);
        mergeSort(rightArr);

        // Merge sorted halves
        merge(leftArr, rightArr, arr);
    }

    public static void merge(int leftArr[], int rightArr[], int arr[]) {
        int leftSize =arr.length/2;
        int rightSize = arr.length-leftSize;
        int i = 0, l = 0, r = 0;

        // Merge both arrays
        while (l < leftSize && r < rightSize) {
            if (leftArr[l] < rightArr[r]) {
                arr[i] = leftArr[l];
                i++;
                l++;
            } else {
                arr[i] = rightArr[r];
                r++;
                i++;
            }
        }

        // Copy remaining elements
        while (l < leftSize) {
            arr[i] = leftArr[l];
            i++;
            l++;
        }
        while (r < rightSize) {
            arr[i] = rightArr[r];
            r++;
            i++;
        }
    }

    public static void main(String[] args) {
        int arr[] = {4, 7, 9, 3, 1, 6, 2, 8, 5};

        System.out.println("Original Array:");
        for (int n : arr) System.out.print(n + " ");

        mergeSort(arr);

        System.out.println("\nSorted Array:");
        for (int n : arr) System.out.print(n + " ");
    }
}
