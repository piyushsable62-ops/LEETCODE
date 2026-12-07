class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ans=hamsters.toCharArray();
        int count=0;
        for(int i=0; i<ans.length; i++){
            if(ans[i]=='H'){
                if(i>0 && ans[i-1]=='B'){
                    continue;
                }
                else if(i+1<ans.length && ans[i+1]=='.'){
                    ans[i+1]='B';
                    count++;
                }
                else if(i>0 && ans[i-1]=='.'){
                    ans[i-1]='B';
                    count++;
                }
                else{
                    return -1;
                }
            }
        }
        return count;
    }
}