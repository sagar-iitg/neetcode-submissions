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
    public boolean canAttendMeetings(List<Interval> intervals) {
     intervals.sort(Comparator.comparingInt(i -> i.end));
     System.out.println(intervals);
    //  int x=intervals.get(0).start;
    //  int y=intervals.get(0).end;

       for(int i=1;i<intervals.size();i++){

            if(intervals.get(i-1).end>intervals.get(i).start){
                return false;
            }
          
       }
       return true;
    }
}
