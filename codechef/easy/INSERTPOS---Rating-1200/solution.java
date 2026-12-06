class Solution {
    public int searchInsertPosition(int[] arr, int target) {
        // write your code here 
      
            int i=0;
            int j=arr.length-1;
            while(i<=j){
                int mid=i+(j-i)/2;
                if(arr[mid]==target){
                    return mid;
                }
                else if(arr[mid]>target){
                    j=mid-1;
                }
                else{
                    i=mid+1;
                }
            }
           return i;
    }
}
