import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.googlecode.lanterna.graphics.TextGraphics;

public class ElementTest {

    private Element element;

    @BeforeEach
    public void setUp() {
        element = new Element(5, 10) {
            @Override
            public void draw(TextGraphics graphics) {

            }
        };
    }

    @Test
    public void testConstructor() {
        Position position = element.getPosition();
        assertEquals(5, position.getX(), "A posição X deve ser 5");
        assertEquals(10, position.getY(), "A posição Y deve ser 10");
    }

    @Test
    public void testSetPosition() {
        // Modifica a posição do elemento
        Position newPosition = new Position(15, 20);
        element.setPosition(newPosition);

        // Verifica se a posição foi atualizada corretamente
        Position position = element.getPosition();
        assertEquals(15, position.getX(), "A posição X deve ser 15 após setPosition");
        assertEquals(20, position.getY(), "A posição Y deve ser 20 após setPosition");
    }

    @Test
    public void testGetPosition() {
        // Verifica se a posição retornada é a esperada
        Position position = element.getPosition();
        assertNotNull(position, "A posição não pode ser nula");
        assertEquals(5, position.getX(), "A posição X deve ser 5");
        assertEquals(10, position.getY(), "A posição Y deve ser 10");
    }

    @Test
    public void testDraw() {
        // Simula o comportamento do método draw. Não podemos testar visualmente,
        // mas podemos verificar se o método não lança exceções.
        TextGraphics graphics = org.mockito.Mockito.mock(TextGraphics.class);

        try {
            element.draw(graphics);
        } catch (Exception e) {
            fail("O método draw não deveria lançar exceções");
        }
    }
}
