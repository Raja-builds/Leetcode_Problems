class Solution {
    public int[] sortedSquares(int[] nums) {
       int left=0 ;
       int[] arr=new int[nums.length];
       int right = nums.length-1;
       int k =nums.length-1;
       while(left<=right){
        // comparing abs values cuz may be values with negative signs can have larget squares
        if(Math.abs(nums[left])<Math.abs(nums[right])){
            arr[k]=nums[right]*nums[right];
            k--;
            right--;
        }else{
            arr[k]=nums[left]*nums[left];
            k--;
            left++;
        }
       }
       return arr;
    }
}
