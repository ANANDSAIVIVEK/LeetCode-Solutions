class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] changes = new int[1001];
        int passengers = 0;
        for(int i = 0;i<trips.length;i++){
            int pickup = trips[i][1];
            int dropoff = trips[i][2];
            changes[pickup] += trips[i][0];
            changes[dropoff] -= trips[i][0];
            
        }
        for(int i = 0;i<changes.length;i++){
passengers += changes[i];
            if(passengers > capacity) return false;
        }
        return true;
    }
}