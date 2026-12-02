package lr5;

public class Task3 {
    private int a;
    private int b;

    public Task3() {
        this.a = 0;
        this.b = 0;
    }

    public Task3(int a) {
        this.a = a;
        this.b = 0;
    }

    public Task3(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void print() {
        System.out.println("a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        Task3 o1 = new Task3();
        Task3 o2 = new Task3(5);
        Task3 o3 = new Task3(5, 7);
        o1.print();
        o2.print();
        o3.print();
    }
}
