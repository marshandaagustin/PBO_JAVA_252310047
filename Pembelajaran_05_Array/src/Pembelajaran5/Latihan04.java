package Pembelajaran5;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {
        String[][] Data = {
            {"Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210"},
            {"Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875"},
            {"Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384"}
        };
        String[] kolom = {"Nama Lengkap", "Alamat", "No Telp"};

        ArrayList<ArrayList<String>> data = new ArrayList<>();

        for (int i = 0; i < Data.length; i++) {
            ArrayList<String> baris = new ArrayList<>();
            for (int j = 0; j < kolom.length; j++) {
                String s = JOptionPane.showInputDialog(null,
                        "Data ke-" + (i + 1) + "\nMasukkan " + kolom[j] + ":",
                        Data[i][j]);
                baris.add(s);
            }
            data.add(baris);
        }

        data.sort((a, b) -> a.get(0).compareToIgnoreCase(b.get(0)));

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-38s %-20s%n", kolom[0], kolom[1], kolom[2]));
        sb.append("-".repeat(80)).append("\n");
        for (ArrayList<String> baris : data) {
            sb.append(String.format("%-20s %-38s %-20s%n",
                    baris.get(0), baris.get(1), baris.get(2)));
        }

        JOptionPane.showMessageDialog(null, sb.toString(),
                "Data Terurut (Ascending berdasarkan Nama Lengkap)",
                JOptionPane.INFORMATION_MESSAGE);
    }
}