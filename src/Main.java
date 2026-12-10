public class Main {

    public static void main(String[] args) {
        AstonCourse course = new AstonCourse("Java", 1);
        Student student = new Student("Danil", course);

        // Меняем исходный объект — студент не меняется
        course.setTitle("Python");
        course.setModule(2);
        System.out.println("Source changed: " + student.getCourse().getTitle()
                + ", module " + student.getCourse().getModule());

        // Меняем то, что вернул геттер, — студент тоже не меняется
        AstonCourse copied = student.getCourse();
        copied.setTitle("C++");
        copied.setModule(3);
        System.out.println("Getter result changed: " + student.getCourse().getTitle()
                + ", module " + student.getCourse().getModule());

        // Конструктор копирования
        Student clone = new Student(student);
        System.out.println("Clone course: " + clone.getCourse().getTitle()
                + ", module " + clone.getCourse().getModule());
    }
}
