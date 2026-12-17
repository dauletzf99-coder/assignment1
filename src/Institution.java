public class Institution {
    private String name;
    private String city;
    private int studentsCount;

    public Institution(String name, String city, int studentsCount) {
        this.name = name;
        this.city = city;
        setStudentsCount(studentsCount);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getStudentsCount() { return studentsCount; }
    public void setStudentsCount(int studentsCount) {
        if (studentsCount < 0) {
            throw new IllegalArgumentException("Students count cannot be negative");
        }
        this.studentsCount = studentsCount;
    }

    public void addStudents(int count) {
        if (count > 0) {
            this.studentsCount += count;
        }
    }

    @Override
    public String toString() {
        return "Institution{name='" + name + "', city='" + city + "', studentsCount=" + studentsCount + "}";
    }
}