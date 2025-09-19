package DSA.Collection;

import java.util.LinkedList;

/*
       ⇒ Array is a good in terms of searching and fetching, and it is a fixed size.
       ⇒ But it's not good in terms of inserting value if we want to expand it because it is fixed.
       ⇒ To overcome these issues, we look at something called linked list.
            in the linked list, what we do is we don't store values sequence.
            if we talk about a linked list, we need to remember some words like node, reference/address.
            each node has the [data + reference/address] for the next node, so here we are creating the logical link
            in between the two nodes. if we don't have a reference/address default, it will store null.
       ⇒ why it is called as a linked list because we have a list of values, and they are linked with the
            reference/address.
       ⇒ In linked list we can't traverse back because it has only one address to overcome this issue
            we look for a doubly linked list
       ⇒ a Doubly linked list will have two addresses, that means every node has two addresses.

 */
public class LinkedListDemo {
    public static void main(String[] args) {

        LinkedList nums = new LinkedList();
        nums.add(5);
        nums.add(7);
        nums.add(6);
        nums.add(8);

        nums.addFirst(3);
        nums.addLast(9);
        System.out.println(nums);
    }
}
