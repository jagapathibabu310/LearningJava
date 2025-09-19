package DBRelated;

public class Index
{
//    Why do we use Indexes in a Database?
//         Indexes improve the performance of read queries by allowing the database to quickly locate data,
//         just like a book index helps you find topics faster.

//    Without index ➜ Scans every row (slow)
//    With index ➜ Jumps directly to matching rows (fast)

//    Where are indexes useful?
//      When you search using WHERE, JOIN, ORDER BY, or GROUP BY
//      On columns that are searched frequently (like id, email, etc.)

//    Example:
//              SELECT * FROM users WHERE email = 'jaan@gmail.com';

//              If email is indexed → DB finds it quickly 🔍
//              If not indexed → DB scans the whole table (slow ⌛)
}
