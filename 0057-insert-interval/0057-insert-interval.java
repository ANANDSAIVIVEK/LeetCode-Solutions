class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int []> list = new ArrayList<>();
        int i = 0;

// add intervals less than new interval first integer
        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            list.add(new int[]{intervals[i][0], intervals[i][1]});
            i++;
        }

        int start = newInterval[0];
        int end = newInterval[1];
//adding overlapping intervals in new interval
        while(i<intervals.length && intervals[i][0] <= end){
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        list.add(new int[]{start, end});
// adding later intervals
while(i<intervals.length){
    list.add(intervals[i]);
    i++;
}
  return list.toArray(new int[list.size()][]);
    }
}