package View.Film;

import Controller.ControllerFilm;
import Model.Film.ModelFilm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class EditData extends JFrame {
    ControllerFilm controller;
    
    JLabel header = new JLabel("Edit Movie");
    JLabel labelInputJudul = new JLabel("Judul");
    JLabel labelInputAlur = new JLabel("Alur (0-5)");
    JLabel labelInputPenokohan = new JLabel("Penokohan (0-5)");
    JLabel labelInputAkting = new JLabel("Akting (0-5)");
    
    JTextField inputJudul = new JTextField();
    JTextField inputAlur = new JTextField();
    JTextField inputPenokohan = new JTextField();
    JTextField inputAkting = new JTextField();
    
    JButton tombolEdit = new JButton("Update");
    JButton tombolKembali = new JButton("Kembali");

    public EditData(ModelFilm film) {
        if (film == null) {
            JOptionPane.showMessageDialog(null, "Data movie tidak tersedia.");
            return;
        }

        setTitle("Edit Movie");
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(480, 420);

        add(header);
        add(labelInputJudul); add(inputJudul);
        add(labelInputAlur); add(inputAlur);
        add(labelInputPenokohan); add(inputPenokohan);
        add(labelInputAkting); add(inputAkting);
        add(tombolEdit); add(tombolKembali);

        header.setBounds(20, 8, 440, 24);
        labelInputJudul.setBounds(20, 32, 440, 24); inputJudul.setBounds(18, 56, 440, 36);
        labelInputAlur.setBounds(20, 96, 440, 24); inputAlur.setBounds(18, 120, 440, 36);
        labelInputPenokohan.setBounds(20, 160, 440, 24); inputPenokohan.setBounds(18, 184, 440, 36);
        labelInputAkting.setBounds(20, 224, 440, 24); inputAkting.setBounds(18, 248, 440, 36);
        
        tombolKembali.setBounds(20, 320, 215, 40);
        tombolEdit.setBounds(240, 320, 215, 40);
        
        inputJudul.setText(film.getJudul());
        inputAlur.setText(String.valueOf(film.getAlur()));
        inputPenokohan.setText(String.valueOf(film.getPenokohan()));
        inputAkting.setText(String.valueOf(film.getAkting()));
        
        controller = new ControllerFilm(this);

        tombolKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ViewData();
            }
        });

        tombolEdit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.editFilm(film.getIdFilm());
            }
        });
    }
    
    public String getInputJudul() { return inputJudul.getText(); }
    public String getInputAlur() { return inputAlur.getText(); }
    public String getInputPenokohan() { return inputPenokohan.getText(); }
    public String getInputAkting() { return inputAkting.getText(); }
}