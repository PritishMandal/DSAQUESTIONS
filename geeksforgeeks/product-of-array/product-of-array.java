class Solution {
    public long product(int[] arr) {
        long product = 1;
        long MOD = 1000000007; // Large product ko control karne aur integer overflow avoid karne ke liye modulo value define ki hai.

        for(int i = 0; i < arr.length; i++) {
            product = (product * arr[i]) % MOD;
        }

        return product;
    }
}