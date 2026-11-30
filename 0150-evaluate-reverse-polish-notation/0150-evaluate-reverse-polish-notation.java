class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st=new ArrayDeque<>();
        for(String t:tokens){
            if(t.matches("-?\\d+")){
                st.push(Integer.parseInt(t));
            }else{
                int first=st.pop();
                int second=st.pop();
                switch(t){
                    case "+"->st.push(first+second);
                    case "-"->st.push(second-first);
                    case "*"->st.push(first*second);
                    case "/"->st.push(second/first);
                }
           }
        }   
        return st.pop();
    }
}