class PrintSubArrays {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };

        int left = 0;
        int right = 0;
        int i = 0;

        while (left <= right) {
            for (i = left; i < right; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();

            if (right == 5) {
                left++;
                right = left;
            }
            if (right < 5) {
                right++;
            }
        }
    }
}