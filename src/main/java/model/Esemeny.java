package model;

import java.time.LocalDateTime;
import java.util.UUID;

//KÉSZ

public abstract class Esemeny {

    private final UUID id;
    protected LocalDateTime idopont;
    protected String leiras;
    protected String helyszin;
    protected boolean elmaradt;

    public Esemeny(LocalDateTime idopont, String leiras, String helyszin) {
        this.id = UUID.randomUUID();
        this.idopont = idopont;
        this.leiras = leiras;
        this.helyszin = helyszin;
        this.elmaradt = false;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getIdopont() {
        return idopont;
    }

    public String getLeiras() {
        return leiras;
    }

    public String getHelyszin() {
        return helyszin;
    }

    public boolean isElmaradt() {
        return elmaradt;
    }

    public void setIdopont(LocalDateTime ujIdopont) {
        this.idopont = ujIdopont;
    }

    public void setLeiras(String leiras) {
        this.leiras = leiras;
    }

    public void setHelyszin(String helyszin) {
        this.helyszin = helyszin;
    }

    public void elmarad() {
        this.elmaradt = true;
    }

    public abstract String getTipus();

    public String getAdatok() {
        return "ID: " + id +
                "\nTípus: " + getTipus() +
                "\nIdőpont: " + idopont +
                "\nHelyszín: " + helyszin +
                "\nLeírás: " + leiras +
                "\nElmaradt: " + elmaradt;
    }
}