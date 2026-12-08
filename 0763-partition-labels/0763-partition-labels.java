class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] highIndex = new int[26];
        for(int i = 0;i<s.length();i++){
            highIndex[s.charAt(i)-'a'] =  i;
        }
        int start = 0;
        int end = 0;
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i<s.length();i++)
        {
            end = Math.max(end, highIndex[s.charAt(i)-'a']);
            if(i == end){
list.add(end-start+1);
start = i+1;
            }
        }
        return list;
    }
}