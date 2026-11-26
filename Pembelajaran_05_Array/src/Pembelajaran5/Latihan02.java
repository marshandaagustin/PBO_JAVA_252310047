package Pembelajaran5;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan02 {

    static ArrayList<ArrayList<Integer>> inputMatrix(String nama) {
        ArrayList<ArrayList<Integer>> m = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> baris = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                String s = JOptionPane.showInputDialog(null,
                        "Masukkan nilai matrix " + nama + "[" + i + "][" + j + "]:");
                baris.add(Integer.parseInt(s.trim()));
            }
            m.add(baris);
        }
        return m;
    }

    static String tampil(String nama, ArrayList<ArrayList<Integer>> m) {
        StringBuilder sb = new StringBuilder("Matrix " + nama + ":\n");
        for (ArrayList<Integer> baris : m) {
            for (int v : baris) {
                sb.append(String.format("%5d", v));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> A = inputMatrix("A");
        ArrayList<ArrayList<Integer>> B = inputMatrix("B");

        JOptionPane.showMessageDialog(null, tampil("A", A) + "\n" + tampil("B", B),
                "Matrix A dan B", JOptionPane.INFORMATION_MESSAGE);

        ArrayList<ArrayList<Integer>> C = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> baris = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                int hasil = 0;
                for (int k = 0; k < 2; k++) {
                    hasil += A.get(i).get(k) * B.get(k).get(j);
                }
                baris.add(hasil);
            }
            C.add(baris);
        }

        JOptionPane.showMessageDialog(null, tampil("C = A * B", C),
                "Hasil Perkalian", JOptionPane.INFORMATION_MESSAGE);
    }
}