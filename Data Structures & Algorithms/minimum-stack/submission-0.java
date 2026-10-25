class MinStack {

    List<Integer> stack;
    public MinStack() {
        stack=new ArrayList<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty()){
            stack.add(val);
            stack.add(val);
        }else{
            int minElement=stack.get(stack.size()-1);
            stack.add(val);
            stack.add(Math.min(minElement,val));
        }
    }
    
    public void pop() {
        stack.remove(stack.size()-1);
        stack.remove(stack.size()-1);
    }
    
    public int top() {
         return stack.get(stack.size()-2);
    }
    
    public int getMin() {
        return stack.get(stack.size()-1);
    }
}
