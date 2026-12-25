class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> temp = new HashMap<>();
        HashMap<Character, Integer> temp1 = new HashMap<>();

        if(s.length() != t.length())
            return false;

        for(int i = 0; i < s.length(); i++) {

            temp.put(s.charAt(i),
                temp.getOrDefault(s.charAt(i), 0) + 1);

            temp1.put(t.charAt(i),
                temp1.getOrDefault(t.charAt(i), 0) + 1);
        }

        return temp.equals(temp1);
    }
}
