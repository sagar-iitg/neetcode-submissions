

class MinStack {

    private static class StackEntry{
        private int value;;
        private int minValue;
        public StackEntry(int value,int minValue)
        {
            this.value=value;
            this.minValue=minValue;
        }
    }
    private final Deque<StackEntry> stack;
    public MinStack() {
        stack=new ArrayDeque<>();
        
    }
    
    public void push(int val) {
        int min=val;
        if(!stack.isEmpty()){
            min=Math.min(val,getMin());   
        }
       stack.push(new StackEntry(val,min));
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek().value;
    }
    
    public int getMin() {
        return stack.peek().minValue;
        
    }
}
