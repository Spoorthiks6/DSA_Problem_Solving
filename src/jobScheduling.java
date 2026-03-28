
import java.util.Arrays;

public class jobScheduling {
    static class Job{
        int startTime;
        int endTime;
        int profit;

        public Job(int startTime, int endTime, int profit) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.profit = profit;
        }

    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n= startTime.length;
        Job[] jobs=new Job[n];
        for(int i=0;i<n;i++){
            jobs[i]=new Job(startTime[i], endTime[i], profit[i]);
        }
        Arrays.sort(jobs, (a, b) -> a.endTime - b.endTime);
        int[] dp=new int[n];
        dp[0]=jobs[0].profit;
        for(int i=1;i<n;i++){
            int includeProfit=jobs[i].profit;
            int l=0, r=i-1;
            while(l<=r){
                int mid=l+(r-l)/2;
                if(jobs[mid].endTime<=jobs[i].startTime){
            
                    includeProfit=Math.max(includeProfit, dp[mid]+jobs[i].profit);  
    }
}             dp[i]=Math.max(dp[i-1], includeProfit);
        }
    return dp[n-1];
    }
}

