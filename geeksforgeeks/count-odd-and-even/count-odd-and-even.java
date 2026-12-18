class Solution {
    public int[] countOddEven(int[] arr) {

        int Odd = 0;
        int Even = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 != 0) {
                Odd++;
            } 
            else {
                Even++;
            }
        }

        return new int[]{Odd, Even};
    }
}