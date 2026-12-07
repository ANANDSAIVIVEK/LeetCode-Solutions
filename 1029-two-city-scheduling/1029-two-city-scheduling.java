class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs, (a,b) -> Integer.compare(a[0]-a[1], b[0]-b[1]));
        int totalCost = 0;
        int firstHalf = 0;
        int secondHalf = 0;

        for(int i = 0;i<costs.length/2;i++){
            firstHalf += costs[i][0];
        }
        for(int i = costs.length/2;i<costs.length;i++){
            secondHalf += costs[i][1];
        }
        return firstHalf+secondHalf;
    }
}