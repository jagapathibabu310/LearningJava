package CollectionFramework;

import java.util.Collection;

/*
    Collection API - talking about concepts, Api means library, we don't implement just we can use it.
    Collection - talking about interfaces. List, Queue, and Set which extends the Collection is interface
        List → ArrayList, LinkedList,
        Set → HashSet, LinkedHashSet,
    Collections - talking about classes, Collections normally work with objects not primitive values.

 */



public class CollectionDemo
{
/*
 Collections are used to group, add, and manipulate data.

    ArrayList - 1. maintain insertion order, 2. non-synchronized or not thread safe
                3. Support random access, 4. slow manipulation compared to a linked list
                5. Internally, it uses a dynamic Array to store elements and allows duplicate values.

    LinkedList - 1. internally it uses a doubly linked list to store elements
                 2. Non-synchronized or not thread safe, 3. better at manipulating the data

    Vector - 1. Internally it uses a dynamic to store elements, 2. synchronized or thread safe
             3. Slow because it's a thread safe. 4. vector is the same as Array List

    Stack - stack follows Last in first out[LIFO]. Stack has two most important operations
            1. Push - Insert element
            2. Pop - remove the element from the top of the stack.

    Queue Interface- Queue interface maintains the first-in-first-out order.There are various classes
                      like PriorityQueue, Deque, and ArrayDeque which implements the Queue interface.

    PriorityQueue - The PriorityQueue class implements the Queue interface. It holds the elements or objects
                      which are to be processed by their priorities. PriorityQueue doesn't allow null
                      values to be stored in the queue.

    Deque Interface - Deque interface extends the Queue interface. In Deque, we can remove and add the elements
                      from both sides. Deque stands for a double-ended queue which enables us to perform the
                      operations at both ends.
    ArrayDeque- ArrayDeque class implements the Deque interface. It facilitates us to use the Deque.
                  Unlike queue, we can add or delete the elements from both ends.
                  ArrayDeque is faster than ArrayList and Stack and has no capacity restrictions.

    HashSet - 1. Internally it will store the elements by using a hashing mechanism.
              2. It contains unique items.

    LinkedHashSet- LinkedHashSet class represents the LinkedList implementation of Set Interface.
                  It extends the HashSet class and implements Set interface. Like HashSet,
                  It also contains unique elements. It maintains the insertion order and permits null elements

    TreeSet - TreeSet class implements the Set interface that uses a tree for storage. Like HashSet,
              TreeSet also contains unique elements. However, the access and retrieval time of
              TreeSet is quite fast. The elements in TreeSet stored in ascending order.

    Common Map Types:
              Type	       Order Maintained?	        Sorted?	            Thread-Safe?

          HashMap	            ❌No	                    ❌ No	        ❌ No

      LinkedHashMap	        ✅ Yes (insertion order)	    ❌ No	        ❌ No

          TreeMap	        ✅ Yes (sorted by key)	        ✅ Yes	         ❌ No

          Hashtable	            ❌ No	                    ❌ No	        ✅ Yes

          ConcurrentHashMap	    ❌ No	                    ❌ No	        ✅ Yes (modern way)

 */
}
