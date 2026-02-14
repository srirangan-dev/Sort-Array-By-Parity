class Solution {
    public int[] sortArrayByParity(int[] nums) {

        int odd=nums.length-1;
        int even=0;
        

    int n=nums.length;
        int arr[]=new int[n];
        

        for(int i:nums){
            if(i%2==0){
                arr[even]=i;
                even++;
                
            }

   else{
        arr[odd]=i;
        odd--;
    }
        }


        
        return arr;
    }
}
