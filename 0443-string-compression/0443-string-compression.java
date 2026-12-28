class Solution {
    public int compress(char[] chars) {
        String ans = "";
        for(int i = 0;i<chars.length;i++){
            int count = 0;
            for(int j = i;j<chars.length;j++){
                if(chars[i] == chars[j]){
                    count++;
                }else{
                    break;
                }
            }
            char a = chars[i];
            ans+=a;
            if(count>1){
            ans+=count;
            }
            i = i+count-1;
        }
        for (int k = 0; k < ans.length(); k++) {
            chars[k] = ans.charAt(k);
        }
        return ans.length();
        
    }
}