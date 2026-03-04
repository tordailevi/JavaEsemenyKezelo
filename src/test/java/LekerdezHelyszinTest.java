package test;

import controller.EsemenyKezelo;
import model.Esemeny;
import model.KoncertEsemeny;
import model.SportEsemeny;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//KÉSZ

class LekerdezHelyszinTest {

    private EsemenyKezelo kezelo;

    @BeforeEach
    void setUp() {
        kezelo = new EsemenyKezelo();

        kezelo.rogzit(new SportEsemeny(
                LocalDateTime.now(),
                "Meccs",
                "Aréna",
                "A",
                "B"
        ));

        kezelo.rogzit(new KoncertEsemeny(
                LocalDateTime.now(),
                "Koncert",
                "Park",
                "Zenekar"
        ));

        kezelo.rogzit(new KoncertEsemeny(
                LocalDateTime.now(),
                "Másik koncert",
                "Park",
                "Másik zenekar"
        ));
    }

    @Test
    void helyszinAlapjanLekerdezes() {

        List<Esemeny> parkEsemények = kezelo.lekerdezHelyszin("Park");

        assertEquals(2, parkEsemények.size());
        assertTrue(
                parkEsemények.stream()
                        .allMatch(e -> e.getHelyszin().equalsIgnoreCase("Park"))
        );
    }

    @Test
    void nincsTalalat() {

        List<Esemeny> lista = kezelo.lekerdezHelyszin("NincsIlyen");

        assertTrue(lista.isEmpty());
    }
}