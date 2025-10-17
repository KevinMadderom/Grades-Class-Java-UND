
//email: kevin.madderom@ndus.edu
//Writing a class in Java

public class Grades {

    public static final int NO_VALUE = -1;

    private String name;
    private int testPoints;
    private int possible_test_points;
    private int program_points;
    private int possible_program_points;

    public Grades() {

        this.name = "";
        this.testPoints = 0;
        this.possible_test_points = 0;
        this.program_points = 0;
        this.possible_program_points = 0;
    }

    public Grades(String name) {

        this();
        this.name = name;
    }

    public void addTest (int score) {

        addTest(score, 100);
    }

    public void addTest (int score, int possible) {

       this.testPoints += score;
       this.possible_test_points += possible; 
    }

    public void addProgram(int score) {

        addProgram(score, 50);
    }

    public void addProgram (int score, int possible) {

        this.program_points += score;
        this.possible_program_points += possible;
    }

    public void setName (String name) {

        this.name = name;
    }

    public String getName() {

        return this.name;
    }

    public int getTestPoints() {

        return this.testPoints;
    }

    public int getPossibleTestPoints() {

        return this.possible_test_points;
    }

    public int getProgramPoints() {

        return this.program_points;
    }

    public int getPossibleProgramPoints() {

        return this.possible_program_points;
    }

    public double testPercentage() {

        if (possible_test_points == 0) {
            return NO_VALUE;
        }
        return (testPoints / (double) possible_test_points) * 100.0;
    }

    public double programPercentage() {

        if (possible_program_points == 0) {
            return NO_VALUE;
        }
        return (program_points / (double) possible_program_points) * 100.0;
    }

    public double classPercentage() {

        double test = testPercentage();
        double program = programPercentage();

        if (test != NO_VALUE && program != NO_VALUE) {
            return (test + program) / 2;
        } else if (test != NO_VALUE) {
            return test;
        } else if (program != NO_VALUE) {
            return program;
        } else {
            return NO_VALUE;
        }
    }

    public String letterGrade() {

        double grade = classPercentage();

        if (grade == NO_VALUE) {
            return "F";
        } else if (grade>= 90) {
            return "A";
        } else if (grade >= 80) {
            return "B";
        } else if (grade >= 70) {
            return "C";            
        } else if (grade >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public boolean isSmarter (Grades otherGrade) {

        double myPercentage = this.classPercentage();
        double theirPercentage = otherGrade.classPercentage();

        if (myPercentage == NO_VALUE || theirPercentage == NO_VALUE) {
            return false;
        }
        return myPercentage > theirPercentage;
    }
    public static void main(String[] args) {

            Grades student1 = new Grades("Kevin");
            Grades student2 = new Grades("Tatum");

            student1.addTest(82);
            student2.addTest(90);

            student1.addProgram(35);
            student2.addProgram(42);

            System.out.println(student1.getName() + " class percentage: " + student1.classPercentage());
            System.out.println(student2.getName() + " class percentage: " + student2.classPercentage());

            System.out.println(student1.getName() + " letter grade: " + student1.letterGrade());
            System.out.println(student2.getName() + " letter grade: " + student2.letterGrade());

            System.out.println(student1.getName() + " is smarter than " + student2.getName() + "?" + " " + student1.isSmarter(student2));
        }
    }
