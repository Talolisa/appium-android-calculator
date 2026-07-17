package tests.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import tests.config.DriverManager;

import java.net.MalformedURLException;

public class Hooks {
    // Exécuté automatiquement par Cucumber avant chaque scénario
    @Before
    public void setUp() throws MalformedURLException {
        DriverManager.initializeDriver();
    }

    // Exécuté automatiquement par Cucumber après chaque scénario,
    // que le scénario ait réussi ou échoué
    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
