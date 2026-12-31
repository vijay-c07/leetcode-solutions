class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
              
        Stack <Integer> st = new Stack<>();
        int N =temperatures.length;
        int arr[]=new int[N];
        
        for(int i= (temperatures.length)-1; i>=0 ; i--){

            int current=temperatures[i];
            while(!st.isEmpty() && temperatures[st.peek()] <=  current)
            {
                st.pop();
            }

            if(i<N){
                arr[i]= st.isEmpty() ? 0:(st.peek()-(i));
            }

            st.push(i);
        
        }
        
        return arr;
    }
}