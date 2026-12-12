

class MinStack {

    private static class StackEntry{
        int value;;
        int minValue;
        public StackEntry(int value,int minValue)
        {
            this.value=value;
            this.minValue=minValue;
        }
    }

    StackEntry[] stack=new StackEntry[30000];
    int end=0;

    public MinStack() {
        
    }
    
    public void push(int val) {
        // if(end==0){
        //     int min=val;
        // }
        int min=val;
        if(end!=0){
            min=Math.min(val,getMin());   
        }
        
        stack[end]=new StackEntry(val,min);
        end++;
    }
    
    public void pop() {
        end--;
    }
    
    public int top() {
        return stack[end-1].value;
    }
    
    public int getMin() {
        return stack[end-1].minValue;
        
    }
}
