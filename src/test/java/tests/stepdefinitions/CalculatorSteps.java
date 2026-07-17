package tests.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tests.config.DriverManager;
import tests.screens.CalculatorScreen;

import static org.testng.AssertJUnit.assertEquals;

public class CalculatorSteps {
    // Créé une seule fois, réutilisé dans toutes les méthodes de cette classe
    private final CalculatorScreen calculatorScreen = new CalculatorScreen(DriverManager.getDriver());

    @Given("l'application Calculatrice est ouverte")
    public void l_application_calculatrice_est_ouverte() {
        // Rien à faire ici : Hooks.java a déjà démarré la session et lancé l'app
        // Ce step existe pour la LISIBILITÉ du scénario, pas pour une action technique
    }

    @When("l'utilisateur saisit le nombre {int}")
    public void l_utilisateur_saisit_le_nombre(int nombre) {
        calculatorScreen.clickDigit(nombre);
    }

    @And("l'utilisateur appuie sur l'opérateur addition")
    public void l_utilisateur_appuie_sur_l_operateur_addition() {
        calculatorScreen.clickAdd();
    }

    @And("l'utilisateur appuie sur l'opérateur soustraction")
    public void l_utilisateur_appuie_sur_l_operateur_soustraction() {
        calculatorScreen.clickSubtract();
    }

    @And("l'utilisateur appuie sur l'opérateur multiplication")
    public void l_utilisateur_appuie_sur_l_operateur_multiplication() {
        calculatorScreen.clickMultiply();
    }

    @And("l'utilisateur appuie sur l'opérateur division")
    public void l_utilisateur_appuie_sur_l_operateur_division() {
        calculatorScreen.clickDivide();
    }

    @And("l'utilisateur appuie sur le bouton égal")
    public void l_utilisateur_appuie_sur_le_bouton_egal() {
        calculatorScreen.clickEquals();
    }

    @Then("le résultat affiché doit être {int}")
    public void le_resultat_affiche_doit_etre(int resultatAttendu) {
        String resultatAffiche = calculatorScreen.getResult();
        assertEquals(resultatAffiche, String.valueOf(resultatAttendu));
    }

    @Then("un message d'erreur doit être affiché")
    public void un_message_d_erreur_doit_etre_affiche() {
        String resultatAffiche = calculatorScreen.getResult();
        assertEquals(resultatAffiche, "Cannot divide by zero"); // à ajuster selon ce qu'on observe
    }
}
