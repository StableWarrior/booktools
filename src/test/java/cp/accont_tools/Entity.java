package cp.accont_tools;

public class Entity {
    private String category;
    private int value1;
    private int value2;

    public Entity(String category, int value1, int value2) {
        this.category = category;
        this.value1 = value1;
        this.value2 = value2;
    }

    public String getCategory() {
        return category;
    }

    public int getValue1() {
        return value1;
    }

    public int getValue2() {
        return value2;
    }
}