package DSA.SortingAlgorithms;

public class SortingAlgorithms {
//    Sorting is the process of arranging data in a specific order (ascending or descending).
//
//    Think of sorting like arranging books on a shelf 📚 based on size or title.

//🔹 1. Bubble Sort (Slow but Simple)
//      👉 Compare adjacent elements and swap if needed.
//      👉 Repeat this process until the list is sorted.
//
//        🔹 Example: Sorting [5, 3, 8, 4]
//              Step 1: (5,3) → Swap → [3, 5, 8, 4]
//              Step 2: (5,8) → No Swap
//              Step 3: (8,4) → Swap → [3, 5, 4, 8]
//              Repeat until sorted! ✅
//
//              Time Complexity: O(n²) (Slow for large data)
//              Best Use Case: Small datasets, simple logic.

//🔹 2. Selection Sort (Find Smallest and Place)
//      👉 Find the smallest element and move it to the correct position.
//      👉 Repeat for the rest of the list.
//
//          🔹 Example: Sorting [5, 3, 8, 4]
//                 1️⃣ Find smallest (3) → Move to 1st place → [3, 5, 8, 4]
//                 2️⃣ Find next smallest (4) → [3, 4, 8, 5]
//                 3️⃣ Find next smallest (5) → [3, 4, 5, 8] ✅
//
//                 Time Complexity: O(n²) (Not very fast)
//                 Best Use Case: Small lists, simple to understand.

//🔹 3. Insertion Sort (Like Sorting Cards 🃏)
//      👉 Take one element and insert it into the right position.
//      👉 Repeat for all elements.
//
//        🔹 Example: Sorting [5, 3, 8, 4]
//        1️⃣ Start with 5 ✅
//        2️⃣ Insert 3 before 5 → [3, 5, 8, 4]
//        3️⃣ Insert 8 (Already in the right place)
//        4️⃣ Insert 4 → [3, 4, 5, 8] ✅
//
//    Time Complexity: O(n²) (Good for small, nearly sorted lists)
//    Best Use Case: Sorting small lists, real-time sorting like playing cards.

//🔹 4. Merge Sort (Divide and Conquer)
//      👉 Divide the list into halves, sort each half, and merge them back.
//
//        🔹 Example: Sorting [5, 3, 8, 4]
//        1️⃣ Split into [5, 3] & [8, 4]
//        2️⃣ Sort [3, 5] & [4, 8]
//        3️⃣ Merge → [3, 4, 5, 8] ✅
//
//    Time Complexity: O(n log n) (Much faster for large data)
//    Best Use Case: Large datasets, stable sorting.

//🔹 5. Quick Sort (Pick a Pivot and Sort)
//      👉 Pick a pivot, move smaller elements left, larger right, then repeat.
//
//        🔹 Example: Sorting [5, 3, 8, 4]
//        1️⃣ Pick 5 as pivot → [3, 4] | 5 | [8]
//        2️⃣ Sort [3, 4] → [3, 4] ✅
//        3️⃣ Merge → [3, 4, 5, 8] ✅

//    Time Complexity: O(n log n) (Fastest in most cases)
//    Best Use Case: Large datasets, efficient in-memory sorting.


//💡 Quick Comparison of Sorting Algorithms

//    Algorithm	        Best Time Complexity	      Worst Time Complexity	        Best For
//    Bubble Sort	        O(n)	                          O(n²)	        Small lists, easy to understand
//    Selection Sort	    O(n²)	                          O(n²)	        Small lists, no extra space needed
//    Insertion Sort	    O(n)	                          O(n²)	        Small, nearly sorted lists
//    Merge Sort	        O(n log n)	                      O(n log n)	Large datasets, stable sorting
//    Quick Sort	        O(n log n)	                      O(n²) (rare)	Fastest for most cases


// 🎯 Real-Life Example
//    Bubble Sort: Sorting a few numbers on paper.

//    Insertion Sort: Arranging playing cards in order.

//    Merge Sort: Sorting names in a phonebook.

//    Quick Sort: Search engine ranking algorithms.

}