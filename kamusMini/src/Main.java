import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::tampilkanAplikasi);
    }

    private static void tampilkanAplikasi() {
        HashMap<String, String> kamus = KamusData.buatKamus();

        JFrame frame = new JFrame("Kamus Mini Inggris-Indonesia");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JTextField input = new JTextField(18);
        JButton tombolCari = new JButton("Cari");
        JLabel hasil = new JLabel(
                "Masukkan kata bahasa Inggris",
                SwingConstants.CENTER
        );

        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("Kata Inggris:"));
        panelInput.add(input);
        panelInput.add(tombolCari);

        Runnable cariKata = () -> {
            String kata = input.getText()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            if (kata.isEmpty()) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Masukkan kata bahasa Inggris terlebih dahulu",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {
                String arti = ambilArti(kamus, kata);
                hasil.setText("Arti: " + arti);
            } catch (KataTidakDitemukanException e) {
                JOptionPane.showMessageDialog(
                        frame,
                        e.getMessage(),
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                hasil.setText("Kata tidak ditemukan");
            }
        };

        tombolCari.addActionListener(e -> cariKata.run());
        input.addActionListener(e -> cariKata.run());

        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(hasil, BorderLayout.CENTER);
        frame.setSize(450, 160);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String ambilArti(
            HashMap<String, String> kamus,
            String kata
    ) throws KataTidakDitemukanException {
        String arti = kamus.get(kata);

        if (arti == null) {
            throw new KataTidakDitemukanException(
                    "Kata tidak ada di kamus"
            );
        }

        return arti;
    }

    private static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String pesan) {
            super(pesan);
        }
    }
}