public class UniversityMember {
    protected String name;
    protected int id;

    // Constructor: initializes both fields
    public UniversityMember(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Method: printInfo() → prints name and id
    public void printInfo() {
        System.out.println("Name: " + name + ", ID: " + id);
    }

    // public static void main with arguments
    public static void main(String[] args) {
        UniversityMember member = new UniversityMember("Alice", 101);
        member.printInfo();
    }
}