package tests.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    // Le driver est stocké ici une fois crée, pour etre réutilisé
    // par toute l'app tant que la session est active
    private  static AndroidDriver driver;

    //Adresse du serveur appium ( lancé en local avec la commande "appium")
    private static final String APPIUM_SERVEUR_URL = "http://127.0.0.1:4723";

    // Cree et demarre une nouvelle session appium, connectée à la calculatrice
    public static AndroidDriver initializeDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel_6");
        options.setAppPackage("com.motorola.cn.calculator");
        options.setAppActivity("com.motorola.cn.calculator.calculator");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(new URL(APPIUM_SERVEUR_URL), options);
        return driver;
    }

    // Renvoie le driver déjà crée (utile pour le récupérer depuis un autre fichier)
    public static AndroidDriver getDriver() {
        return driver;
    }

    //ferme proprement la session appium à la fin d'un test
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
