class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] years = new int[101];
        int maxPop = 0;
        for(int i = 0;i<logs.length;i++){
            int birth = logs[i][0]-1950;
            int death = logs[i][1]-1950;
            years[birth]++;
            years[death]--;
        }
        int population = 0;
        int result = 1950;
        for(int i = 0;i<years.length;i++){
            population += years[i];
            if(population > maxPop){
                maxPop = population;
                result = 1950+i;
            }
        }
        return result;
    }
}