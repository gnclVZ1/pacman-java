import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.Mockito.*;

public class MapTest {

    private Game mockGame;
    private Map map;
    private TextGraphics mockGraphics;

    @BeforeEach
    public void setUp() {
        // Mock do Game
        mockGame = mock(Game.class);
        // Inicializa o mapa com as dimensões e o mock do Game
        map = new Map(40, 20, mockGame); // Assumindo que o mapa tem 40x20
        mockGraphics = mock(TextGraphics.class); // Mock do TextGraphics
    }

    @Test
    public void testCreateWalls() {
        // Verificar se as paredes são criadas corretamente
        List<Walls> walls = map.createWalls();

        // Verificar se o número de paredes é maior que 0
        assert(walls.size() > 0);
    }
/*
    @Test
    public void testMovePacmanUp() {
        // Inicializa a posição do Pac-Man
        Position initialPosition = map.getPacman().getPositions().get(0);

        // Pressiona a tecla para mover Pac-Man para cima (corrigido para ArrowUp)
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowUp, false, false);  // Usar ArrowUp
        map.processKey(keyStroke);

        // Verificar se a posição de Pac-Man foi alterada
        Position newPosition = map.getPacman().getPositions().get(0);
        assert(newPosition.getY() == initialPosition.getY() - 1);
    }

    @Test
    public void testMovePacmanDown() {
        // Inicializa a posição do Pac-Man
        Position initialPosition = map.getPacman().getPositions().get(0);

        // Pressiona a tecla para mover Pac-Man para baixo
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowDown, false, false);
        map.processKey(keyStroke);

        // Verificar se a posição de Pac-Man foi alterada
        Position newPosition = map.getPacman().getPositions().get(0);
        assert(newPosition.getY() == initialPosition.getY() + 1);
    }*/

    /*
    @Test
    public void testGhostMovement() {
        // Verificar o número de fantasmas no início
        List<Ghost> ghosts = map.getGhosts();
        assert(ghosts.size() > 0);

        // Verificar o estado inicial dos fantasmas
        Ghost ghost = ghosts.get(0);
        boolean initialActiveState = ghost.isActive();

        // Executa o loop do jogo (que pode alterar o estado dos fantasmas)
        map.gameLoop(); // Executa uma iteração do loop do jogo

        // Verificar se o estado do fantasma mudou após a execução do loop
        // Supondo que a ativação depende de um temporizador ou evento de jogo
        assert(ghost.isActive() != initialActiveState);
    }*/

    @Test
    public void testPacmanGhostCollision() {
        // Mock a interação do Pac-Man e dos fantasmas
        Pacman pacman = map.getPacman();
        List<Ghost> ghosts = map.getGhosts();

        // Acessa a primeira posição do fantasma
        Position ghostPosition = ghosts.get(0).getPositions().get(0); // Assume que o Ghost tem uma lista de 4 posições

        // Coloca o Pac-Man na mesma posição que um fantasma
        pacman.setPositions(List.of(new Position(ghostPosition.getX(), ghostPosition.getY())));

        // Chama o método de verificação de colisões
        map.checkForGhostCollision();

        // Verificar se o número de vidas de Pac-Man foi reduzido
        assert(pacman.getLives() < 3); // Assumindo que Pac-Man começa com 3 vidas
    }

    @Test
    public void testDrawMap() {
        // Verificar se o método draw é chamado corretamente
        map.draw(mockGraphics);

        // Verificar se o método putString foi chamado com a posição da pontuação
        verify(mockGraphics).putString(1, 0, "SCORE: " + map.getPacman().getScore());
    }

    @Test
    public void testCanPacmanMove() {
        Position validPosition = new Position(1, 1);
        Position invalidPosition = new Position(0, 0); // Supondo que a posição (0, 0) seja uma parede

        // Verificar se o Pac-Man pode mover para uma posição válida
        assert(map.canPacmanMove(validPosition));

        // Verificar se o Pac-Man não pode mover para uma posição inválida (em uma parede)
        assert(!map.canPacmanMove(invalidPosition));
    }

    @Test
    public void testCollectibleDots() {
        // Verificar se os pontos são desenhados corretamente
        map.getCollectibleDots().drawDots(mockGraphics);

        // Coloca um ponto na posição do Pac-Man (os outros são aleatórios)
        Position pacmanPosition = map.getPacman().getPositions().get(0);
        map.getCollectibleDots().addDot(new CollectibleItems(pacmanPosition.getX(), pacmanPosition.getY()));

        // Simula a coleta de um ponto
        map.getCollectibleDots().checkForCollection(map.getPacman());

        // Verificar se a pontuação do Pac-Man aumentou
        assert(map.getPacman().getScore() > 0);
    }

    @Test
    public void testSpecialItems() {
        // Verificar se os itens especiais foram criados corretamente
        List<SpecialItems> specialItems = map.createSpecialItems();
        assert(specialItems.size() > 0);

        // Simula a coleta de um item especial
        SpecialItems item = specialItems.get(0);
        item.applyEffect(map.getPacman());

        // Verificar o efeito do item (por exemplo, aumento de vidas ou velocidade)
        assert(map.getPacman().getLives() > 0); // Dependendo do item aplicado
    }
}
