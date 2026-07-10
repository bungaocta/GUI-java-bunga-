import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BiodataMahasiswa extends JFrame {

    private JTextField txtNim, txtNama, txtProdi;
    private JTextArea txtOutput;

    // ===== Palet Warna =====
    private final Color BG_MAIN = new Color(235, 245, 251);
    private final Color BG_INPUT = new Color(214, 234, 248);
    private final Color BG_OUTPUT = new Color(30, 30, 35);
    private final Color TEXT_OUTPUT = new Color(0, 255, 140);
    private final Color BTN_TAMPIL = new Color(52, 152, 219);
    private final Color BTN_RESET = new Color(231, 76, 60);
    private final Color BORDER_COLOR = new Color(41, 128, 185);

    public BiodataMahasiswa() {
        setTitle("Aplikasi Biodata Mahasiswa");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BG_MAIN);

        // ===== Panel Input =====
        JPanel panelInput = new JPanel();
        panelInput.setBackground(BG_INPUT);
        panelInput.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 2), "Input Data"));
        panelInput.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fontLabel = new Font("SansSerif", Font.BOLD, 13);

        JLabel lblNim = new JLabel("NIM");
        lblNim.setFont(fontLabel);
        lblNim.setForeground(new Color(20, 60, 90));
        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(lblNim, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtNim = new JTextField();
        txtNim.setBackground(Color.WHITE);
        txtNim.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        panelInput.add(txtNim, gbc);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setFont(fontLabel);
        lblNama.setForeground(new Color(20, 60, 90));
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelInput.add(lblNama, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtNama = new JTextField();
        txtNama.setBackground(Color.WHITE);
        txtNama.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        panelInput.add(txtNama, gbc);

        JLabel lblProdi = new JLabel("Program Studi");
        lblProdi.setFont(fontLabel);
        lblProdi.setForeground(new Color(20, 60, 90));
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panelInput.add(lblProdi, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtProdi = new JTextField();
        txtProdi.setBackground(Color.WHITE);
        txtProdi.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        panelInput.add(txtProdi, gbc);

        // Panel tombol
        JPanel panelTombol = new JPanel();
        panelTombol.setBackground(BG_INPUT);

        JButton btnTampilkan = new JButton("Tampilkan");
        btnTampilkan.setBackground(BTN_TAMPIL);
        btnTampilkan.setForeground(Color.WHITE);
        btnTampilkan.setFont(fontLabel);
        btnTampilkan.setFocusPainted(false);

        JButton btnReset = new JButton("Reset");
        btnReset.setBackground(BTN_RESET);
        btnReset.setForeground(Color.WHITE);
        btnReset.setFont(fontLabel);
        btnReset.setFocusPainted(false);

        panelTombol.add(btnTampilkan);
        panelTombol.add(btnReset);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelInput.add(panelTombol, gbc);

        // ===== Panel Output =====
        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBackground(BG_MAIN);
        panelOutput.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 2), "Output"));
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtOutput.setBackground(BG_OUTPUT);
        txtOutput.setForeground(TEXT_OUTPUT);
        txtOutput.setCaretColor(TEXT_OUTPUT);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        panelOutput.add(scrollPane, BorderLayout.CENTER);

        add(panelInput, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);

        // ===== Aksi Tombol =====
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanData();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });
    }

    private void tampilkanData() {
        String nim = txtNim.getText();
        String nama = txtNama.getText();
        String prodi = txtProdi.getText();

        StringBuilder sb = new StringBuilder();
        sb.append("========== BIODATA MAHASISWA ==========\n\n");
        sb.append(String.format("%-13s: %s\n", "NIM", nim));
        sb.append(String.format("%-13s: %s\n", "Nama", nama));
        sb.append(String.format("%-13s: %s\n", "Program Studi", prodi));

        txtOutput.setText(sb.toString());
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtProdi.setText("");
        txtOutput.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BiodataMahasiswa frame = new BiodataMahasiswa();
            frame.setVisible(true);
        });
    }
}