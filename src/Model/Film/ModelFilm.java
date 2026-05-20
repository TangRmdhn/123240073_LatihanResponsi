package Model.Film;

public class ModelFilm {
    private Integer id_film;
    private String judul;
    private Float alur, penokohan, akting, nilai;

    public Integer getIdFilm() {
        return id_film;
    }

    public void setIdFilm(Integer id_film) {
        this.id_film = id_film;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public Float getAlur() {
        return alur;
    }

    public void setAlur(Float alur) {
        this.alur = alur;
    }

    public Float getPenokohan() {
        return penokohan;
    }

    public void setPenokohan(Float penokohan) {
        this.penokohan = penokohan;
    }

    public Float getAkting() {
        return akting;
    }

    public void setAkting(Float akting) {
        this.akting = akting;
    }

    public Float getNilai() {
        return nilai;
    }

    public void setNilai(Float nilai) {
        this.nilai = nilai;
    }
}