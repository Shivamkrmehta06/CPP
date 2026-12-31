class Solution {
public:
    bool isValid(string s) {
        if(s.length()==1) return false;
        stack<int> st;
        for(int i=0;i<s.length();i++){
            char x=s[i];
            if(x=='('||x=='{'||x=='['){
                st.push(x);
            }else{
                if(st.empty()) return false;
                char y=st.top();
                if((x==')'&&y!='(')||(x=='}'&&y!='{')||(x==']'&&y!='[')){
                    return false;
                }
                st.pop();
            }
        }
        return st.empty();
    }
};

