public class Student extends UniversityMember {

    String major;

    public Student(String name, int id, String major) {
        super(name, id);
        this.major = major;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Major: " + major);
    }

    public void study() {
        System.out.println(name + " is studying " + major);
    }

    public static void main(String[] args) {

        Student person =
            new Student("Mike", 123, "Computer Science");

        person.printInfo();
        person.study();
    }
}

  
  
  