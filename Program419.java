class Student
{
    public int Rno;
    public String name;
    public float marks;
    public String city;

    public Student(int A, String B, float C, String D)
    {
        this.Rno = A;
        this.name = B;
        this.marks = C;
        this.city = D;
    }

    @Override
    public String toString()
    {
        return Rno + " | " + name + " | " + marks + " | " + city;
    }
}

class Program419
{
    public static void main(String A[])
    {
        Student sobj1 = new Student(11, "Soham", 89.78f, "Pune");
        Student sobj2 = new Student(12, "Pooja", 78.78f, "Nashik");
        Student sobj3 = new Student(13, "Rahul", 80.78f, "Mumbai");
        Student sobj4 = new Student(14, "Kalpana", 90.78f, "Satara");

        System.out.println(sobj1);
        System.out.println(sobj2);
        System.out.println(sobj3);
        System.out.println(sobj4);       //implicite call to toString   
    }
}