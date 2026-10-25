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
        intervals.sort(Comparator.comparingInt(interval -> interval.start));
        int n=intervals.size();
        if(n==0) return true;
        int first=intervals.get(0).start;
        int second=intervals.get(0).end;
        for(int i=1;i<n;i++){
            int tempFirst=intervals.get(i).start;
            int tempSecond=intervals.get(i).end;
            if(second>tempFirst) return false;
            first=tempFirst;
            second=tempSecond;

            
        }
        return true;

    }
}
