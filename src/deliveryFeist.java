
import java.util.Arrays;

public class deliveryFeist {
    
    public static int[] maxProfit(int[][] orders) {
        Arrays.sort(orders, (a, b) -> b[1] - a[1]);
        int maxDeadline = 0;
        for (int[] order : orders) {
            maxDeadline = Math.max(maxDeadline, order[0]);
        }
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
    }

    public static void main(String[] args) {
        int[][] orders = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
        int[] result = maxProfit(orders);
        System.out.println("Profit = " + result[0] + ", Orders = " + result[1]);
    }
}
