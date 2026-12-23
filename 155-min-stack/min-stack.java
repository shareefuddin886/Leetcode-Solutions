class MinStack {
    Stack<Integer> min=new Stack<>();
    Stack<Integer> max=new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        if(min.isEmpty() && max.isEmpty()){
            min.push(value);
            max.push(value);
        }
        else{
            max.push(value);
            if(min.peek()>=value){
                min.push(value);
        
        }

    }
    }
    
    public void pop() {
         if (min.peek().equals(max.peek())){
            min.pop();
            max.pop();
        }
        else{
            max.pop();
        }
    }
    
    public int top() {
        return max.peek();
    }
    
    public int getMin() {
        return min.peek();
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

