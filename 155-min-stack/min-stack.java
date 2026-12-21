class MinStack {
    int min;

    public MinStack() {
        
    }
    
    public void push(int value) {
        st.push(value);

        if(st2.isEmpty() || value < min) {
            min = value;
            st2.push(min);
        }
        else {
            st2.push(min);
        }
    }
    
    public void pop() {
        st.pop();
        st2.pop();
        if(!st2.isEmpty()) {
            min = st2.peek();
        }
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return st2.peek();
    }

    Stack<Integer> st = new Stack<>();
    Stack<Integer> st2 = new Stack<>();


}

