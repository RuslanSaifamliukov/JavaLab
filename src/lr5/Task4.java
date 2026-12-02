package lr5;

public class Task4 {
    private char symbol;
    private int number;

    public Task4(int number, char symbol) {
        this.number = number;
        this.symbol = symbol;
    }

    public Task4(double value) {
        this.symbol = (char) (int) value;
        this.number = (int) ((value - (int) value) * 100);
    }

    public void print() {
        System.out.println("Символ: " + symbol + " (код " + (int) symbol + "), число: " + number);
    }

    public static void main(String[] args) {
        Task4 o1 = new Task4(10, 'B');
        Task4 o2 = new Task4(65.1267);
        o1.print();
        o2.print();
    }
}
