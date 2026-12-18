import java.util.*;
public class StudentGradeTracker {
    static class Student {
        String name; double score;
        Student(String name, double score) { this.name=name; this.score=score; }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();
        while(true) {
            System.out.println("\n1. Add student  2. Summary  3. Update grade  4. Exit");
            String choice=sc.nextLine().trim();
            if(choice.equals("4")) break;
            if(choice.equals("1") || choice.equals("3")) {
                System.out.print("Student name: "); String name=sc.nextLine().trim();
                if(name.isEmpty()) continue;
                Student found=null;
                for(Student s:students) if(s.name.equalsIgnoreCase(name)) {found=s;break;}
                if(choice.equals("3") && found==null || choice.equals("1") && found!=null) {System.out.println("Student not found or already exists.");continue;}
                System.out.print("Score (0-100): ");
                try { double score=Double.parseDouble(sc.nextLine());
                    if(!Double.isFinite(score)||score<0||score>100) throw new NumberFormatException();
                    if(found==null) students.add(new Student(name,score)); else found.score=score;
                } catch(NumberFormatException e) {System.out.println("Invalid score.");}
            } else if(choice.equals("2")) {
                if(students.isEmpty()) {System.out.println("No students.");continue;}
                double sum=0, high=students.get(0).score, low=high;
                for(Student s:students) {sum+=s.score;if(s.score>high)high=s.score;if(s.score<low)low=s.score;System.out.printf("%-20s %.2f%n",s.name,s.score);}
                System.out.printf("Average: %.2f | Highest: %.2f | Lowest: %.2f%n",sum/students.size(),high,low);
            } else System.out.println("Invalid choice.");
        }
    }
}
