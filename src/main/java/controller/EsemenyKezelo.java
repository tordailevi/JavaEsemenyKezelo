package controller;

import model.Esemeny;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//KÉSZ

public class EsemenyKezelo {

    private List<Esemeny> esemenyek = new ArrayList<>();

    public void rogzit(Esemeny e) {
        esemenyek.add(e);
    }

    public List<Esemeny> osszesEsemeny() {
        return new ArrayList<>(esemenyek);
    }

    public List<Esemeny> lekerdezTipussal(String tipus) {
        return esemenyek.stream()
                .filter(e -> e.getTipus().equalsIgnoreCase(tipus))
                .collect(Collectors.toList());
    }

    public List<Esemeny> lekerdezIdoAlapjan(LocalDateTime tol, LocalDateTime ig) {
        return esemenyek.stream()
                .filter(e -> !e.getIdopont().isBefore(tol) &&
                        !e.getIdopont().isAfter(ig))
                .collect(Collectors.toList());
    }

    public List<Esemeny> lekerdezPontosNap(LocalDate datum) {
        return esemenyek.stream()
                .filter(e -> e.getIdopont().toLocalDate().equals(datum))
                .collect(Collectors.toList());
    }

    public List<Esemeny> lekerdezHelyszin(String helyszin) {
        return esemenyek.stream()
                .filter(e -> e.getHelyszin().equalsIgnoreCase(helyszin))
                .collect(Collectors.toList());
    }

    public void esemenyTorlese(Esemeny e) {
        esemenyek.remove(e);
    }
}