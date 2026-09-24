package academy.fiveletters.mandatory.mr3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.support.CliRunner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: меню и режим автопроверки. */
@DisplayName("MR3. Меню и детерминированный режим")
class MenuTest {

    @Test
    @DisplayName("Некорректный пункт меню не роняет программу")
    void invalidMenuChoiceDoesNotCrash() {
        var result = CliRunner.runWithInput("3\n2\n");
        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("Неизвестный пункт меню"));
        assertTrue(
                result.stdout().lastIndexOf("Меню:") > result.stdout().indexOf("Неизвестный пункт меню"),
                "Menu should be displayed again after an invalid choice");
    }

    @Test
    @DisplayName("Можно сыграть несколько партий подряд без перезапуска")
    void severalGamesInARow() {
        var result = CliRunner.runWithInput("1\nущерб\n1\nущерб\n2", "--seed", "1");

        assertEquals(0, result.exitCode());

        long victories = result.stdout()
                .lines()
                .filter(line -> line.startsWith("Победа!"))
                .count();

        assertEquals(2, victories);

        long menuOccurrences =
                result.stdout().lines().filter(line -> line.equals("Меню:")).count();

        assertEquals(3, menuOccurrences);
    }

    @Test
    @DisplayName("Детерминированный режим даёт предсказуемый вывод для автопроверки")
    void deterministicModeProducesPredictableOutput() {
        var result1 = CliRunner.runWithInput("1\nущерб\n2", "--seed", "1");

        var result2 = CliRunner.runWithInput("1\nущерб\n2", "--seed", "1");

        assertEquals(0, result1.exitCode());
        assertEquals(0, result2.exitCode());

        assertEquals(result1.stdout(), result2.stdout());

        assertTrue(result1.stdout().lines().anyMatch(line -> line.equals("✅✅✅✅✅ ущерб")));
    }
}
