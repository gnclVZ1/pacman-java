import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.googlecode.lanterna.graphics.TextGraphics;

public class ItemsTest {

    private Items item;

    @BeforeEach
    public void setUp() {
        // Criamos uma instância anônima de Items com a posição (5, 10)
        item = new Items(5, 10) {
            @Override
            public void draw(TextGraphics graphics) {
                // Implementação mínima do método draw para evitar exceções
            }
        };
    }

    @Test
    public void testConstructor() {
        // Verifica se o construtor cria o item com a posição correta
        Position position = item.getPosition();
        assertNotNull(position, "A posição não pode ser nula");
        assertEquals(5, position.getX(), "A posição X deve ser 5");
        assertEquals(10, position.getY(), "A posição Y deve ser 10");
    }

    @Test
    public void testSetPosition() {
        // Modifica a posição do item
        Position newPosition = new Position(15, 20);
        item.setPosition(newPosition);

        // Verifica se a posição foi atualizada corretamente
        Position position = item.getPosition();
        assertEquals(15, position.getX(), "A posição X deve ser 15 após setPosition");
        assertEquals(20, position.getY(), "A posição Y deve ser 20 após setPosition");
    }

    @Test
    public void testGetPosition() {
        // Verifica se a posição retornada é a esperada
        Position position = item.getPosition();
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
            item.draw(graphics);
        } catch (Exception e) {
            fail("O método draw não deveria lançar exceções");
        }
    }
}
