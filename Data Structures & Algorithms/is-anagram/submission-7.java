class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> h = new HashMap<>();
        int n = s.length();
        int m = t.length();
        if(n != m) return false;
        for(int i = 0; i<n; i++){
            char c = s.charAt(i);
            h.put(c, h.getOrDefault(c, 0)+1);
        }
        for(int i = 0; i<m; i++){
            char c = t.charAt(i);
            if(!h.containsKey(c)){
                return false;
            }
            else{
                h.put(c, h.get(c)-1);
            }
        }
        for(char e : h.keySet()){
            if(h.get(e)!= 0){
                return false;
            }
        }
        return true;
    }
}
