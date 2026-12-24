class Solution {
    int missingNum(int arr[]) {
        // code here
        Arrays.sort(arr);
        
        
        if(arr[0] != 1){
                return 1;
            }
        
        for(int i=0; i<arr.length-1; i++){
            
            if( arr[i+1] != i+2 ){
                return i+2;
            }
            
           
        }
         return arr.length+1;
    }
}