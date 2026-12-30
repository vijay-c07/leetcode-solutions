class Solution {
    public int[] nextGreaterElements(int[] nums) {
      
        Stack <Integer> st = new Stack<>();
        int N =nums.length;
        int arr[]=new int[N];
        
        for(int i= (2*nums.length)-2; i>=0 ; i--){

            int current=nums[i%N];
            while(!st.isEmpty() && st.peek() <=  current)
            {
                st.pop();
            }

            if(i<N){
                arr[i]= st.isEmpty() ? -1:st.peek();
            }

            st.push(current);
        
        }
        
        return arr;
    }
}