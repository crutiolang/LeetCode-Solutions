class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Character> charmap = new HashMap<>();
        Map<Character,Character> reversemap = new HashMap<>();

        for(int i=0;i<s.length();i++){
            char original= s.charAt(i);
            char replacement= t.charAt(i);
            if(!charmap.containsKey(original)){
                if(!reversemap.containsKey(replacement)){
                    charmap.put(original,replacement);
                    reversemap.put(replacement,original);
                }
                else{
                    return false;
                }
            }
            else{
                char newchar = charmap.get(original);
                if(newchar!=replacement){
                    return false;
                }
            }
        }  
        return true;  
    }
}