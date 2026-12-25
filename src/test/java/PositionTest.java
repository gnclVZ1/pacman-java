import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testEquals() {
        // Testando se duas instâncias de Position com as mesmas coordenadas são iguais
        Position p1 = new Position(2, 3);
        Position p2 = new Position(2, 3);
        assertEquals(p1, p2, "Positions with the same coordinates should be equal.");

        // Testando se duas instâncias de Position com coordenadas diferentes não são iguais
        Position p3 = new Position(3, 4);
        assertNotEquals(p1, p3, "Positions with different coordinates should not be equal.");

        // Testando se uma instância de Position não é igual a um objeto de outra classe
        String str = "Not a Position";
        assertNotEquals(p1, str, "Position should not be equal to an object of a different class.");
    }

    @Test
    void testHashCode() {
        // Testando se o hashCode é consistente com o método equals
        Position p1 = new Position(2, 3);
        Position p2 = new Position(2, 3);
        Position p3 = new Position(3, 4);

        // Posições iguais devem ter o mesmo hashCode
        assertEquals(p1.hashCode(), p2.hashCode(), "Positions with the same coordinates should have the same hashCode.");

        // Posições diferentes devem ter hashCode diferentes
        assertNotEquals(p1.hashCode(), p3.hashCode(), "Positions with different coordinates should have different hashCodes.");
    }

    @Test
    void testToString() {
        // Testando se o método toString retorna a representação esperada
        Position p1 = new Position(2, 3);
        assertEquals("(2, 3)", p1.toString(), "toString should return the correct string representation.");
    }

    @Test
    void testSettersAndGetters() {
        // Testando os getters e setters
        Position p = new Position(0, 0);

        // Teste do getter
        assertEquals(0, p.getX(), "The X coordinate should be 0 initially.");
        assertEquals(0, p.getY(), "The Y coordinate should be 0 initially.");

        // Teste do setter
        p.setX(5);
        p.setY(10);

        // Verificando se os valores foram atualizados corretamente
        assertEquals(5, p.getX(), "The X coordinate should be updated to 5.");
        assertEquals(10, p.getY(), "The Y coordinate should be updated to 10.");
    }
}
