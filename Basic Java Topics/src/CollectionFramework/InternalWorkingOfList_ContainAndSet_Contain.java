package CollectionFramework;

public class InternalWorkingOfList_ContainAndSet_Contain
{
/*
    list.contains(element) – How it works:
          How it works internally:
              It goes through each element one by one (linear search).
              It uses the .equals() method to check if the given element matches.

          Works with: ArrayList, LinkedList
                      Basically any class that implements List

    Time Complexity: O(n) → Slower for large lists.


    set.contains(element) – How it works:
      How it works internally:
          internally uses a HashMap
          First checks the hashCode() of the element.
          Then uses .equals() if multiple elements fall in the same hash bucket.

      Works with: HashSet, LinkedHashSet

    Time Complexity: O(1) on average → much faster than List.contains()

 */

}
