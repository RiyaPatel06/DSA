class Solution {
    public int maxProduct(int[] nums) {
        int prod1=1;
        int max1=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(prod1==0) prod1=1;
            prod1=prod1*nums[i];
            if(prod1>max1){
                max1=prod1;
            }
            

        }
        int prod2=1;
        int max2=Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--){
             if(prod2==0) prod2=1;
            prod2=prod2*nums[i];
            if(prod2>max2){
                max2=prod2;
            }

        }
        return Math.max(max1,max2);
        

    }
}