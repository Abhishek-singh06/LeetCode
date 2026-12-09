class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        backtrack(ans, s, new ArrayList<>(), new StringBuilder(), 0,0);
        return ans;
    }

    void backtrack(List<List<String>> ans, String s, ArrayList<String> temp, StringBuilder t, int index,int count) {
         
         if(s.length()==count)
         {
          ans.add(new ArrayList(temp));
          return;
         }
        for (int i = index; i < s.length(); i++) {
            char ch = s.charAt(i);
            t.append(ch);
           // count++;
            if (check(t)) {
                temp.add(t.toString());
                int newcount=count+t.length();
                 backtrack(ans, s, temp, new StringBuilder(), i + 1,newcount);
                  temp.remove(temp.size()-1);
                }
           
         //   t.deleteCharAt(t.length() - 1);
            
            
            

        }

    }

    boolean check(StringBuilder t) {
        for (int i = 0; i < t.length()/2; i++) {
            if (t.charAt(i) != t.charAt(t.length() - 1 - i))
                return false;
        }
        return true;
    }
}