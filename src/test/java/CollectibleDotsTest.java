import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;

public class CollectibleDotsTest {

    @Mock
    private TextGraphics mockGraphics;

    @Mock
    private Pacman mockPacman;

    @Mock
    private Walls mockWall;  // Mock da parede

    @Mock
    private CollectibleItems mockDot;  // Mock do CollectibleItems

    private CollectibleDots collectibleDots;
    private List<Walls> walls;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Criação de uma posição para o mock de Walls
        Position mockWallPosition = new Position(2, 2);  // Exemplo de posição de uma parede
        when(mockWall.getPosition()).thenReturn(mockWallPosition);  // Faz o mock de getPosition() retornar uma posição válida

        // Inicializando a lista de paredes
        walls = new ArrayList<>();
        walls.add(mockWall);  // Adicionando a parede mockada à lista

        // Criando a instância da classe CollectibleDots
        collectibleDots = new CollectibleDots(10, 10, walls);  // Definindo uma área de 10x10

        // Adicionando um ponto colecionável à lista de pontos
        collectibleDots.addDot(mockDot);  // Aqui, adicionamos o mock de CollectibleItems
    }

    @Test
    public void testCollectibleDotsInitialization() {
        // Testa a inicialização dos pontos colecionáveis
        assertNotNull(collectibleDots, "O objeto CollectibleDots não pode ser nulo");
        assertFalse(collectibleDots.allDotsCollected(), "Não deve ter todos os pontos coletados no início");
    }

    @Test
    public void testDrawDots() {
        // Testa se o método drawDots chama o método de draw em cada dot.
        collectibleDots.drawDots(mockGraphics);

        // Verifica se o método draw foi chamado para cada ponto (dot).
        verify(mockDot).draw(mockGraphics);  // Agora verificamos o mock de CollectibleItems
    }

    @Test
    public void testCheckForCollection() {
        // Mockando a posição do Pacman
        Position pacmanPosition = new Position(5, 5);
        List<Position> pacmanPositions = new ArrayList<>();
        pacmanPositions.add(pacmanPosition);
        when(mockPacman.getPositions()).thenReturn(pacmanPositions);

        // Criando um ponto colecionável real
        CollectibleItems dot = new CollectibleItems(5, 5); // Posição válida
        collectibleDots.addDot(dot);  // Adiciona o ponto à lista de dots

        // Testando a coleta do ponto
        boolean collected = collectibleDots.checkForCollection(mockPacman);

        // Verifica se o ponto foi coletado
        assertTrue(collected, "O ponto deveria ter sido coletado");
    }


    @Test
    public void testAllDotsCollected() {
        CollectibleDots collectibleDots = new CollectibleDots(10, 10, new ArrayList<>());

        // Pacman a ocupar o mapa todo, para apanhar todos os pontos de uma vez
        List<Position> allPositions = new ArrayList<>();
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                allPositions.add(new Position(x, y));
            }
        }
        when(mockPacman.getPositions()).thenReturn(allPositions);

        assertFalse(collectibleDots.allDotsCollected());
        collectibleDots.checkForCollection(mockPacman);
        assertTrue(collectibleDots.allDotsCollected());
    }




}
