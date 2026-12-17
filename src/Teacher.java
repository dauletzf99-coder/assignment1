public class Teacher {
    private String name;
    private String subject;
    private int experienceYears;

    public Teacher(String name, String subject, int experienceYears) {
        this.name = name;
        this.subject = subject;
        setExperienceYears(experienceYears);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experienceYears = experienceYears;
    }

    public boolean isSenior() {
        return experienceYears >= 5;
    }

    @Override
    public String toString() {
        return "Teacher{name='" + name + "', subject='" + subject + "', experienceYears=" + experienceYears + "}";
    }
}