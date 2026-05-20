package View.Film;

import Controller.ControllerFilm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class InputData extends JFrame {
    ControllerFilm controller;
    
    JLabel header = new JLabel("Input Movie");
    JLabel labelInputJudul = new JLabel("Judul");
    JLabel labelInputAlur = new JLabel("Alur (0-5)");
    JLabel labelInputPenokohan = new JLabel("Penokohan (0-5)");
    JLabel labelInputAkting = new JLabel("Akting (0-5)");
    
    JTextField inputJudul = new JTextField();
    JTextField inputAlur = new JTextField();
    JTextField inputPenokohan = new JTextField();
    JTextField inputAkting = new JTextField();
    
    JButton tombolTambah = new JButton("Tambah");
    JButton tombolKembali = new JButton("Kembali");

    public InputData() {
        setTitle("Input Movie");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(480, 420);

        add(header);
        add(labelInputJudul); add(inputJudul);
        add(labelInputAlur); add(inputAlur);
        add(labelInputPenokohan); add(inputPenokohan);
        add(labelInputAkting); add(inputAkting);
        add(tombolTambah); add(tombolKembali);

        header.setBounds(20, 8, 440, 24);
        labelInputJudul.setBounds(20, 32, 440, 24); inputJudul.setBounds(18, 56, 440, 36);
        labelInputAlur.setBounds(20, 96, 440, 24); inputAlur.setBounds(18, 120, 440, 36);
        labelInputPenokohan.setBounds(20, 160, 440, 24); inputPenokohan.setBounds(18, 184, 440, 36);
        labelInputAkting.setBounds(20, 224, 440, 24); inputAkting.setBounds(18, 248, 440, 36);
        
        tombolKembali.setBounds(20, 320, 215, 40);
        tombolTambah.setBounds(240, 320, 215, 40);
        
        controller = new ControllerFilm(this);

        tombolKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ViewData();
            }
        });

        tombolTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.insertFilm();
            }
        });
    }
    
    public String getInputJudul() { return inputJudul.getText(); }
    public String getInputAlur() { return inputAlur.getText(); }
    public String getInputPenokohan() { return inputPenokohan.getText(); }
    public String getInputAkting() { return inputAkting.getText(); }
}