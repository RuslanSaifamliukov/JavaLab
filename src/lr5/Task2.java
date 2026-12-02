package lr5;

public class Task2 {
    private char first;
    private char second;

    public Task2(char first, char second) {
        this.first = first;
        this.second = second;
    }

    public void printRange() {
        for (char c = first; c <= second; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Task2 obj = new Task2('A', 'D');
        obj.printRange();
    }
}
