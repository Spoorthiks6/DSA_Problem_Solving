
import java.util.ArrayList;
import java.util.List;

public class SubsetViaBitmask {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        for(int mask=0; mask<(1<<n); mask++){
            List<Integer> subset = new ArrayList<>();
            for(int j=0; j<n; j++){
                if((mask & (1<<j)) != 0){
                    subset.add(nums[j]);
                }
            }
            ans.add(subset);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = subsets(nums);
        System.out.println(result);
    }
}
