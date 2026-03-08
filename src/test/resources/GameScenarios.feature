# Created by Antti at 07/03/2026
Feature: Game screen

  Scenario: Snake movement
    Given Snake is moving to right
    When Game updates one step
    Then Snake moves one tile to right

  Scenario: Snake eating
    #The snake should grow when eating
    Given Snake is moving to right
    And Apple is right of snake head
    And Snake length is 3
    And Score is 0
    When Game updates one step
    Then Snake moves one tile to right
    And Snake length is 4
    And Apple disappears
    And Apple should spawn in a random position on an empty tile
    And Score becomes 1

  Scenario: Snake collides with wall
    Given Wall is in front of snake
    When Game updates one step
    Then The game ends

  Scenario: Snake collides with itself
    Given Snake body is in front of snake
    When Game updates one step
    Then The game ends



