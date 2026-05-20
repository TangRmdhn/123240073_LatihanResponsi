package Model.Film;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOFilm implements InterfaceDAOFilm {

    @Override
    public void insert(ModelFilm film) {
        try{
            String query = "INSERT INTO film (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?);";
            PreparedStatement statement = Connector.connect().prepareStatement(query);
            statement.setString(1, film.getJudul());
            statement.setFloat(2, film.getAlur());
            statement.setFloat(3, film.getPenokohan());
            statement.setFloat(4, film.getAkting());
            statement.setFloat(5, film.getNilai());
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e){
            System.out.println("Input failed : " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelFilm film) {
        try {
            String query = "UPDATE film SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id_film=?;";
            PreparedStatement statement = Connector.connect().prepareStatement(query);
            statement.setString(1, film.getJudul());
            statement.setFloat(2, film.getAlur());
            statement.setFloat(3, film.getPenokohan());
            statement.setFloat(4, film.getAkting());
            statement.setFloat(5, film.getNilai());
            statement.setInt(6, film.getIdFilm());
            
            statement.executeUpdate();
            statement.close();
        } catch(SQLException e){
            System.out.println("Update failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM film WHERE id_film=?;";
            PreparedStatement statement = Connector.connect().prepareStatement(query);
            statement.setInt(1, id);
            
            statement.executeUpdate();
            statement.close();
        } catch(SQLException e){
            System.out.println("Delete failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelFilm> getAll() {
        List<ModelFilm> listFilm = null;
        try {
            listFilm = new ArrayList<>();
            Statement statement = Connector.connect().createStatement();
            String query = "SELECT * FROM film;";
            ResultSet resultSet = statement.executeQuery(query);
            
            while(resultSet.next()){
                ModelFilm film = new ModelFilm();
                film.setIdFilm(resultSet.getInt("id_film"));
                film.setJudul(resultSet.getString("judul"));
                film.setAlur(resultSet.getFloat("alur"));
                film.setPenokohan(resultSet.getFloat("penokohan"));
                film.setAkting(resultSet.getFloat("akting"));
                film.setNilai(resultSet.getFloat("nilai"));
                
                listFilm.add(film);
            }
            statement.close();
        } catch (SQLException e){
            System.out.println("Error : " + e.getLocalizedMessage());
        }
        return listFilm;
    }
}