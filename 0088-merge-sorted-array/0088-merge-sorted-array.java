class Solution {
    public void merge(int[] arr, int n, int[] brr, int m) {
        int i=n-1;
        int j=m-1;
        int k=m+n-1;
        while(i>=0 && j>=0){
            if(arr[i]>=brr[j]){
                arr[k]=arr[i];
                k--;
                i--;
            }
            else{
                arr[k]=brr[j];
                k--;
                j--;
            }
        }
            while(j>=0){
                arr[k]=brr[j];
                k--;
                j--;
        }
    }
}