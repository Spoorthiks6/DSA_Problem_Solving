import java.util.Arrays;
import java.util.PriorityQueue;

public class EventsAllocation {
    public static int minEventStages(int[][] events) {
        if(events.length==0){
            return 0;
        }
        Arrays.sort(events,(a,b)-> a[0]-b[0]);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(events[0][1]);
        for(int i=1;i<events.length;i++){
            if(events[i][0]>=pq.peek()){
                pq.poll();
            }
            pq.add(events[i][1]);
        }
        return pq.size();

    }

    public static void main(String[] args) {
        int[][] events ={{7,11},{9,13},{0,5}};
        System.out.println(minEventStages(events));

    }
}



/* 

boolean[] schedule = new boolean[maxDeadline + 1];
        int totalProfit = 0;
        int completedOrders = 0;

        for (int[] order : orders) {
            for (int day = order[0]; day > 0; day--) {
                if (!schedule[day]) {
                    schedule[day] = true;
                    totalProfit += order[1];
                    completedOrders++;
                    break;
                }
            }
        }
        return new int[]{totalProfit, completedOrders};
        */