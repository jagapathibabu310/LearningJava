package DSA.Collection;

import java.util.Stack;


/*
        ⇒ Stack is basically a linear data structure, so we can use it store the data.
        ⇒ Why it is different?
            ⇒ Stack follows Last IN First OUT[LIFO].
            ⇒ It has two methods that are push and pop.
                ⇒ Push is for insert the data
                ⇒ pop is for to get the data out

            ⇒ If stack is full, it will throw error called stack overflow error.
            ⇒ If stack is empty, in that time we're calling pop operation, then it will throw
                error called stack underflow error.
            ⇒ If we want to implement stack, we use arrays → fixed or dynamic another way is a linked list.

 */

public class StackDemo {
    public static void main(String[] args) {

        Stack<Object> nums = new Stack<>();

        nums.push(8);
        nums.push(10);
        nums.push(35);
        System.out.println(nums.pop());
        nums.push(45);
        nums.push(76);

        System.out.println(nums);


    }
}
