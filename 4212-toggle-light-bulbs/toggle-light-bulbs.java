class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set=new HashSet<>();
       
        for(int x:bulbs){
            if(set.contains(x)){

                set.remove(x);
            }
            else{
                set.add(x);

            }
        }
        List<Integer> ans=new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
        
    }
}