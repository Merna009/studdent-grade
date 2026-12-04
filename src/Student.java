
public class Student {

    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    private static int studentCount = 0;

    // Constructor 1
    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    // Constructor 2
    public Student(int id, String name, double mathGrade, double scienceGrade) {

        this.id = id;
        this.name = name;

        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);

        studentCount++;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    // Setters
    public void setMathGrade(double mathGrade) {

        if (mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid Math grade! Grade must be between 0 and 100.");
        }
    }

    public void setScienceGrade(double scienceGrade) {

        if (scienceGrade >= 0 && scienceGrade <= 100) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid Science grade! Grade must be between 0 and 100.");
        }
    }

    // Static method
    public static int getStudentCount() {
        return studentCount;
    }

    // Calculate average
    public double getAverage() {
        return (mathGrade + scienceGrade) / 2;
    }

    // Get student status
    public String getStatus() {

        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    // Display student information
    public void displayInfo() {

        System.out.println("------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
        System.out.println("------------------------------");
    }
}
