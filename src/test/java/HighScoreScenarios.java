import Game.HighScoresManager;
import Game.ScoreSerialized;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Instant;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HighScoreScenarios {

    @Before
    public void setup(){
        HighScoresManager.useTestFile();
        HighScoresManager.clearHighScores();
    }

    @After
    public void after() {
        HighScoresManager.useActualFile();
    }

    List<ScoreSerialized> originalHighScores;

    @Given("The high score is {int}")
    public void theHighScoreIs(int arg0) {
        HighScoresManager.clearHighScores();
        HighScoresManager.saveNewScore(new ScoreSerialized(100, "test", Date.from(Instant.now())));
        HighScoresManager.readHighScores();
        assertEquals(arg0, HighScoresManager.highScores.getFirst().getScore());
    }

    @And("The score {int} is saved")
    public void theScoreIsIsSaved(int arg0) {
        HighScoresManager.saveNewScore(new ScoreSerialized(arg0, "test2", Date.from(Instant.now())));

    }

    @Then("The high score in file is {int}")
    public void theHighScoreInFileIs(int arg0) {
        HighScoresManager.readHighScores();
        assertEquals(arg0, HighScoresManager.highScores.getFirst().getScore());
    }

    @Given("There are {int} high scores")
    public void thereAreHighScores(int arg0) {
        HighScoresManager.readHighScores();
        assertEquals(arg0, HighScoresManager.highScores.size());
        originalHighScores = HighScoresManager.highScores;
    }

    @And("The least high score is {int}")
    public void theLeastHighScoreIs(int arg0) {
        HighScoresManager.readHighScores();
        while (HighScoresManager.highScores.getLast().getScore() < arg0) {
            HighScoresManager.highScores.getLast().setScore(arg0);
            HighScoresManager.saveHighScores();
            HighScoresManager.readHighScores();
        }
    }

    @When("We try to save score {int}")
    public void weTryToSaveScore(int arg0) {
        HighScoresManager.saveNewScore(
            new ScoreSerialized(
                arg0,
                "testSave",
                Date.from(Instant.now())
            )
        );
    }

    @Then("The high scores are unchanged")
    public void theHighScoresAreUnchanged() {
        HighScoresManager.readHighScores();
        originalHighScores.forEach(score ->
        {
            assertTrue(HighScoresManager.highScores.contains(score));
        });
    }


    @Given("The high scores list contains exactly these 10 scores: {string}")
    public void theHighScoresListContainsExactlyTheseScores(String scoresString) {

        HighScoresManager.clearHighScores();

        List<Integer> scores = Arrays.stream(scoresString.split(","))
            .map(String::trim)
            .map(Integer::parseInt)
            .toList();

        for (int score : scores) {
            HighScoresManager.highScores.add(
                new ScoreSerialized(score, "test"+scores.indexOf(score), new Date())
            );
        }

        HighScoresManager.saveHighScores();
        HighScoresManager.readHighScores();
        originalHighScores = HighScoresManager.highScores;
    }


    @Then("The high scores list still has {int} scores")
    public void theHighScoreListStillHasScores(Integer expectedSize) {

        HighScoresManager.readHighScores();

        assertEquals(expectedSize, HighScoresManager.highScores.size());
    }


    @Then("The new lowest score is {int}")
    public void theNewLowestScoreIs(Integer expectedScore) {

        HighScoresManager.readHighScores();

        int lowest = HighScoresManager.highScores
            .get(HighScoresManager.highScores.size() - 1)
            .getScore();

        assertEquals(expectedScore, lowest);
    }
}
