public class binarySearch {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 14, 15, 17, 18 };
        int target = 15;
        System.out.println(findRange(arr, target));
    }

    static int findRange(int[] arr, int target) {
        // first finding the range of array
        // first start with the box;
        int start = 0;
        int end = 1;
        // condition for target to lie in the range;
        while (target < arr[end]) {
            // my new start will be
            int newStart = end + 1;
            // doubling the size of box
            // end = previous end + size of box*2
            end = end + (end - start + 1) * 2;
            start = newStart;
        }
        return BinarySearch(arr, target, start, end);

    }

    static int BinarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
