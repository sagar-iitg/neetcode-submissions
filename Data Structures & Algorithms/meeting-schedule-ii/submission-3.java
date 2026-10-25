/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        List<Integer> list1=new ArrayList<>();
        List<Integer> list2=new ArrayList<>();

        for(int i=0;i<intervals.size();i++){
            list1.add(intervals.get(i).start);
            list2.add(intervals.get(i).end);
        }
        
        Collections.sort(list1);
        Collections.sort(list2);

        int currRoom=0;
        int maxRoom=0;

        int start=0;
        int end=0;
        while(start<list1.size() && end<list2.size()){

            if(list1.get(start) <list2.get(end)){
                start++;
                currRoom++;
            }else{
                end++;
                currRoom--;
            }
            maxRoom=Math.max(maxRoom,currRoom);
        }
        return maxRoom;



      


    }
}
