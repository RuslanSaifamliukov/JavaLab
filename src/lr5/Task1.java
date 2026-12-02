package lr5;

public class Task1 {
    private char symbol;

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public int getCode() {
        return (int) symbol;
    }

    public void print() {
        System.out.println("Символ: " + symbol + ", код: " + getCode());
    }

    public static void main(String[] args) {
        Task1 obj = new Task1();
        obj.setSymbol('A');
        System.out.println("Код символа: " + obj.getCode());
        obj.print();
    }
}
