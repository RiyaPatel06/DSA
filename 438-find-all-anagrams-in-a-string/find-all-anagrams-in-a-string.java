class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int n=s.length();
        int m=p.length();
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        List<Integer> res=new ArrayList<>();
        
        for(char ch:p.toCharArray()){
            freq1[ch - 'a']++;
        }
        for(int i=0;i<n;i++){
            freq2[s.charAt(i) - 'a']++;
            
            if(i>=m){
                freq2[s.charAt(i-m) - 'a']--;
            }
            if(Arrays.equals(freq1,freq2)){
                res.add(i-m+1);
            }
        }
        return res;
         

    
  }

    
}