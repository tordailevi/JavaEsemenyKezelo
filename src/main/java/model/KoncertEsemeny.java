package model;

import java.time.LocalDateTime;

//KÉSZ

public class KoncertEsemeny extends Esemeny {

    private String eloado;

    public KoncertEsemeny(LocalDateTime idopont, String leiras, String helyszin, String eloado) {
        super(idopont, leiras, helyszin);
        this.eloado = eloado;
    }

    public String getEloado() {
        return eloado;
    }

    @Override
    public String getTipus() {
        return "Koncert";
    }

    @Override
    public String getAdatok() {
        return super.getAdatok() +
                "\nElőadó: " + eloado;
    }
}