/*/ N=348, available notes are 100,50,20,10,5,2,1, end result should be 8
100-3
50-0
20-2
10-0
5-1
2-1
1-1
total-8 */
//greedy approached used- no backtracking , we check and move forward and don't go back to check past conditions
public class MinNumberOfNotes {
    public static void main(String[] args){
        int amount=348;
        int[] notes={100,50,20,10,5,2,1};
        int count=0;
        for(int note: notes){
             if(amount>=note){
                int num = amount/note;
                count+=num;
                amount= amount%note;
                System.out.println(note+"-"+num);

                
            }

}
System.out.println("min" +count);
    }
}
