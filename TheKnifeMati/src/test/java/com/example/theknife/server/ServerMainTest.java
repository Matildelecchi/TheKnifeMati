package com.example.theknife.server;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.Connection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.theknife.common.Ristorante;

class ServerMainTest {
    private ServerMain server;

    @BeforeEach
    void creaServerSenzaDatabase() throws Exception {
        server = new ServerMain() {
            @Override
            public Connection getConnection() {
                return fail("La creazione con un telefono mancante non deve accedere al database");
            }
        };
    }

    @Test
    void rifiutaTelefonoNullo() throws Exception {
        assertFalse(server.setRistorante(ristoranteConTelefono(null), "proprietario"));
    }

    @Test
    void rifiutaTelefonoVuoto() throws Exception {
        assertFalse(server.setRistorante(ristoranteConTelefono(""), "proprietario"));
    }

    @Test
    void rifiutaTelefonoDiSoliSpazi() throws Exception {
        assertFalse(server.setRistorante(ristoranteConTelefono("   "), "proprietario"));
    }

    private Ristorante ristoranteConTelefono(String telefono) {
        return new Ristorante(telefono, "Ristorante di prova", "Via Roma 1", "Italia", "Como",
                "", "", "", "Nessun premio", "Italiana", 0.0, false, "€", false, false, "",
                "proprietario");
    }
}
