package model;

import java.time.LocalDateTime;

//KÉSZ

public class SportEsemeny extends Esemeny {

    private String csapat1;
    private String csapat2;

    public SportEsemeny(LocalDateTime idopont, String leiras, String helyszin,
                        String csapat1, String csapat2) {
        super(idopont, leiras, helyszin);
        this.csapat1 = csapat1;
        this.csapat2 = csapat2;
    }

    public String getCsapat1() {
        return csapat1;
    }

    public String getCsapat2() {
        return csapat2;
    }

    @Override
    public String getTipus() {
        return "Sport";
    }

    @Override
    public String getAdatok() {
        return super.getAdatok() +
                "\nCsapatok: " + csapat1 + " vs " + csapat2;
    }
}