class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int i = 0;
        int j = 0 ;
        ArrayList<int[]> ans = new ArrayList<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i][0] == nums2[j][0]){
                ans.add(new int[]{nums1[i][0],nums1[i][1]+nums2[j][1]});
                i++;
                j++;
            }else if(nums1[i][0] > nums2[j][0]){
                ans.add(nums2[j]);
                j++;
            }else{
                ans.add(nums1[i]);
                i++;
            }
        }
        while(i<nums1.length){
            ans.add(nums1[i]);
            i++;
        }while(j<nums2.length){
            ans.add(nums2[j]);
            j++;
        }
        return ans.toArray(new int[ans.size()][]);
        
    }
}