class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1;
        int lastArrows = points[0][1];
        for(int i = 1; i<points.length; i++){
            if(lastArrows < points[i][0]){
                arrows++;
                lastArrows = points[i][1];
            }
        }
        return arrows;
    }
}