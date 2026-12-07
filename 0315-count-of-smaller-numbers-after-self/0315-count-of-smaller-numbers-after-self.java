class Solution {

    int[] indices;
    int[] temp;
    int[] count;

    public List<Integer> countSmaller(int[] nums) {

        int n = nums.length;

        indices = new int[n];
        temp = new int[n];
        count = new int[n];

        // Store original indices
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(nums, 0, n - 1);

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            result.add(count[i]);
        }

        return result;
    }

    void mergeSort(int[] nums, int low, int high) {

        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(nums, low, mid);

        mergeSort(nums, mid + 1, high);

        merge(nums, low, mid, high);
    }

    void merge(int[] nums, int low, int mid, int high) {

        int i = low;
        int j = mid + 1;
        int k = low;

        while (i <= mid && j <= high) {

            if (nums[indices[i]] <= nums[indices[j]]) {

                count[indices[i]] += j - (mid + 1);

                temp[k++] = indices[i++];

            } else {

                temp[k++] = indices[j++];

            }
        }

        while (i <= mid) {

            count[indices[i]] += j - (mid + 1);

            temp[k++] = indices[i++];

        }

        while (j <= high) {

            temp[k++] = indices[j++];

        }

        for (int x = low; x <= high; x++) {

            indices[x] = temp[x];

        }
    }
}