Feature: Opérations arithmétiques de la calculatrice

  Background:
    Given l'application Calculatrice est ouverte

  @smoke
  Scenario: Addition de deux nombres entiers
    When l'utilisateur saisit le nombre 250
    And l'utilisateur appuie sur l'opérateur addition
    And l'utilisateur saisit le nombre 456
    And l'utilisateur appuie sur le bouton égal
    Then le résultat affiché doit être 706

  @regressio
  Scenario: Soustraction de deux nombres entiers
    When l'utilisateur saisit le nombre 10
    And l'utilisateur appuie sur l'opérateur soustraction
    And l'utilisateur saisit le nombre 4
    And l'utilisateur appuie sur le bouton égal
    Then le résultat affiché doit être 6

  @regression
  Scenario: Multiplication de deux nombres entiers
    When l'utilisateur saisit le nombre 6
    And l'utilisateur appuie sur l'opérateur multiplication
    And l'utilisateur saisit le nombre 7
    And l'utilisateur appuie sur le bouton égal
    Then le résultat affiché doit être 42

  @smoke
  Scenario: Division de deux nombres entiers
    When l'utilisateur saisit le nombre 20
    And l'utilisateur appuie sur l'opérateur division
    And l'utilisateur saisit le nombre 4
    And l'utilisateur appuie sur le bouton égal
    Then le résultat affiché doit être 5

  @edge-case @regression
  Scenario: Division par zéro
    When l'utilisateur saisit le nombre 5
    And l'utilisateur appuie sur l'opérateur division
    And l'utilisateur saisit le nombre 0
    And l'utilisateur appuie sur le bouton égal
    Then un message d'erreur doit être affiché