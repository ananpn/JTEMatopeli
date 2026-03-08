# Created by Antti at 08/03/2026
Feature: High Scores Testing
  # Enter feature description here

  Scenario: Highest score saved
    Given The high score is 100
    And The score 500 is saved
    Then The high score in file is 500

  Scenario: Only 10 high scores saved
    Given The high scores list contains exactly these 10 scores: "500, 450, 400, 350, 300, 250, 200, 150, 120, 100"
    And The least high score is 100
    When We try to save score 90
    Then The high scores are unchanged

  Scenario: Adding a score keeps only top 10
    Given The high scores list contains exactly these 10 scores: "500, 450, 400, 350, 300, 250, 200, 150, 120, 100"
    When We try to save score 110
    Then The high scores list still has 10 scores
    And The new lowest score is 110

