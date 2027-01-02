class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] max = new int[26];
        for(int i =0;i<chars.length();i++){
            max[chars.charAt(i) -'a'] = limits[i];
        }
        int totalScore = 0;

        for(int i =0;i<word.length();i++){
            int idx = word.charAt(i)-'a';
            if(max[idx]>0){
                totalScore++;
                max[idx]--;
            }
        }
        return totalScore;
    }
}