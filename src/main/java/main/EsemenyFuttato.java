package main;

import controller.EsemenyKezelo;
import model.Esemeny;
import model.KoncertEsemeny;
import model.SportEsemeny;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

//KÉSZ

public class EsemenyFuttato {

    public static void main(String[] args) {

        EsemenyKezelo kezelo = new EsemenyKezelo();

        feltoltTesztAdatokkal(kezelo);
        osszesEsemenyKiiras(kezelo);
        tipusSzerintiLekerdezes(kezelo);
        idointervallumLekerdezes(kezelo);
        napiLekerdezes(kezelo);
        helyszinLekerdezes(kezelo);
        torlesTeszt(kezelo);
    }

    private static void feltoltTesztAdatokkal(EsemenyKezelo kezelo) {

        SportEsemeny meccs = new SportEsemeny(
                LocalDateTime.of(2026, 3, 10, 18, 0),
                "Bajnoki mérkőzés",
                "Puskás Aréna",
                "FTC",
                "Újpest"
        );

        KoncertEsemeny koncert1 = new KoncertEsemeny(
                LocalDateTime.of(2026, 3, 12, 20, 0),
                "Tavaszi turné",
                "Budapest Park",
                "AWS"
        );

        KoncertEsemeny koncert2 = new KoncertEsemeny(
                LocalDateTime.of(2026, 3, 12, 21, 0),
                "Afterparty koncert",
                "Budapest Park",
                "Carson Coma"
        );

        kezelo.rogzit(meccs);
        kezelo.rogzit(koncert1);
        kezelo.rogzit(koncert2);
    }

    private static void osszesEsemenyKiiras(EsemenyKezelo kezelo) {
        System.out.println("=== ÖSSZES ESEMÉNY ===");
        kiirLista(kezelo.osszesEsemeny());
    }

    private static void tipusSzerintiLekerdezes(EsemenyKezelo kezelo) {
        System.out.println("\n=== KONCERTEK ===");
        kiirLista(kezelo.lekerdezTipussal("Koncert"));
    }

    private static void idointervallumLekerdezes(EsemenyKezelo kezelo) {
        System.out.println("\n=== MÁRCIUS 11-13 KÖZÖTT ===");

        List<Esemeny> lista = kezelo.lekerdezIdoAlapjan(
                LocalDateTime.of(2026, 3, 11, 0, 0),
                LocalDateTime.of(2026, 3, 13, 23, 59)
        );

        kiirLista(lista);
    }

    private static void napiLekerdezes(EsemenyKezelo kezelo) {
        System.out.println("\n=== MÁRCIUS 12-I ESEMÉNYEK ===");

        List<Esemeny> lista = kezelo.lekerdezPontosNap(
                LocalDate.of(2026, 3, 12)
        );

        kiirLista(lista);
    }

    private static void helyszinLekerdezes(EsemenyKezelo kezelo) {
        System.out.println("\n=== BUDAPEST PARK ESEMÉNYEK ===");

        List<Esemeny> lista = kezelo.lekerdezHelyszin("Budapest Park");

        kiirLista(lista);
    }

    private static void torlesTeszt(EsemenyKezelo kezelo) {
        System.out.println("\n=== TÖRLÉS TESZT ===");

        List<Esemeny> osszes = kezelo.osszesEsemeny();

        if (!osszes.isEmpty()) {
            Esemeny torlendo = osszes.get(0);
            kezelo.esemenyTorlese(torlendo);
        }

        kiirLista(kezelo.osszesEsemeny());
    }

    private static void kiirLista(List<Esemeny> lista) {

        if (lista.isEmpty()) {
            System.out.println("Nincs találat.");
            return;
        }

        for (Esemeny e : lista) {
            System.out.println(e.getAdatok());
            System.out.println("---------------------");
        }
    }
}