package Array;

class Student
{
    int rollNo;
    String name;
    int marks;
}

public class ArrayObjectExample
{
    public static void main(String[] args)
    {
        Student student1 = new Student();
        student1.rollNo = 1;
        student1.name = "Jaan";
        student1.marks = 92;

        Student student2 = new Student();
        student2.rollNo = 2;
        student2.name = "Jagapathi";
        student2.marks = 82;

        Student student3 = new Student();
        student3.rollNo = 3;
        student3.name = "Babu";
        student3.marks = 72;

        Student [] students = new Student[3];
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;

        for (Student student : students) {
            System.out.println(student.name + " : " + student.marks);
        }
    }
}
