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
        intervals.sort((a,b) -> Integer.compare(a.start,b.end));

        if(intervals.size() ==0) return true;
        int lastEnd=intervals.get(0).end;
        for(int i=1;i<intervals.size();i++ ){
            int start = intervals.get(i).start;
            int end = intervals.get(i).end;
            if(start >= lastEnd){
                lastEnd = end;
            }
            else{
                return false;
            }
           
        }
        return true;
    }
}
