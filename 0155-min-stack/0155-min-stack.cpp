class MinStack {
public:
    MinStack() {
        
    }
    stack<pair<int,int>> st;
    void push(int value) {
        if(st.empty()){
            st.push({value,value});
            return;
        }else{
            st.push({value,min(value,st.top().second)});
        }
    }
    
    void pop() {
        st.pop();
    }
    
    int top() {
        int x=st.top().first;
        return x;
    }
    
    int getMin() {
        int y=st.top().second;
        return y;
    }
};

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack* obj = new MinStack();
 * obj->push(value);
 * obj->pop();
 * int param_3 = obj->top();
 * int param_4 = obj->getMin();
 */