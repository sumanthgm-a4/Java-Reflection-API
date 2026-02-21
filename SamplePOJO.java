public class SamplePOJO {
    private Integer id;
    private String name;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public SamplePOJO(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString() {
        return "SamplePOJO [id=" + id + ", name=" + name + "]";
    }

    public void sayHello() {
        System.out.println("Hello World!");
    }

    public static void staticMethod() {
        System.out.println("This is a static method");
    }
}
