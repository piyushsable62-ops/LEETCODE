class Solution {
    public String kthDistinct(String[] arr, int k) {
        ArrayList<String> ans = new ArrayList<>();
        for(int i = 0;i<arr.length;i++){
            boolean flag = false;
            for(int j = 0;j<arr.length;j++){
                    if(i!=j && arr[i].equals(arr[j]) ){
                        flag = true;
                        break;
                    }
            }
            if(!flag){
                ans.add(arr[i]);
            }
        }
        if(k>ans.size()){
            return "";
        }
        return ans.get(k-1);
        
    }
}