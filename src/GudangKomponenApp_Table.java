import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GudangKomponenApp_Table extends JFrame {

    // Deklarasi Komponen
    private JLabel labelNama, labelMerk, labelKategori, labelHarga, labelStok;
    private JTextField textNama, textHarga, textStok;
    private JComboBox<String> comboMerk, comboKategori;
    private JButton btnSimpan, btnReset, btnHapus;

    // === PERUBAHAN: Menggunakan JTable dan DefaultTableModel ===
    private JTable tabelData;
    private DefaultTableModel modelTabel;
    // ==========================================================

    public GudangKomponenApp_Table() {
        // Setup Dasar Window
        setTitle("Sistem Gudang Komponen");
        setSize(600, 550); // Ukuran diperlebar sedikit agar tabel muat
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Judul
        JLabel judul = new JLabel("Input Data Komponen PC/Laptop", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        add(judul, BorderLayout.NORTH);

        // --- PANEL FORM INPUT ---
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. Nama Komponen
        labelNama = new JLabel("Nama Komponen:");
        textNama = new JTextField();
        panelForm.add(labelNama);
        panelForm.add(textNama);

        // 2. Merk (JComboBox)
        labelMerk = new JLabel("Merk/Brand:");
        String[] brandOpsi = {"-- Pilih Brand --", "Asus", "Gigabyte", "MSI", "ASRock", "Intel", "AMD", "Nvidia", "Corsair", "Kingston", "Samsung", "Lainnya"};
        comboMerk = new JComboBox<>(brandOpsi);
        panelForm.add(labelMerk);
        panelForm.add(comboMerk);

        // 3. Kategori (JComboBox)
        labelKategori = new JLabel("Kategori:");
        String[] kategoriOpsi = {"Processor (CPU)", "Kartu Grafis (VGA)", "RAM", "Motherboard", "Storage (SSD/HDD)", "Power Supply", "Casing", "Pendingin"};
        comboKategori = new JComboBox<>(kategoriOpsi);
        panelForm.add(labelKategori);
        panelForm.add(comboKategori);

        // 4. Harga
        labelHarga = new JLabel("Harga (Rp):");
        textHarga = new JTextField();
        panelForm.add(labelHarga);
        panelForm.add(textHarga);

        // 5. Stok
        labelStok = new JLabel("Jumlah Stok:");
        textStok = new JTextField();
        panelForm.add(labelStok);
        panelForm.add(textStok);

        add(panelForm, BorderLayout.NORTH); // Form diletakkan di atas (NORTH) agar tabel bisa di tengah

        // --- PANEL TOMBOL ---
        JPanel panelTombol = new JPanel(new FlowLayout());
        btnSimpan = new JButton("Simpan ke Tabel");
        btnReset = new JButton("Reset Form");
        btnHapus = new JButton("Hapus Baris Terpilih"); // Tambahan fitur hapus

        // Pewarnaan Tombol
        btnSimpan.setBackground(new Color(46, 139, 87));
        btnSimpan.setForeground(Color.WHITE);
        btnReset.setBackground(new Color(178, 34, 34));
        btnReset.setForeground(Color.WHITE);
        btnHapus.setBackground(Color.DARK_GRAY);
        btnHapus.setForeground(Color.WHITE);

        panelTombol.add(btnSimpan);
        panelTombol.add(btnReset);
        panelTombol.add(btnHapus);

        // --- KONFIGURASI JTABLE ---
        // 1. Membuat nama-nama kolom
        String[] namaKolom = {"Nama Komponen", "Merk", "Kategori", "Harga (Rp)", "Stok"};

        // 2. Inisialisasi Model (Data kosong di awal)
        modelTabel = new DefaultTableModel(null, namaKolom);

        // 3. Inisialisasi JTable dengan model di atas
        tabelData = new JTable(modelTabel);

        // 4. Masukkan tabel ke ScrollPane (Agar ada header dan bisa discroll)
        JScrollPane scrollPane = new JScrollPane(tabelData);

        // --- MENYUSUN LAYOUT TENGAH & BAWAH ---
        JPanel panelTengah = new JPanel(new BorderLayout());
        panelTengah.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelTengah.add(panelTombol, BorderLayout.NORTH); // Tombol di atas tabel
        panelTengah.add(scrollPane, BorderLayout.CENTER); // Tabel mengisi sisa ruang

        add(panelTengah, BorderLayout.CENTER);

        // === LOGIKA EVENT ===

        // Aksi Tombol Simpan
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simpanDataKeTabel();
            }
        });

        // Aksi Tombol Reset
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });

        // Aksi Tombol Hapus Baris
        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hapusBaris();
            }
        });
    }

    private void simpanDataKeTabel() {
        String nama = textNama.getText().trim();
        String merk = (String) comboMerk.getSelectedItem();
        String kategori = (String) comboKategori.getSelectedItem();
        String harga = textHarga.getText().trim();
        String stok = textStok.getText().trim();

        // Validasi
        if (nama.isEmpty() || harga.isEmpty() || stok.isEmpty() || merk.equals("-- Pilih Brand --")) {
            JOptionPane.showMessageDialog(this,
                    "Mohon lengkapi semua data!",
                    "Data Belum Lengkap",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            // === MEMASUKKAN DATA KE MODEL TABEL ===
            // Data disiapkan dalam bentuk Array Object
            Object[] dataBaris = {nama, merk, kategori, harga, stok};

            // Tambahkan baris baru ke model
            modelTabel.addRow(dataBaris);

            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan ke tabel!");
            resetForm();
        }
    }

    private void resetForm() {
        textNama.setText("");
        comboMerk.setSelectedIndex(0);
        comboKategori.setSelectedIndex(0);
        textHarga.setText("");
        textStok.setText("");
        textNama.requestFocus();
    }

    private void hapusBaris() {
        // Cek baris mana yang dipilih user
        int barisTerpilih = tabelData.getSelectedRow();

        if (barisTerpilih >= 0) {
            // Hapus baris dari model
            modelTabel.removeRow(barisTerpilih);
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris di tabel yang ingin dihapus terlebih dahulu.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GudangKomponenApp_Table().setVisible(true);
        });
    }
}