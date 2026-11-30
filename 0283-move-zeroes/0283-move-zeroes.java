class Solution {
    public void moveZeroes(int[] arr) {
        int i=0;
        int n=arr.length;
        for(int j=0;j<n;j++){
            if(arr[j]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            }
        }

            }
        }
    