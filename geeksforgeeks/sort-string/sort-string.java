class Solution {
    public String sortString(String s) {

        char arr[] = s.toCharArray();

        Arrays.sort(arr);// inbuild method

        return new String(arr);
    }
}        