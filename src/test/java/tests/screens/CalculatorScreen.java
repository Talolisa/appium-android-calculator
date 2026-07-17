package tests.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CalculatorScreen {
    // le driver qui pilote l'app
    private final AndroidDriver driver;

    // Prefixe commun à tous les resources id de la calculatrice
    // Eviter de repeter dans chaque méthode
    private  static final String PACKAGE_ID = "com.motorola.cn.calculator:id/";

    // constructeur : appelé une seule fois, quand on crée un calculatorScreen
    // on lui donne le driver déjà demarré, pour qu'il puisse intéragir avec l'app
    public CalculatorScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Clique sur un chiffre (0 à 9) ou saisit un nombre composé de plusieurs chiffres (ex: 10, 20)
    public void clickDigit(int digit) {
        // On convertit le nombre en texte pour pouvoir lire chaque chiffre individuellement
        String numberStr = String.valueOf(digit);

        // On boucle sur chaque caractère (ex: '1' puis '0' pour le nombre 10)
        for (int i = 0; i < numberStr.length(); i++) {
            char singleDigit = numberStr.charAt(i);
            driver.findElement(AppiumBy.id(PACKAGE_ID + "digit_" + singleDigit)).click();
        }
    }

    // Clique sur l'opérateur addition
    public void clickAdd() {
        driver.findElement(AppiumBy.id(PACKAGE_ID + "op_add")).click();
    }

    // Clique sur l'opérateur soustraction
    public void clickSubtract() {
        driver.findElement(AppiumBy.id(PACKAGE_ID + "op_sub")).click();
    }

    // Clique sur l'opérateur de multiplication
    public void clickMultiply() {
        driver.findElement(AppiumBy.id(PACKAGE_ID + "op_mul")).click();
    }

    // Clique sur l'opérateur de division
    public void  clickDivide() {
        driver.findElement(AppiumBy.id(PACKAGE_ID + "op_div")).click();
    }

    // Clique sur le bouton égal
    public void clickEquals() {
        driver.findElement(AppiumBy.id(PACKAGE_ID + "eq")).click();
    }

    // Clique sur le bouton AC (effacer tout), utile pour repartir de zéro entre 2 scénarios
       public void clickClear() {
          driver.findElement(AppiumBy.id(PACKAGE_ID + "clr")).click();
       }

    //Lit le texte actuellement affiché comme résultat
     public String getResult() {
         return driver.findElement(AppiumBy.id(PACKAGE_ID + "formula_or_result")).getText();
    }
}
