
 class Solution{
    public static int[] bubbleSort(int[] nums){

        int n=nums.length;

        for(int i=0;i<n;i++){
            
            for(int j=0;j<n-i-1;j++){
                if(nums[j]>nums[j+1]){
                    int temp;
                    temp=nums[j+1];
                    nums[j+1]=nums[j];
                    nums[j]=temp;
                }
            }
            
        }
        //printing the array
        for (int num : nums){
            System.out.print( num + " ");
        } 
        return nums;       
    }
    public static void main(){
        int nums[]= {49,50,23,7,29,19,45,25,90,246,146,67,14};
        
        bubbleSort(nums);

       }
}