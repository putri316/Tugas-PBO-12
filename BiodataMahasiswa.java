import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;

public class BiodataMahasiswa extends JFrame {

    private JTextField txtNim;
    private JTextField txtNama;
    private JTextField txtProdi;

    private JButton btnTampil;
    private JButton btnReset;

    private JTextArea txtOutput;

    public BiodataMahasiswa() {

        setTitle("Aplikasi Biodata Mahasiswa");
        setSize(500, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        buatKomponen();
        buatEvent();
    }

    private void buatKomponen() {

        // Panel Input
        JPanel panelInput = new JPanel();
        panelInput.setBorder(new TitledBorder("Input Data"));
        panelInput.setLayout(null);
        panelInput.setBounds(10, 10, 465, 130);
        add(panelInput);

        // NIM
        JLabel lblNim = new JLabel("NIM");
        lblNim.setBounds(20, 25, 100, 25);
        panelInput.add(lblNim);

        txtNim = new JTextField();
        txtNim.setBounds(130, 25, 300, 25);
        panelInput.add(txtNim);

        // Nama
        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 55, 100, 25);
        panelInput.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(130, 55, 300, 25);
        panelInput.add(txtNama);

        // Program Studi
        JLabel lblProdi = new JLabel("Program Studi");
        lblProdi.setBounds(20, 85, 100, 25);
        panelInput.add(lblProdi);

        txtProdi = new JTextField();
        txtProdi.setBounds(130, 85, 300, 25);
        panelInput.add(txtProdi);

        // Tombol
        btnTampil = new JButton("Tampilkan");
        btnTampil.setBounds(160, 150, 100, 30);
        add(btnTampil);

        btnReset = new JButton("Reset");
        btnReset.setBounds(270, 150, 80, 30);
        add(btnReset);

        // Panel Output
        JPanel panelOutput = new JPanel();
        panelOutput.setBorder(new TitledBorder("Output"));
        panelOutput.setLayout(null);
        panelOutput.setBounds(10, 190, 465, 170);
        add(panelOutput);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(txtOutput);
        scroll.setBounds(10, 20, 445, 140);
        panelOutput.add(scroll);
    }

    private void buatEvent() {

        btnTampil.addActionListener(e -> {

            String nim = txtNim.getText().trim();
            String nama = txtNama.getText().trim();
            String prodi = txtProdi.getText().trim();

            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Semua data harus diisi!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            StringBuilder hasil = new StringBuilder();

            hasil.append("========== BIODATA MAHASISWA ==========\n\n");
            hasil.append("NIM            : ").append(nim).append("\n");
            hasil.append("Nama           : ").append(nama).append("\n");
            hasil.append("Program Studi  : ").append(prodi);

            txtOutput.setText(hasil.toString());

        });

        btnReset.addActionListener(e -> {

            txtNim.setText("");
            txtNama.setText("");
            txtProdi.setText("");
            txtOutput.setText("");

            txtNim.requestFocus();

        });

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BiodataMahasiswa form = new BiodataMahasiswa();
            form.setVisible(true);
        });
    }
}