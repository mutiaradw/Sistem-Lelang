package lelang;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LelangFrame2 extends JFrame {
    private JTextField jTextFieldID, jTextFieldSeokjin, jTextFieldAra;
    private JTextArea jTextAreaOutput;
    private LelangFrame lelangFrame;

    // konstruktor LelangFrame2 menginisialisasi komponen-komponen GUI 
    public LelangFrame2(LelangFrame lelangFrame) {
        this.lelangFrame = lelangFrame; //// instance dari LelangFrame
        
        setTitle("Lelang Frame 2");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // label dan TextField untuk ID Barang
        JLabel jLabelBarang = new JLabel("Masukkan ID Barang:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(jLabelBarang, gbc);
        
        jTextFieldID = new JTextField();
        gbc.gridx = 1;
        add(jTextFieldID, gbc);
        
        // label dan TextField untuk Harga Tawaran Seokjin
        JLabel jLabelSeokjin = new JLabel("Masukkan Harga Tawaran Seokjin:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(jLabelSeokjin, gbc);
        
        jTextFieldSeokjin = new JTextField();
        gbc.gridx = 1;
        add(jTextFieldSeokjin, gbc);
        
        // label dan TextField untuk Harga Tawaran Ara
        JLabel jLabelAra = new JLabel("Masukkan Harga Tawaran Ara:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(jLabelAra, gbc);
        
        jTextFieldAra = new JTextField();
        gbc.gridx = 1;
        add(jTextFieldAra, gbc);
        
        // tombol Submit untuk memproses penawaran
        JButton jButtonSubmit = new JButton("Submit");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        jButtonSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                processBids(); // memanggil metode processBids ketika tombol "Submit" ditekan
            }
        });
        add(jButtonSubmit, gbc);
        
        // textArea untuk output
        jTextAreaOutput = new JTextArea();
        jTextAreaOutput.setLineWrap(true);
        jTextAreaOutput.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(jTextAreaOutput);
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(scrollPane, gbc);

        // tombol untuk menampilkan laporan
        JButton jButtonReport = new JButton("Tampilkan Laporan");
        gbc.gridy = 5;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        jButtonReport.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showReport(); // memanggil metode showReport ketika tombol "Tampilkan Laporan" ditekan
            }
        });
        add(jButtonReport, gbc);

        // penambahan tombol kembali ke LelangFrame 
        JButton jButtonBack = new JButton("Kembali ke Awal");
        gbc.gridy = 6;
        jButtonBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // tutup LelangFrame2
                dispose();
                // buka kembali LelangFrame
                lelangFrame.setVisible(true);
            }
        });
        add(jButtonBack, gbc);

        // menampilkan daftar barang di awal
        jTextAreaOutput.setText(lelangFrame.getListBarang());
    }

    // metode untuk memproses penawaran
    private void processBids() {
        int idBarang = Integer.parseInt(jTextFieldID.getText());
        
        boolean statusBarang = lelangFrame.getBarang().getStatus(idBarang);
        if (!statusBarang) {
            jTextAreaOutput.setText("Maaf, barang sudah terjual dan tidak bisa ditawar lagi.");
            return;
        }
        
        int hargaSeokjin = Integer.parseInt(jTextFieldSeokjin.getText());
        int hargaAra = Integer.parseInt(jTextFieldAra.getText());

        String namaBarang = lelangFrame.getBarang().getNamaBarang(idBarang);

        StringBuilder sb = new StringBuilder();
        sb.append("Barang yang akan dilelang adalah ").append(namaBarang).append("\n");
        sb.append("------------------------------------------------\n");
        sb.append("Seokjin menawar ").append(hargaSeokjin).append("\n");
        sb.append("Ara menawar ").append(hargaAra).append("\n");
        sb.append("------------------------------------------------\n");

        String pemenang;
        int hargaTertinggi;

        if (hargaSeokjin > hargaAra) {
            pemenang = "Seokjin";
            hargaTertinggi = hargaSeokjin;
        } else {
            pemenang = "Ara";
            hargaTertinggi = hargaAra;
        }

        sb.append("Pelelangan barang ").append(namaBarang).append(" sebagai berikut:\n");
        sb.append("Nama\tHarga\n");
        sb.append("Seokjin\t").append(hargaSeokjin).append("\n");
        sb.append("Ara\t").append(hargaAra).append("\n");
        sb.append("------------------------------------------------\n");
        sb.append("Pemenang lelang yaitu ").append(pemenang).append(" dengan harga penawaran ").append(hargaTertinggi).append("\n");

        // update status barang menjadi "Terjual"
        lelangFrame.getBarang().setStatus(idBarang, false);

        jTextAreaOutput.setText(sb.toString());
    }

    // metode untuk menampilkan laporan
    private void showReport() {
        StringBuilder report = new StringBuilder();
        report.append("------- LAPORAN LELANG -------\n");
        
        report.append("Tabel Barang\n");
        report.append(lelangFrame.getListBarang()).append("\n");
    
        report.append("Tabel Masyarakat\n");
        // tambahkan informasi masyarakat sesuai kebutuhan
        report.append("Nama\tAlamat\tTelepon\n");
        report.append("Ara\tSawojajar\t08123456666\n");
        report.append("Seokjin\tIjen\t081222233344\n\n");
    
        report.append("Tabel Petugas\n");
        // tambahkan informasi petugas sesuai kebutuhan
        report.append("Nama\tAlamat\tTelepon\n");
        report.append("Gyu\tSoekarno Hatta\t081112223333\n\n");
    
        report.append("Laporan Pelelangan\n");
        report.append("Nama Barang\tHarga\tStatus\n");
    
        // memperbarui laporan pelelangan berdasarkan data barang yang sesuai
        int jmlBarang = lelangFrame.getBarang().getJmlBarang();
        for (int i = 0; i < jmlBarang; i++) {
            // ambil nama barang dari objek Barang menggunakan ID barang
            String namaBarang = lelangFrame.getBarang().getNamaBarang(i);
            // ambil status barang dari objek Barang menggunakan ID barang
            boolean statusBarang = lelangFrame.getBarang().getStatus(i);
            // hanya tampilkan barang yang terjual
            if (!statusBarang) {
                // ambil harga barang dari objek Barang menggunakan ID barang
                int hargaBarang = lelangFrame.getBarang().getHarga(i);
                // tambahkan ke laporan
                report.append(namaBarang).append("\t").append(hargaBarang).append("\tTerjual\n");
            }
        }
    
        jTextAreaOutput.setText(report.toString());
    }
    
}
