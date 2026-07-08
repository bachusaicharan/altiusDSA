public class Solution {
    public static int rob (int []nums){
        int first=0;
        int second=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i%2==0)second+=nums[i];
            else first+=nums[i];
            
        }
        return Math.max(first,second);
    }
    // public static void main(String []args)
    // {
    //     int []arr= {2,7,9,3,1};
    //     System.out.print(rob(arr));
    // }
}
