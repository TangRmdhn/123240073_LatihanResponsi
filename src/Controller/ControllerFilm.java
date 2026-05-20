package Controller;

import Model.Film.*;
import View.Film.MainView;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerFilm {
    MainView mainView;
    InterfaceDAOFilm daoFilm;
    List<ModelFilm> daftarFilm;
    
    public ControllerFilm(MainView mainView){
        this.mainView = mainView;
        this.daoFilm = new DAOFilm();
    }
    
    public void showAllFilm(){
        daftarFilm = daoFilm.getAll();
        ModelTable tableModel = new ModelTable(daftarFilm);
        mainView.getTableFilm().setModel(tableModel);
    }
    
    public void insertFilm(){
        try{
            if("".equals(mainView.getInputJudul()) || "".equals(mainView.getInputAlur()) || "".equals(mainView.getInputPenokohan()) || "".equals(mainView.getInputAkting())){
                throw new Exception("Semua data tidak boleh kosong!");
            }
            
            Float alur = Float.parseFloat(mainView.getInputAlur());
            Float penokohan = Float.parseFloat(mainView.getInputPenokohan());
            Float akting = Float.parseFloat(mainView.getInputAkting());
            
            if (alur < 0 || alur > 5 || penokohan < 0 || penokohan > 5 || akting < 0 || akting > 5) {
                throw new Exception("Nilai harus berada di antara 0 sampai 5!");
            }
            
            Float nilai = (alur + penokohan + akting) / 3;
            
            ModelFilm filmBaru = new ModelFilm();
            filmBaru.setJudul(mainView.getInputJudul());
            filmBaru.setAlur(alur);
            filmBaru.setPenokohan(penokohan);
            filmBaru.setAkting(akting);
            filmBaru.setNilai(nilai);
            
            daoFilm.insert(filmBaru);
            JOptionPane.showMessageDialog(null, "Data Movie Berhasil Ditambahkan");
            
            // Refresh data tabel dan bersihkan formulir
            showAllFilm(); mainView.clearForm();
        } catch (NumberFormatException e) { JOptionPane.showMessageDialog(null, "Error: Nilai Alur, Penokohan, dan Akting harus berupa angka!");
        } catch (Exception e){ JOptionPane.showMessageDialog(null, "Error: " + e.getMessage()); }
    }
    
    public void editFilm(int idFilm){
        try{
            if("".equals(mainView.getInputJudul()) || "".equals(mainView.getInputAlur()) || "".equals(mainView.getInputPenokohan()) || "".equals(mainView.getInputAkting())){
                throw new Exception("Semua data tidak boleh kosong!");
            }
            
            Float alur = Float.parseFloat(mainView.getInputAlur());
            Float penokohan = Float.parseFloat(mainView.getInputPenokohan());
            Float akting = Float.parseFloat(mainView.getInputAkting());
            
            if (alur < 0 || alur > 5 || penokohan < 0 || penokohan > 5 || akting < 0 || akting > 5) {
                throw new Exception("Nilai harus berada di antara 0 sampai 5!");
            }
            
            Float nilai = (alur + penokohan + akting) / 3;
            
            ModelFilm filmEdit = new ModelFilm();
            filmEdit.setIdFilm(idFilm); // ID diatur untuk pembaruan
            filmEdit.setJudul(mainView.getInputJudul());
            filmEdit.setAlur(alur);
            filmEdit.setPenokohan(penokohan);
            filmEdit.setAkting(akting);
            filmEdit.setNilai(nilai);
            
            daoFilm.update(filmEdit);
            JOptionPane.showMessageDialog(null, "Data Movie Berhasil Diupdate");
            
            // Refresh data tabel dan bersihkan formulir
            showAllFilm(); mainView.clearForm();
        } catch (NumberFormatException e) { JOptionPane.showMessageDialog(null, "Error: Nilai Alur, Penokohan, dan Akting harus berupa angka!");
        } catch (Exception e){ JOptionPane.showMessageDialog(null, "Error: " + e.getMessage()); }
    }
    
    public void deleteFilm(int idFilm, String judul){
        int konfirmasi = JOptionPane.showConfirmDialog(null, "Hapus data movie '" + judul + "'?", "Hapus Movie", JOptionPane.YES_NO_OPTION);
        
        if (konfirmasi == JOptionPane.YES_OPTION){
            daoFilm.delete(idFilm);
            JOptionPane.showMessageDialog(null, "Berhasil menghapus data");
            
            // Refresh data tabel dan bersihkan formulir
            showAllFilm(); mainView.clearForm();
        }
    }
}