public class marseSortArray {
    public static void main(String[] args) {
        int[] nums1 = {11,33,42,62};
        int[] nums2 = {26,54,69,81,94};
        int n = nums1.length;
        int m = nums2.length;
        int[] nums3 = new int[n + m];

        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (nums1[i] <= nums2[j]) {
                nums3[k] = nums1[i];
                i++;
            } 
            else {
                nums3[k] = nums2[j];
                j++;
            }
            k++;
        }
        if (i == n) {
            while (j < m) {
                nums3[k] = nums2[j];
                j++;
                k++;
            }
        }
        else if (j == m) {
            while (i < n) {
                nums3[k] = nums1[i];
                i++;
                k++;
            }
        }

        for (int ele : nums3) {
            System.out.print(ele + " ");
        }
    }
}
