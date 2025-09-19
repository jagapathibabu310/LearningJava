package DSA.SearchingAlgorithms;

public class SearchingAlgorithms
{
/*

    Searching algorithms help us find an element in a given collection (array, list, etc.).

    Imagine looking for a book in a library 📚. You can either check every book one by one (linear search)
    or use an index system to jump directly to the book (binary search).

    🔹 1. Linear Search (Simple but Slow)
          👉 Check each element one by one until you find the target.

          🔹 Example: Searching 7 in [3, 5, 7, 9, 11]
                      ✅ Start from index 0 → (3 ❌) → (5 ❌) → (7 ✅ Found!)

                      Time Complexity: O(n) (Slow for large data)
                      Best Use Case: Small or unsorted lists.

    🔹 2. Binary Search (Fast but Needs Sorted Data)
          👉 Divides the list into halves and checks the middle element.
          👉 If the target is smaller, search left; otherwise, search right.

        🔹 Example: Searching 7 in [3, 5, 7, 9, 11]
                    1️⃣ Middle = 7 ✅ Found!

                    Time Complexity: O(log n) (Faster than linear search)
                    Best Use Case: Large sorted datasets.

    🔹 3. Jump Search (Optimized for Large Sorted Data)
          👉 Jumps in fixed steps (like square root of the list size).
          👉 If the target is in that block, do a linear search inside.

          Time Complexity: O(√n) (Faster than Linear but Slower than Binary)
          Best Use Case: Sorted data with large size.

     🔹 4. Exponential Search (Good for Unbounded Lists)
           👉 Start searching with 1, 2, 4, 8, 16, ... steps
           👉 Once the range is found, use Binary Search

            Time Complexity: O(log n) (Faster for large data)
            Best Use Case: Large sorted lists, when the size is unknown.

💡 Quick Comparison of Searching Algorithms

    Algorithm	        Best Time Complexity	Worst Time Complexity	        Best For
    Linear Search	            O(1)	                O(n)	            Unsorted small lists
    Binary Search	            O(1)	                O(log n)	        Large sorted lists
    Jump Search	                O(1)	                O(√n)	            Large sorted lists
    Exponential Search	        O(1)	                O(log n)	        Large sorted, unknown size


🎯 Real-Life Example
    Linear Search: Finding a contact in a random phonebook.

    Binary Search: Looking up a word in a dictionary.

    Jump Search: Skipping pages in a book index to find a topic.

 */


}
