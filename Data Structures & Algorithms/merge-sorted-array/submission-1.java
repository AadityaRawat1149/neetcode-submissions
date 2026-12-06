class Solution {
    public int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int s1=0;
        int s2=0;
        int[] arr=new int[m+n];
        for(int i=0;i<arr.length;i++){
            if(s1==m){
                arr[i]=nums2[s2];
                s2++;
            }
            else if(s2==n){
                arr[i]=nums1[s1];
                s1++;
            }
            else if(nums1[s1]<=nums2[s2]){
                arr[i]=nums1[s1];
                s1++;
            }
            else{
                arr[i]=nums2[s2];
                s2++;
            }
        }
        for(int i=0;i<arr.length;i++){
            nums1[i]=arr[i];
        }
        return nums1;
        
        
    }
}