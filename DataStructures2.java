import java.util.*;
class DataStructures2
{
    public static void main(String args[])
    {
        Stack<String> stack = new Stack<String>();
        stack.push("apple");
        stack.push("mango");
        stack.push("kiwi");
        stack.push("orange");
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        System.out.println(stack);

    }
}
