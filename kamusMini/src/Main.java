import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::tampilkanAplikasi);
    }

    private static void tampilkanAplikasi() {
        HashMap<String, String> kamus = new HashMap<>();
        kamus.put("apple", "apel");
        kamus.put("book", "buku");
        kamus.put("cat", "kucing");
        kamus.put("house", "rumah");
        kamus.put("water", "air");

        JFrame frame = new JFrame("Kamus Mini Inggris-Indonesia");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField input = new JTextField(18);
        JButton tombolCari = new JButton("Cari");
        JLabel hasil = new JLabel("Masukkan kata bahasa Inggris", SwingConstants.CENTER);

        JPanel panelInput = new JPanel();
        panelInput.add(new JLabel("Kata Inggris:"));
        panelInput.add(input);
        panelInput.add(tombolCari);

        Runnable cariKata = () -> {
            String kata = input.getText().trim().toLowerCase(Locale.ROOT);
            String arti = kamus.get(kata);

            if (arti == null) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Kata tidak ada di kamus",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                hasil.setText("Kata tidak ditemukan");
            } else {
                hasil.setText("Arti: " + arti);
            }
        };

        tombolCari.addActionListener(e -> cariKata.run());
        input.addActionListener(e -> cariKata.run());

        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(hasil, BorderLayout.CENTER);
        frame.setSize(420, 150);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}