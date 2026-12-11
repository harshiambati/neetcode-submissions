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
        // sort the intervals by comparing their start
        // comparator is your judge
        Collections.sort(intervals, Comparator.comparingInt(i -> i.start)); 

        // start at 2nd interval
        for(int i = 1; i < intervals.size(); i++){
            Interval i1 = intervals.get(i - 1); // get previous interval
            Interval i2 = intervals.get(i); // current interval

            if(i1.end > i2.start){ // compare the end of the previous to beginning of next
                return false;
            }
        }
        return true;
    }
}
