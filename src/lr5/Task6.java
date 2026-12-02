package lr5;

public class Task6 {
    private int max;
    private int min;

    public Task6(int a, int b) {
        if (a >= b) {
            max = a;
            min = b;
        } else {
            max = b;
            min = a;
        }
    }

    public void setValues(int a) {
        if (a > max) {
            max = a;
        } else if (a < min) {
            min = a;
        }
    }

    public void setValues(int a, int b) {
        setValues(a);
        setValues(b);
    }

    public void print() {
        System.out.println("max = " + max + ", min = " + min);
    }

    public static void main(String[] args) {
        Task6 obj = new Task6(5, 10);
        obj.print();
        obj.setValues(15);
        obj.print();
        obj.setValues(1, 20);
        obj.print();
    }
}
