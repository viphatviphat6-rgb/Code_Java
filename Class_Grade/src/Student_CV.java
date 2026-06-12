import java.util.Scanner;

class Student_CV {
    private int id;
    private String name, sex, total_grade;
    private String earth_grade, history_grade, village_grade, english_grade, math_grade, civics_grade, khmer_grade;
    private float earth, history, village, english, math, civics, khmer;
    private float total;
    private double avg;

    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        id = sc.nextInt();
        sc.nextLine(); // បោសសម្អាត buffer (ដូច cin.ignore())

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Sex: ");
        sex = sc.next();

        System.out.print("Earth (0-50): ");   earth = sc.nextFloat();
        System.out.print("History (0-75): "); history = sc.nextFloat();
        System.out.print("Village (0-75): "); village = sc.nextFloat();
        System.out.print("English (0-50): "); english = sc.nextFloat();
        System.out.print("Math (0-75): ");    math = sc.nextFloat();
        System.out.print("Civics (0-75): ");  civics = sc.nextFloat();
        System.out.print("Khmer (0-125): ");  khmer = sc.nextFloat();

        calculate_all_grades();
    }

    private void calculate_all_grades() {
        // Earth Grade
        if (earth >= 45) earth_grade = "A";
        else if (earth >= 40) earth_grade = "B";
        else if (earth >= 35) earth_grade = "C";
        else if (earth >= 30) earth_grade = "D";
        else if (earth >= 25) earth_grade = "E";
        else earth_grade = "F";

        // History Grade
        if (history >= 70) history_grade = "A";
        else if (history >= 65) history_grade = "B";
        else if (history >= 60) history_grade = "C";
        else if (history >= 55) history_grade = "D";
        else if (history >= 50) history_grade = "E";
        else history_grade = "F";

        // Village Grade
        if (village >= 70) village_grade = "A";
        else if (village >= 65) village_grade = "B";
        else if (village >= 60) village_grade = "C";
        else if (village >= 55) village_grade = "D";
        else if (village >= 50) village_grade = "E";
        else village_grade = "F";

        // English Grade
        if (english >= 45) english_grade = "A";
        else if (english >= 40) english_grade = "B";
        else if (english >= 35) english_grade = "C";
        else if (english >= 30) english_grade = "D";
        else if (english >= 25) english_grade = "E";
        else english_grade = "F";

        // Math Grade
        if (math >= 45) math_grade = "A";
        else if (math >= 40) math_grade = "B";
        else if (math >= 35) math_grade = "C";
        else if (math >= 30) math_grade = "D";
        else if (math >= 25) math_grade = "E";
        else math_grade = "F";

        // Civics Grade
        if (civics >= 70) civics_grade = "A";
        else if (civics >= 65) civics_grade = "B";
        else if (civics >= 60) civics_grade = "C";
        else if (civics >= 55) civics_grade = "D";
        else if (civics >= 50) civics_grade = "E";
        else civics_grade = "F";

        // Khmer Grade
        if (khmer >= 90) khmer_grade = "A";
        else if (khmer >= 80) khmer_grade = "B";
        else if (khmer >= 70) khmer_grade = "C";
        else if (khmer >= 60) khmer_grade = "D";
        else if (khmer >= 50) khmer_grade = "E";
        else khmer_grade = "F";

        // Total & Average
        total = earth + history + village + english + math + civics + khmer;
        avg = total / 7;

        if (avg >= 60) total_grade = "A";
        else if (avg >= 52) total_grade = "B";
        else if (avg >= 45) total_grade = "C";
        else if (avg >= 37) total_grade = "D";
        else if (avg >= 24) total_grade = "E";
        else total_grade = "F";
    }

    public void display() {
        System.out.println("\n---------- Student Result ----------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Sex: " + sex);
        System.out.println("Total Score: " + total);
        System.out.println("Average: " + String.format("%.2f", avg));
        System.out.println("Overall Grade: " + total_grade);

        System.out.println(".............Result Grade..............");
        System.out.println("Earth Score: " + earth + " (Grade: " + earth_grade + ")");
        System.out.println("History    : " + history + " (Grade: " + history_grade + ")");
        System.out.println("Village    : " + village + " (Grade: " + village_grade + ")");
        System.out.println("English    : " + english + " (Grade: " + english_grade + ")");
        System.out.println("Math       : " + math + " (Grade: " + math_grade + ")");
        System.out.println("Civics     : " + civics + " (Grade: " + civics_grade + ")");
        System.out.println("Khmer      : " + khmer + " (Grade: " + khmer_grade + ")");
        System.out.println("Overall Grade: " + total_grade);
    }
}