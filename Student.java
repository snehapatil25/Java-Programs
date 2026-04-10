public class Student{
    int rno;
    String name;
    float marks;
    
public static void main(String[] args){
    Student student1=new Student();
    
    student1.rno=21;
    student1.name="sneha";
    student1.marks=90.5f;

    System.out.println(student1.rno);
    System.out.println(student1.name);
    System.out.println(student1.marks);
}
}