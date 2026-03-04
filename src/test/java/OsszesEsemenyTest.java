package test;

import controller.EsemenyKezelo;
import model.KoncertEsemeny;
import model.SportEsemeny;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

//KÉSZ

class OsszesEsemenyTest {

    private EsemenyKezelo kezelo;

    @BeforeEach
    void setUp() {
        kezelo = new EsemenyKezelo();
    }

    @Test
    void uresLista() {
        assertTrue(kezelo.osszesEsemeny().isEmpty());
    }

    @Test
    void elemekHozzaadasaUtan() {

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

        assertEquals(2, kezelo.osszesEsemeny().size());
    }
}