// Неизменяемый класс: final, private final, сеттеров нет
public final class Student {

    private final String name;
    private final AstonCourse course;

    // Копируем изменяемый объект внутрь, чтобы снаружи нельзя было его изменить.
    public Student(String name, AstonCourse course) {
        this.name = name;
        this.course = new AstonCourse(course);
    }

    // Конструктор копирования: переиспользует основной конструктор.
    public Student(Student other) {
        this(other.name, other.course);
    }

    public String getName() {
        return name;
    }

    // Геттер с клонированием, отдаём копию
    public AstonCourse getCourse() {
        return new AstonCourse(course);
    }
}
