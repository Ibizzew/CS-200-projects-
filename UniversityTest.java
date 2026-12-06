public class UniversityTest {

    public static void main(String[] args) {
        UniversityMember[] members = {
            new Student("Mike", 123, "Computer Science"),
            new Professor("Dr. Smith", 456, "Mathematics")
        };

        for (UniversityMember member : members) {
            member.printInfo();

            if (member instanceof Student) {
                Student student = (Student) member;
                student.study();
            }
            else if (member instanceof Professor) {
                Professor professor = (Professor) member;
                professor.teach();
            }

            System.out.println();
        }
    }
}

abstract class UniversityMember {
    protected String name;
    protected int id;

    public UniversityMember(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void printInfo() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

class Student extends UniversityMember {
    private String major;

    public Student(String name, int id, String major) {
        super(name, id);
        this.major = major;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: Student | Major: " + major);
    }

    public void study() {
        System.out.println(name + " is studying " + major + ".");
    }
}

class Professor extends UniversityMember {
    private String department;

    public Professor(String name, int id, String department) {
        super(name, id);
        this.department = department;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: Professor | Department: " + department);
    }

    public void teach() {
        System.out.println(name + " is teaching in the " + department + " department.");
    }
}