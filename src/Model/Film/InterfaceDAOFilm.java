package Model.Film;

import java.util.List;

public interface InterfaceDAOFilm {
    public void insert(ModelFilm film);
    public void update(ModelFilm film);
    public void delete(int id);
    public List<ModelFilm> getAll();
}