import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

public class PacmanTest {
    private Pacman pacman;

    @BeforeEach
    public void setUp() {
        pacman = new Pacman(20, 20);
    }

    @Test
    public void testInitialPosition() {
        Assertions.assertEquals(20, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(20, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testSetPosition() {
        pacman.setPosition(Arrays.asList(
                new Position(10, 10),
                new Position(11, 10),
                new Position(10, 11),
                new Position(11, 11)
        ));
        Assertions.assertEquals(10, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(10, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testSetPositionWithEmptyList() {
        pacman.setPosition(Collections.emptyList());
        Assertions.assertTrue(pacman.getPositions().isEmpty());
    }

    @Test
    public void testSetPositionWithNull() {
        pacman.setPosition(null);
        // Verificar se as posições do Pacman permanecem inalteradas.
        Assertions.assertNotNull(pacman.getPositions());
        Assertions.assertEquals(4, pacman.getPositions().size());
    }

    @Test
    public void testMoveRight() {
        pacman.moveRight();
        Assertions.assertEquals(21, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(20, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testMoveLeft() {
        pacman.moveLeft();
        Assertions.assertEquals(19, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(20, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testMoveUp() {
        pacman.moveUp();
        Assertions.assertEquals(20, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(19, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testMoveDown() {
        pacman.moveDown();
        Assertions.assertEquals(20, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(21, pacman.getPositions().get(0).getY());
    }

    @Test
    public void testGhostImmunity() {
        pacman.setGhostImmunity(true);
        Assertions.assertTrue(pacman.isGhostImmune());
        pacman.setGhostImmunity(false);
        Assertions.assertFalse(pacman.isGhostImmune());
    }

    @Test
    public void testLives() {
        Assertions.assertEquals(3, pacman.getLives());
        pacman.addLife();
        Assertions.assertEquals(4, pacman.getLives());
        pacman.loseLife();
        Assertions.assertEquals(3, pacman.getLives());
    }

    @Test
    public void testLoseLifeBelowZero() {
        pacman.loseLife();
        pacman.loseLife();
        pacman.loseLife();
        pacman.loseLife(); // Pode ficar negativo
        Assertions.assertEquals(-1, pacman.getLives());
    }

    @Test
    public void testSpeed() {
        Assertions.assertEquals(1, pacman.getSpeed());
        pacman.setSpeed(2);
        Assertions.assertEquals(2, pacman.getSpeed());
        pacman.setSpeed(-1); // Velocidade negativa permitida
        Assertions.assertEquals(-1, pacman.getSpeed());
    }

    @Test
    public void testScore() {
        Assertions.assertEquals(0, pacman.getScore());
        pacman.addScore(10);
        Assertions.assertEquals(10, pacman.getScore());
        pacman.addScore(-5); // Pontuação negativa permitida
        Assertions.assertEquals(5, pacman.getScore());
    }

    @Test
    public void testDraw() {
        // Mock ou verificação visual aqui se necessário
        Assertions.assertDoesNotThrow(() -> pacman.draw(null));
    }

    @Test
    public void testAddHighScore() {
        pacman.addScore(Integer.MAX_VALUE);
        Assertions.assertEquals(Integer.MAX_VALUE, pacman.getScore());
    }

    @Test
    public void testAddLifeMultipleTimes() {
        pacman.addLife();
        pacman.addLife();
        pacman.addLife();
        Assertions.assertEquals(6, pacman.getLives());
    }


    @Test
    public void testMoveRightAffectsAllPositions() {
        pacman.moveRight();
        Assertions.assertEquals(21, pacman.getPositions().get(0).getX());
        Assertions.assertEquals(22, pacman.getPositions().get(1).getX());
        Assertions.assertEquals(21, pacman.getPositions().get(2).getX());
        Assertions.assertEquals(22, pacman.getPositions().get(3).getX());
    }
}
