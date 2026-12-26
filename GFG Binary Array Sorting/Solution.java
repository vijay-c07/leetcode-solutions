class Solution {
    public void binSort(int[] arr) {
        // code here
        int countZero=0;
        int countOne=0;
        
        for(int i=0;i<arr.length;i++)
            if(arr[i]==0)
                countZero++;
            else
            countOne++;
            
            for(int i=0; i<arr.length;i++){
                if(countZero!=0){
                    arr[i]=0;
                    countZero--;
                }
                else if(countZero==0 && countOne!=0){
                    arr[i]=1;
                    countOne--;
                }
            }
        
    }
}
