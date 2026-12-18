class MinStack {
    Stack<Long> st;
    long minElement;
    public MinStack() {
        st = new Stack<>();
        minElement = Long.MAX_VALUE;
    }
    
    public void push(int value) {
        if (st.isEmpty()) {
            st.add((long)value);
            minElement = (long)value;
        } else if (value < minElement) {
            st.add(2l * value - minElement);
            minElement = (long)value;
        } else {
            st.add((long)value);
        }
    }
    
    public void pop() {
        long popped = st.pop();
        if (popped < minElement) {
            minElement = 2 * minElement - popped;
        }
    }
    
    public int top() {
        long t = st.peek();
        return t < minElement ? (int)minElement : (int)t;
    }
    
    public int getMin() {
       return (int)minElement; 
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */