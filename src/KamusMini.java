import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class KamusMini extends JPanel {
    private final Kamus kamus = new Kamus();
    final JTextField inputKata = new JTextField(16);
    final JTextField hasil = new JTextField(16);
    final JButton tombol = new JButton("Terjemahkan");

    public KamusMini() {
        super(new GridBagLayout());
        setBackground(new Color(194, 203, 216));
        setPreferredSize(new Dimension(380, 420));
        hasil.setEditable(false);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 12, 8, 12);
        c.anchor = GridBagConstraints.WEST;

        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        tambah(judul, c, 0, 0, 2, GridBagConstraints.CENTER);
        tambah(new JLabel("Kata"), c, 0, 1, 1, GridBagConstraints.WEST);
        tambah(inputKata, c, 1, 1, 1, GridBagConstraints.WEST);
        tambah(new JLabel("Terjemahan"), c, 0, 2, 1, GridBagConstraints.WEST);
        tambah(hasil, c, 1, 2, 1, GridBagConstraints.WEST);
        tambah(tombol, c, 1, 3, 1, GridBagConstraints.WEST);
        c.insets = new Insets(60, 12, 8, 12);
        tambah(new JLabel(kamus.jumlahKata() + " kosakata (Inggris \u2192 Indonesia)"),
               c, 0, 4, 2, GridBagConstraints.CENTER);
        c.insets = new Insets(4, 12, 4, 12);
        tambah(new JLabel("Copyright by UMM 2026"), c, 0, 5, 2, GridBagConstraints.CENTER);

        tombol.addActionListener(e -> cari());
        inputKata.addActionListener(e -> cari());   // tombol Enter
        // Hapus hasil lama begitu kata diubah
        inputKata.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { hasil.setText(""); }
            public void removeUpdate(DocumentEvent e) { hasil.setText(""); }
            public void changedUpdate(DocumentEvent e) { }
        });
    }

    private void tambah(JComponent k, GridBagConstraints c, int x, int y, int lebar, int posisi) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = lebar;
        c.anchor = posisi;
        add(k, c);
    }

    private void cari() {
        hasil.setText("");
        if (inputKata.getText().trim().isEmpty()) {
            peringatan("Masukkan kata terlebih dahulu");
            return;
        }
        try {
            hasil.setText(kamus.terjemahkan(inputKata.getText()));
        } catch (KataTidakDitemukanException ex) {
            peringatan(ex.getMessage());
        }
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kamus Mini");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new KamusMini());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
