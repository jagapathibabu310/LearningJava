package CollectionFramework;

public class InternalWorkingOfHashMap
{
/*
    Map is data structures it will store the data in the form of key and value pair.
    HashMap works on hashing. In the hashmap, there are two methods PUT and GET.

    For PUT Method: to add the data
    Internally, hashmap is created 16 nodes(0-15). each node maintain hashcode, Key, Value and next pointer node.
    Hashing will be generated based on the hashcode() that will take key as the parameter. hash = hashcode(key);
    int hash = hashcode(key); it will return an integer value.
    After that index will be calculated based on index = hash % (capacity - 1);
    After getting the index, it will store the data in that index in the format of hashcode, Key, Value and next pointer node.
    If I'm getting the same hashcode, so I will get the same node also, in that time it will store like a
    linked list i.e., hashcode, Key, Value and next pointer node and hashcode, Key, Value and next pointer node.
    Collision means I'm getting the same index for different hashcode

    For Get method; to fetch the data
    for the fetching the data
    same hashcode will be generated hash = hashcode(key);
    Once the hashcode and index is generated, it will go to that node.
    First, it will check weather the hashcode is same or not. Once hashcode is matched,
          then it will use .equals() to check the key is same or not. If both hashcode and key are matched,
          it will return the value.
    In HashMap allows one null key and multiple null values. Null key always stores in 0'th index.
    In java 8 After a certain threshold is reached, a linked list is converted to a balanced tree for time complexity.
    If the key is already existed, the value is replaced with new value.

 */


}
