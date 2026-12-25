import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.googlecode.lanterna.graphics.TextGraphics;
import java.util.Arrays;
import java.util.List;

public class MultiPositionElementTest {

    private MultiPositionElement multiPositionElement;

    @BeforeEach
    public void setUp() {
        // Criando uma instância anônima de MultiPositionElement com posições (5, 10), (15, 20)
        multiPositionElement = new MultiPositionElement(Arrays.asList(
                new Position(5, 10),
                new Position(15, 20)
        )) {
            @Override
            public void draw(TextGraphics graphics) {
                // Implementação mínima do método draw para evitar exceções
            }
        };
    }

    @Test
    public void testConstructor() {
        // Verifica se a lista de posições foi corretamente inicializada
        List<Position> positions = multiPositionElement.getPositions();
        assertNotNull(positions, "A lista de posições não pode ser nula");
        assertEquals(2, positions.size(), "A lista de posições deve ter 2 elementos");

        assertEquals(5, positions.get(0).getX(), "A posição X da primeira posição deve ser 5");
        assertEquals(10, positions.get(0).getY(), "A posição Y da primeira posição deve ser 10");

        assertEquals(15, positions.get(1).getX(), "A posição X da segunda posição deve ser 15");
        assertEquals(20, positions.get(1).getY(), "A posição Y da segunda posição deve ser 20");
    }

    @Test
    public void testSetPositions() {
        // Modifica a lista de posições do elemento
        List<Position> newPositions = Arrays.asList(
                new Position(25, 30),
                new Position(35, 40)
        );
        multiPositionElement.setPositions(newPositions);

        // Verifica se a lista de posições foi atualizada corretamente
        List<Position> positions = multiPositionElement.getPositions();
        assertEquals(2, positions.size(), "A lista de posições deve ter 2 elementos");
        assertEquals(25, positions.get(0).getX(), "A nova posição X da primeira posição deve ser 25");
        assertEquals(30, positions.get(0).getY(), "A nova posição Y da primeira posição deve ser 30");

        assertEquals(35, positions.get(1).getX(), "A nova posição X da segunda posição deve ser 35");
        assertEquals(40, positions.get(1).getY(), "A nova posição Y da segunda posição deve ser 40");
    }

    @Test
    public void testGetPositions() {
        // Verifica se o método getPositions retorna a lista correta de posições
        List<Position> positions = multiPositionElement.getPositions();
        assertNotNull(positions, "A lista de posições não pode ser nula");
        assertEquals(2, positions.size(), "A lista de posições deve ter 2 elementos");
    }

    @Test
    public void testDraw() {
        // Simula o comportamento do método draw. Não podemos testar visualmente,
        // mas podemos verificar se o método não lança exceções.
        TextGraphics graphics = org.mockito.Mockito.mock(TextGraphics.class);

        try {
            multiPositionElement.draw(graphics);
        } catch (Exception e) {
            fail("O método draw não deveria lançar exceções");
        }
    }
}
