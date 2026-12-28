class Solution {
    public ArrayList<Integer> alternateSort(int[] arr) {

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        ArrayList<Integer> ans = new ArrayList<>();

        while (left <= right) {

            ans.add(arr[right--]);

            if (left <= right) {
                ans.add(arr[left++]);
            }
        }

        return ans;
    }
}