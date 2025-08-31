package lelang;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LelangFrame extends JFrame {
    private JTextField jTextField1, jTextField2, jTextField3, jTextField4;
    private JTextArea jTextArea1;
    private Barang barang;
    private Masyarakat masyarakat;
    private Petugas petugas;

    public LelangFrame() {
        // inisialisasi objek Barang, Masyarakat, dan Petugas
        barang = new Barang();
        masyarakat = new Masyarakat();
        petugas = new Petugas();
        // pengaturan dasar JFrame
        setTitle("Sistem Lelang");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // menambahkan komponen-komponen GUI ke dalam frame
        JLabel jLabel1 = new JLabel("Pelelangan Kita", SwingConstants.CENTER);
        jLabel1.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(jLabel1, gbc);
        // mengatur tata letak komponen lainnya
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        JLabel jLabel2 = new JLabel("Masukkan ID Petugas :");
        gbc.gridx = 0;
        add(jLabel2, gbc);
        
        jTextField1 = new JTextField();
        gbc.gridx = 1;
        add(jTextField1, gbc);
        
        JLabel jLabel3 = new JLabel("Masukkan ID Masyarakat :");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(jLabel3, gbc);
        
        jTextField2 = new JTextField();
        gbc.gridx = 1;
        add(jTextField2, gbc);
        
        JLabel jLabel4 = new JLabel("Masukkan Nama Barang :");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(jLabel4, gbc);
        
        jTextField3 = new JTextField();
        gbc.gridx = 1;
        add(jTextField3, gbc);
        
        JLabel jLabel5 = new JLabel("Masukkan Harga Barang :");
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(jLabel5, gbc);
        
        jTextField4 = new JTextField();
        gbc.gridx = 1;
        add(jTextField4, gbc);
        
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        //
        jTextArea1 = new JTextArea();
        jTextArea1.setLineWrap(true);
        jTextArea1.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(jTextArea1);
        add(scrollPane, gbc);
        
        gbc.gridwidth = 1;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 6;

        // menambahkan tombol dan action listener-nya
        JButton jButton1 = new JButton("Tambah Tawaran");
        jButton1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new LelangFrame2(LelangFrame.this).setVisible(true);
            }
        });
        gbc.gridx = 0;
        add(jButton1, gbc);
        
        JButton jButton2 = new JButton("Detail Masyarakat");
        jButton2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                detailMasyarakat();
            }
        });
        gbc.gridx = 1;
        add(jButton2, gbc);
        
        JButton jButton3 = new JButton("Mulai Lelang");
        jButton3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mulaiLelang();
            }
        });
        gbc.gridy = 7;
        gbc.gridx = 0;
        add(jButton3, gbc);
        
        JButton jButton4 = new JButton("Detail Petugas");
        jButton4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                detailPetugas();
            }
        });
        gbc.gridx = 1;
        add(jButton4, gbc);
        // tombol untuk mengosongkan input dan output
        JButton jButtonReset = new JButton("Kosongkan");
        gbc.gridy = 8; 
        jButtonReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // mengosongkan semua inputan
                jTextField1.setText("");
                jTextField2.setText("");
                jTextField3.setText("");
                jTextField4.setText("");
                // mengosongkan output
                jTextArea1.setText("");
            }
        });
        add(jButtonReset, gbc);
    }

    // getter untuk mengakses objek barang
    public Barang getBarang() {
        return barang;
    }

    public String getListBarang() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID\tNama\tHarga\tStatus\n");
        int x = barang.getJmlBarang();
        for (int j = 0; j < x; j++) {
            sb.append(j).append("\t")
              .append(barang.getNamaBarang(j)).append("\t")
              .append(barang.getHarga(j)).append("\t")
              .append((barang.getStatus(j) ? "Tersedia" : "Terjual")).append("\n");
        }
        return sb.toString();
    }

    private void detailMasyarakat() {
        int id = Integer.parseInt(jTextField2.getText());
        if (id < 0 || id >= masyarakat.getJmlMasyarakat()) {
            jTextArea1.setText("Masukkan data yang valid!");
        } else {
            jTextArea1.setText("Selamat datang " + masyarakat.getNama(id) + " !!\n" +
                               "Nama : " + masyarakat.getNama(id) + "\n" +
                               "Alamat : " + masyarakat.getAlamat(id) + "\n" +
                               "Telepon : " + masyarakat.getTelepon(id) + "\n" +
                               "Pekerjaan : " + masyarakat.getPekerjaan(id));
        }
    }
    
    private void mulaiLelang() {
        int idPetugas = Integer.parseInt(jTextField1.getText());
        int idMasyarakat = Integer.parseInt(jTextField2.getText());
        String namaBarang = jTextField3.getText();
        int hargaBarang = Integer.parseInt(jTextField4.getText());

        if (idPetugas != 0 || idMasyarakat < 0 || idMasyarakat >= masyarakat.getJmlMasyarakat()) {
            jTextArea1.setText("Masukkan data yang valid!");
            return;
        }

        barang.setIdMasyarakat(idMasyarakat);
        barang.setNamaBarang(namaBarang);
        barang.setHarga(hargaBarang);
        barang.setStatus(Boolean.TRUE);
        
        jTextArea1.setText("Petugas: " + petugas.getNama(idPetugas) + "\n" +
                           "Masyarakat: " + masyarakat.getNama(idMasyarakat) + "\n" +
                           "Barang yang dilelang: " + namaBarang + " dengan harga awal Rp. " + hargaBarang + "\n" +
                           "List barang sebagai berikut:\n" +
                           "ID\tNama\tHarga\tStatus\n");

        int x = barang.getJmlBarang();
        for (int j = 0; j < x; j++) {
            jTextArea1.append(j + "\t" +
                              barang.getNamaBarang(j) + "\t" +
                              barang.getHarga(j) + "\t" +
                              (barang.getStatus(j) ? "Tersedia" : "Terjual") + "\n");
        }
    }
    
    private void detailPetugas() {
        int id = Integer.parseInt(jTextField1.getText());
        if (id != 0) {
            jTextArea1.setText("Masukkan data yang valid!");
        } else {
            jTextArea1.setText("Petugas yang menjalankan pelelangan :\n" +
                               "Nama : " + petugas.getNama(id) + "\n" +
                               "Alamat : " + petugas.getAlamat(id) + "\n" +
                               "Telepon : " + petugas.getTelepon(id) + "\n" +
                               "Lama Bertugas : " + petugas.getLamaBertugas(id) + " Tahun");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LelangFrame().setVisible(true);
            }
        });
    }
}
