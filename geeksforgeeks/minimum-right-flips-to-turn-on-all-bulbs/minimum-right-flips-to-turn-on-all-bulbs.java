class Solution {
    public int countFlips(int[] arr) {

        int flips = 0;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];

            if (flips % 2 == 1) {
                current = 1 - current;
            }

            if (current == 0) {
                flips++;
            }
        }

        return flips;
    
        
    }
}