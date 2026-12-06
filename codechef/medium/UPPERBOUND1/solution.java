 static int upperBound(int[] nums, int x) {
     //write code here...
     int i=0;
     int j=nums.length-1;
     int ans=nums.length;
     while(i<=j){
         int mid=i+(j-i)/2;
         
          if(nums[mid]>x){
             ans=mid;
            j=mid-1;
         }
         else{
            i=mid+1;
         }
     }
     return ans;
 }