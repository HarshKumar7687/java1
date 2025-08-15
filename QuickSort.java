public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {4, 2, 9, 1, 5, 6};
        quickSort(arr, 0, arr.length - 1);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivot = arr[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                i++;
            }
        }
        int t = arr[i];
        arr[i] = arr[high];
        arr[high] = t;

        quickSort(arr, low, i - 1);
        quickSort(arr, i + 1, high);
    }
}
