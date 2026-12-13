class Solution {
    public int compress(char[] chars) {
        int i = 1;
        int count = 1;
        int j = 0;
        while(i <= chars.length){

            if(i<chars.length && chars[i] == chars[i-1]){
                count ++;
            }
            else{
                chars[j++] = chars[i-1];
                if(count > 1) {
                    for(char ch: String.valueOf(count).toCharArray()){
                        chars[j++] = ch;
                    }
                }
                count = 1;
            }
            i++;
        }
        return j;
    }
}