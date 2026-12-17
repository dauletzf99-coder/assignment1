
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Darkhan", 17, 3.8);
        Student s2 = new Student("Timur", 19, 3.2);

        Teacher t1 = new Teacher("Nurbolat Amilbek", "OOP (Java)", 6);
        Teacher t2 = new Teacher("Aigerim S.", "Calculus", 3);

        Institution i1 = new Institution("Astana IT University", "Astana", 5000);
        Institution i2 = new Institution("KBTU", "Almaty", 4500);


        System.out.println("=== Students ===");
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("\n=== Teachers ===");
        System.out.println(t1);
        System.out.println(t2);

        System.out.println("\n=== Institutions ===");
        System.out.println(i1);
        System.out.println(i2);


        System.out.println("\n" + s1.getName() + " is honors: " + s1.isHonors());
        System.out.println(t1.getName() + " is senior: " + t1.isSenior());
        i1.addStudents(100);
        System.out.println("Updated " + i1.getName() + " students: " + i1.getStudentsCount());


        System.out.println("\n=== Comparison ===");
        if (s1.getGpa() > s2.getGpa()) {
            System.out.println(s1.getName() + " has a higher GPA than " + s2.getName());
        } else if (s1.getGpa() < s2.getGpa()) {
            System.out.println(s2.getName() + " has a higher GPA than " + s1.getName());
        } else {
            System.out.println(s1.getName() + " and " + s2.getName() + " have the same GPA");
        }

        if (t1.getExperienceYears() > t2.getExperienceYears()) {
            System.out.println(t1.getName() + " is more experienced than " + t2.getName());
        } else {
            System.out.println(t2.getName() + " is more experienced than " + t1.getName());
        }

        if (i1.getStudentsCount() > i2.getStudentsCount()) {
            System.out.println(i1.getName() + " is larger than " + i2.getName());
        } else {
            System.out.println(i2.getName() + " is larger than " + i1.getName());
        }
    }
}