// in this problem: we are given an array of non-negative integers where each element represents the maximum jump length at that position. 
// We need to find the minimum number of jumps required to reach the end of the array (starting from the first element). 
// We can assume that we can always reach the end of the array.

public class jumpingGame2 {
    public static int jumps(int[] nums){

        int jumps=0;
        int currentEnd=0;
        int farthest=0;
        
        for(int i=0;i<nums.length-1;i++){
            farthest=Math.max(farthest,i+nums[i]);
            if(i==currentEnd){
                jumps++;
                currentEnd=farthest;
            }
        }
        return(jumps);
    }
    public static void main(String[] args){
       int[][] nums={ {2,3,1,5,4},{2,3,0,1,4},{1,1,1,1}};
        System.out.println(jumpingGame2.jumps(nums[0]));
    }
}