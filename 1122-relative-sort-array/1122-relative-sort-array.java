class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int []arr=new int[1001];
        for(int i:arr1){
            arr[i]++;
        }
        int j=0;
        for(int i=0;i<arr2.length;i++){
            while(arr[arr2[i]]-->0){
                arr1[j++]=arr2[i];
            }
        }
        
        for(int i=0;i<arr.length;i++){
            while(arr[i]-->0){
                arr1[j++]=i;
            }
        }
        return arr1;
    }
}