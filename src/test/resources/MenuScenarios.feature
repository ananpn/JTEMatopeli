# Created by Antti at 07/03/2026
Feature: Menu screen functionality
  # These don't need unit tests; they are tested manually

  Scenario: Start game
    Given We are in Menu screen
    When The user presses 'Start Game' button
    Then Game starts

  Scenario: Show high scores
    Given We are in Menu screen
    When The user presses 'High Scores' button
    Then We move to High Scores screen

  Scenario: Quit game
    Given We are in Menu screen
    When The user presses 'Quit' button
    Then The program exits

  Scenario: Back from High Scores screen
    Given We are in High Scores screen
    When The user presses 'Back' button
    Then We move to Menu screen