package lr5;

public class Task5 {
    private int value;

    public Task5() {
        this.value = 0;
    }

    public Task5(int value) {
        this.value = Math.min(value, 100);
    }

    public void setValue() {
        this.value = 0;
    }

    public void setValue(int value) {
        this.value = value > 100 ? 100 : value;
    }

    public int getValue() {
        return value;
    }

    public static void main(String[] args) {
        Task5 o1 = new Task5();
        Task5 o2 = new Task5(150);
        Task5 o3 = new Task5(42);
        System.out.println(o1.getValue() + " " + o2.getValue() + " " + o3.getValue());
        o1.setValue(200);
        System.out.println(o1.getValue());
        o1.setValue();
        System.out.println(o1.getValue());
    }
}
