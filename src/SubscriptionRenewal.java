
import java.util.Scanner;


public class SubscriptionRenewal {

    public static int longestValidWindow(int[] days, int k) {
        int maxLength = 0;
        int start = 0;

        for (int end = 0; end < days.length; end++) {
            while (days[end] - days[start] > k) {
                start++;
            }
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
            
    }
    
    public static void main(String[] args) {
        int[] days = {1, 3, 5, 7, 9};
        System.out.println("enter value of k");
        Scanner sc= new Scanner(System.in);
        int k = sc.nextInt();
        System.out.println(longestValidWindow(days, k));
    }
}
