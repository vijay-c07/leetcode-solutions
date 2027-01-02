class Solution {
    public String removeDuplicates(String s, int k) {
        
        class pair{
            char val;
            int count;

            pair(char val, int count){
                this.val = val;
                this.count = count;
            
                }

        }

        Stack <pair> st = new Stack<>();

        for(int i = 0; i < s.length(); i++ ){
            char curr =s.charAt(i);

            if(!st.isEmpty() && st.peek().val == curr){
              st.peek().count ++;

            if(st.peek().count == k)
            st.pop();
            }
            else{
                st.push(new pair(curr,1));
                }
        }

        StringBuilder sb = new StringBuilder();
         
         while(!st.isEmpty()){
            pair top = st.pop();
            
            for( int i = 0; i< top.count; i++)
            {
                sb.append(top.val);
            }
         }

         return sb.reverse().toString();
    }

}