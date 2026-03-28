public class ShipPackages {
    public int shipWithinDays(int[] weights, int days) {
        int left=0;int right=0;
        for(int w:weights){
            left=Math.max(left,w);
            right+=w;
        }
        int answer=right;
        while(left<right){
            int mid=left+(right-left)/2;
            int requiredDays=1;int currentLoad=0;
            for(int w:weights){
                if(currentLoad+w>mid){
                    requiredDays++;
                    currentLoad=0;
                }
                currentLoad+=w;
            }
            if(requiredDays<=days){
                answer=mid;
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return answer;
    }
}
