package Model.Film;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable extends AbstractTableModel {
    List<ModelFilm> daftarFilm;
    
    // ID sengaja disembunyikan dari tampilan tabel sesuai PDF lu
    String kolom[] = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"}; 
    
    public ModelTable(List<ModelFilm> daftarFilm){ 
        this.daftarFilm = daftarFilm; 
    }

    @Override 
    public int getRowCount(){ 
        return daftarFilm.size(); 
    }
    
    @Override 
    public int getColumnCount(){ 
        return kolom.length; 
    }
    
    @Override 
    public String getColumnName(int columnIndex){ 
        return kolom[columnIndex]; 
    }
    
    @Override 
    public Object getValueAt(int rowIndex, int columnIndex){
        switch(columnIndex){
            case 0: return daftarFilm.get(rowIndex).getJudul();
            case 1: return daftarFilm.get(rowIndex).getAlur();
            case 2: return daftarFilm.get(rowIndex).getPenokohan();
            case 3: return daftarFilm.get(rowIndex).getAkting();
            case 4: return daftarFilm.get(rowIndex).getNilai();
            default: return null;
        }
    }
    
    // INI METHOD YANG LUPA LU MASUKIN TANG:
    // Helper untuk mengambil ID dari baris yang dipilih untuk keperluan Update/Delete
    public Integer getIdFilm(int rowIndex) { 
        return daftarFilm.get(rowIndex).getIdFilm(); 
    }
}