class Solution {
    public int longestPalindrome(String s) {
        int odd = 0;
        HashMap<Character,Integer> mp = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            char c = s.charAt(i);
            mp.put(c, mp.getOrDefault(c,0)+1);
            if(mp.get(c) % 2 == 1) odd++;
            else odd--;
        }
        if(odd > 1) return s.length() - odd + 1;
        return s.length();
    }
}