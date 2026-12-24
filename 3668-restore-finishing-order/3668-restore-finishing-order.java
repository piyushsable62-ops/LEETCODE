class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int current=0;
        int[] ans=new int[friends.length];
        for(int i=0; i<order.length; i++){
            for(int j=0; j<friends.length; j++){
                if(friends[j]==order[i]){
                    ans[current]=friends[j];
                    current++;
                }
            }
        }
        return ans;
    }
}