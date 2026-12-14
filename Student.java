public class Student {
    private int id;
    private String name;
    private String department;

    public Student(String name, String department, int i) {
        this.name = name;
        this.department = department;
        this.id = i;
    }

    @Override
    public String toString() {
        return "Id: " + id +
                "\tName: " + name +
                "\t\tDepartment: " + department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void display() {
        System.out.println("Id: " + id + "\nName: " + name + "\nDepartment : " + department);
    }
}
