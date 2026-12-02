package timus.timus_1001;

import java.io.*;
import java.util.*;

public class timus_1001 {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(
                new BufferedReader(new InputStreamReader(System.in)));
        ArrayList<Double> roots = new ArrayList<>();
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            roots.add(Math.sqrt(in.nval));
        }
        StringBuilder sb = new StringBuilder();
        for (int i = roots.size() - 1; i >= 0; i--) {
            sb.append(String.format(Locale.US, "%.4f%n", roots.get(i)));
        }
        System.out.print(sb);
    }
}
