// Изменяемый класс: есть сеттер, состояние можно менять
public class AstonCourse {

    private String title;
    private int module;

    public AstonCourse(String title, int module) {
        this.title = title;
        this.module = module;
    }

    // Конструктор копирования
    public AstonCourse(AstonCourse other) {
        this(other.title, other.module);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getModule() {
        return module;
    }

    public void setModule(int module) {
        this.module = module;
    }
}
