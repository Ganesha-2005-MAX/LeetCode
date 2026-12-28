class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        slove(s,0,new ArrayList<>(),res);
        return res;
    }
    public void slove(String s, int i,List<String> CP,List<List<String>> res){
        if(i==s.length()){
            res.add(new ArrayList<>(CP));
            return;
        }
        for(int j = i;j<s.length();j++){
            if(isP(s,i,j)){
                CP.add(s.substring(i,j+1));
                slove(s,j+1,CP,res);
                CP.remove(CP.size()-1);
            }
        }
    }
    public boolean isP(String s, int left,int right){
        while(left<right){
            if(s.charAt(left++)!=s.charAt(right--)){
                return false;
            }
        }
        return true;
    }
}