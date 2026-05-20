package View.Film;

import Controller.ControllerFilm;
import Model.Film.ModelTable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class MainView extends JFrame {
    // Variabel untuk menyimpan ID film yang sedang diedit/dipilih
    private Integer idFilmTerpilih = null;
    ControllerFilm controller;

    // Komponen Tabel
    JTable tableFilm;
    JScrollPane scrollPane;

    // Komponen Formulir Input/Edit (Kanan)
    JLabel labelJudul = new JLabel("Judul");
    JLabel labelAlur = new JLabel("Alur (0-5)");
    JLabel labelPenokohan = new JLabel("Penokohan (0-5)");
    JLabel labelAkting = new JLabel("Akting (0-5)");
    
    JTextField inputJudul = new JTextField();
    JTextField inputAlur = new JTextField();
    JTextField inputPenokohan = new JTextField();
    JTextField inputAkting = new JTextField();

    // Komponen Tombol (Bawah Formulir)
    JButton tombolTambah = new JButton("Tambah");
    JButton tombolUpdate = new JButton("Update");
    JButton tombolDelete = new JButton("Delete");
    JButton tombolClear = new JButton("Clear");

    public MainView() {
        setTitle("Pemberi Nilai Film - MVC Murni");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Gunakan Absolute Layout untuk kemiripan maksimal
        setSize(720, 520); // Sedikit disesuaikan agar rapi

        // 1. Setup Tabel (Kiri)
        tableFilm = new JTable();
        scrollPane = new JScrollPane(tableFilm);
        scrollPane.setBounds(20, 20, 420, 440); // Posisi tabel
        add(scrollPane);

        // 2. Setup Formulir (Kanan)
        labelJudul.setBounds(460, 20, 220, 24); add(labelJudul);
        inputJudul.setBounds(460, 44, 220, 36); add(inputJudul);
        
        labelAlur.setBounds(460, 90, 220, 24); add(labelAlur);
        inputAlur.setBounds(460, 114, 220, 36); add(inputAlur);
        
        labelPenokohan.setBounds(460, 160, 220, 24); add(labelPenokohan);
        inputPenokohan.setBounds(460, 184, 220, 36); add(inputPenokohan);
        
        labelAkting.setBounds(460, 230, 220, 24); add(labelAkting);
        inputAkting.setBounds(460, 254, 220, 36); add(inputAkting);

        // 3. Setup Tombol (Bawah Formulir)
        tombolTambah.setBounds(460, 320, 220, 36); add(tombolTambah);
        tombolUpdate.setBounds(460, 360, 220, 36); add(tombolUpdate);
        tombolDelete.setBounds(460, 400, 220, 36); add(tombolDelete);
        tombolClear.setBounds(460, 440, 220, 36); add(tombolClear);

        controller = new ControllerFilm(this);
        controller.showAllFilm();

        // 4. Action Listener untuk Tabel (Saat baris diklik)
        tableFilm.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = tableFilm.getSelectedRow();
                if (selectedRow >= 0) {
                    // Ambil ID dari ModelTable menggunakan helper method
                    ModelTable modelTable = (ModelTable) tableFilm.getModel();
                    idFilmTerpilih = modelTable.getIdFilm(selectedRow);

                    // Isi formulir dengan data dari baris terpilih
                    inputJudul.setText(tableFilm.getValueAt(selectedRow, 0).toString());
                    inputAlur.setText(tableFilm.getValueAt(selectedRow, 1).toString());
                    inputPenokohan.setText(tableFilm.getValueAt(selectedRow, 2).toString());
                    inputAkting.setText(tableFilm.getValueAt(selectedRow, 3).toString());
                }
            }
        });

        // 5. Action Listeners untuk Tombol-tombol
        tombolTambah.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { controller.insertFilm(); }
        });

        tombolUpdate.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                if (idFilmTerpilih != null) { controller.editFilm(idFilmTerpilih); }
                else { JOptionPane.showMessageDialog(null, "Data belum dipilih dari tabel."); }
            }
        });

        tombolDelete.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                if (idFilmTerpilih != null) {
                    // Ambil judul untuk konfirmasi hapus
                    int selectedRow = tableFilm.getSelectedRow();
                    String judul = tableFilm.getValueAt(selectedRow, 0).toString();
                    controller.deleteFilm(idFilmTerpilih, judul);
                } else { JOptionPane.showMessageDialog(null, "Data belum dipilih dari tabel."); }
            }
        });

        tombolClear.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { clearForm(); }
        });

        setVisible(true);
    }

    // Getters untuk mengambil input dari formulir
    public String getInputJudul() { return inputJudul.getText(); }
    public String getInputAlur() { return inputAlur.getText(); }
    public String getInputPenokohan() { return inputPenokohan.getText(); }
    public String getInputAkting() { return inputAkting.getText(); }
    
    public JTable getTableFilm() { return tableFilm; }

    // Metode untuk membersihkan formulir dan membatalkan pilihan data
    public void clearForm() {
        inputJudul.setText(""); inputAlur.setText(""); inputPenokohan.setText(""); inputAkting.setText("");
        idFilmTerpilih = null;
        tableFilm.clearSelection();
    }
}