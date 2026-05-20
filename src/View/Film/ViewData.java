package View.Film;

import Controller.ControllerFilm;
import Model.Film.ModelFilm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewData extends JFrame {
    Integer baris;
    ControllerFilm controller;

    JLabel header = new JLabel("Daftar Movie");
    JButton tombolTambah = new JButton("Tambah Movie");
    JButton tombolEdit = new JButton("Edit Movie");
    JButton tombolHapus = new JButton("Hapus Movie");

    JTable table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;
    String namaKolom[] = {"ID", "Judul", "Alur", "Penokohan", "Akting", "Nilai"};

    public ViewData() {
        tableModel = new DefaultTableModel(namaKolom, 0);
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        setTitle("Daftar Movie");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(700, 540);

        add(header);
        add(scrollPane);
        add(tombolTambah);
        add(tombolEdit);
        add(tombolHapus);

        header.setBounds(20, 8, 440, 24);
        scrollPane.setBounds(20, 36, 640, 320);
        tombolTambah.setBounds(20, 370, 640, 40);
        tombolEdit.setBounds(20, 414, 640, 40);
        tombolHapus.setBounds(20, 456, 640, 40);

        controller = new ControllerFilm(this);
        controller.showAllFilm();

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                baris = table.getSelectedRow();
            }
        });

        tombolTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new InputData();
            }
        });

        tombolEdit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    ModelFilm filmTerpilih = new ModelFilm();
                    
                    Integer id = (Integer) table.getValueAt(selectedRow, 0);
                    String judul = table.getValueAt(selectedRow, 1).toString();
                    Float alur = (Float) table.getValueAt(selectedRow, 2);
                    Float penokohan = (Float) table.getValueAt(selectedRow, 3);
                    Float akting = (Float) table.getValueAt(selectedRow, 4);
                    Float nilai = (Float) table.getValueAt(selectedRow, 5);
                    
                    filmTerpilih.setIdFilm(id);
                    filmTerpilih.setJudul(judul);
                    filmTerpilih.setAlur(alur);
                    filmTerpilih.setPenokohan(penokohan);
                    filmTerpilih.setAkting(akting);
                    filmTerpilih.setNilai(nilai);

                    dispose();
                    new EditData(filmTerpilih);
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });

        tombolHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    controller.deleteFilm(selectedRow);
                    baris = null;
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });
    }

    public JTable getTableFilm() {
        return table;
    }
}