public class Main {
    public static void main(String[] args) {
        Student stu1 = new Student("Cresytin","123456@gmail.com");
        Student stu2 = new Student("Kai","523456@gmail.com");
        Student stu3 = new Student("CC","923456@gmail.com");
        Student stu4 = new Student("Levi","023456@gmail.com");
        Student stu5 = new Student("Victor","323456@gmail.com");
        Student stu6 = new Student("Isaac","223456@gmail.com");
        Contacts contactList = new Contacts();
        contactList.addStudent(stu1);
        contactList.addStudent(stu2);
        contactList.addStudent(stu3);
        contactList.addStudent(stu4);
        contactList.addStudent(stu5);
        contactList.addStudent(stu6);

        for(Student a : contactList){
            System.out.println(a);
        }

    }
}