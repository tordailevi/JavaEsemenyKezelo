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

class EsemenyTorlesTest {

    private EsemenyKezelo kezelo;
    private Esemeny esemeny1;
    private Esemeny esemeny2;

    @BeforeEach
    void setUp() {
        kezelo = new EsemenyKezelo();

        esemeny1 = new SportEsemeny(
                LocalDateTime.now(),
                "Meccs",
                "Aréna",
                "A",
                "B"
        );

        esemeny2 = new KoncertEsemeny(
                LocalDateTime.now(),
                "Koncert",
                "Park",
                "Zenekar"
        );

        kezelo.rogzit(esemeny1);
        kezelo.rogzit(esemeny2);
    }

    @Test
    void letezoEsemenyTorlese() {

        kezelo.esemenyTorlese(esemeny1);

        List<Esemeny> lista = kezelo.osszesEsemeny();

        assertEquals(1, lista.size());
        assertFalse(lista.contains(esemeny1));
        assertTrue(lista.contains(esemeny2));
    }

    @Test
    void nemLetezoEsemenyTorlese() {

        Esemeny uj = new KoncertEsemeny(
                LocalDateTime.now(),
                "Másik",
                "Valahol",
                "Előadó"
        );

        kezelo.esemenyTorlese(uj);

        assertEquals(2, kezelo.osszesEsemeny().size());
    }
}