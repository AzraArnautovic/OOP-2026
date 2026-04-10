package week6;

public class UniversityPerson {
    private String name;
    private int birthYear;

    public UniversityPerson (String name,int birthYear){
        this.name=name;
        this.birthYear=birthYear;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public String getRole(){
        return "University Person";
    }
    public int getAge(int currentYear){
        return currentYear - this.birthYear;
    }

    @Override
    public String toString(){
        return name + " (born " + birthYear+ ")";
    }
    @Override
    public boolean equals(Object obj){
        if (obj == null)
            return false;
        if (obj instanceof UniversityPerson) {
            UniversityPerson person = (UniversityPerson) obj;

            if ( this.name.equals(person.getName()) && this.birthYear == person.getBirthYear() ){
                return true;
            };
    } return false;
}}

class Student extends UniversityPerson{
    private String studentId;
    private String major;

    public Student(String name, int birthYear, String studentId, String major){
        super(name, birthYear);
        this.studentId=studentId;
        this.major=major;
    }

    @Override
    public String getRole(){
        return "Student";
    }
    String getStudentInfo(){
        return getName() + " studies " + this.major;
    }
}

class Professor extends UniversityPerson{
    private String employeeId;
    private String department;

    public Professor(String name, int birthYear, String employeeId, String department) {
        super(name, birthYear);
        this.employeeId = employeeId;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole(){
        return "Staff";
    }

    public String getProfessorInfo(){
        return getName() + " teaches in " + getDepartment();
    }
}

class UniversityPrinter{
    public void printPersonDetails(UniversityPerson person, int currentYear) {

        // 1️⃣ Print person's toString() and role
        System.out.println(person.toString());
        System.out.println("Role: " + person.getRole());

        // 2️⃣ Print their age (using getAge())
        System.out.println("Age: " + person.getAge(currentYear));

        // 3️⃣ Use instanceof for downcasting and specific info
        if (person instanceof Student) {
            Student student = (Student) person;
            System.out.println(student.getStudentInfo());
        } else if (person instanceof Professor) {
            Professor professor = (Professor) person;
            System.out.println(professor.getProfessorInfo());
    }
} }


