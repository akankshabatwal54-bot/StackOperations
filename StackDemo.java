class stack
{
    int maxSize;
    int stackArray[];
    int top;
    stack(int size)
    {
       maxSize = size;
       stackArray = new int[maxSize];
       top =-1;

    }
    public void push(int value)
    {
        if(top == maxSize-1)
            System.out.println("Stack is overflow");
        else
        {
            stackArray[++top] = value;
            System.out.println(value + "is pushed on stack");
        }
            
    }
    public int pop()
    {
        if(top == -1)
        {
            System.out.println("stack is underflow");
            return-1;
        }
        else
        {
            System.out.println(stackArray[top]+ "is popped from stack");
            return stackArray[top--];
        }
    }

}
class StackDemo
{
    public static void main(String[] args) {
        stack stack1 = new stack(5);
        stack1.push(10);
        stack1.push(20);
        stack1.push(30);
        stack1.push(40);
        stack1.push(50);
        stack1.push(60);
        
        
    }
}