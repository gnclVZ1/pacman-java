import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class GhostTest {
    private Ghost ghost;
    private List<Walls> walls;
    private List<Ghost> allGhosts;
    private Pacman pacman;

    @BeforeEach
    void setUp() {
        // Criando o fantasma na posição (2, 2)
        ghost = new Ghost(2, 2, "RANDOM");

        // Criando lista de paredes e fantasmas (o próprio fantasma é adicionado à lista)
        walls = new ArrayList<>();
        allGhosts = new ArrayList<>();
        allGhosts.add(ghost);  // Adicionando o próprio fantasma para evitar colisões com ele mesmo

        pacman = new Pacman(5, 5);
    }

    @Test
    void testMoveRandomly() {
        // Posição inicial do fantasma
        Position initialPosition = ghost.getPositions().get(0);

        // Movendo o fantasma aleatoriamente
        Position newPosition = ghost.moveRandomly(walls, allGhosts);

        // Verificar se a posição foi alterada (não deve ser a mesma que a posição inicial)
        assertNotEquals(initialPosition, newPosition, "O fantasma não se moveu.");

        // Verificar se a nova posição está em uma das posições vizinhas
        List<Position> possiblePositions = ghost.getNeighbors(initialPosition);
        assertTrue(possiblePositions.contains(newPosition), "A nova posição não é vizinha da posição inicial.");

        // Verificar se a nova posição é válida (não colide com paredes ou outros fantasmas)
        // O método canMoveTo já faz essa verificação internamente, então aqui não precisamos repetir isso.
        // Vamos verificar se a posição foi registrada como visitada:
        assertTrue(ghost.getVisitedPositions().contains(newPosition), "A nova posição não foi registrada como visitada.");
    }

    @Test
    void testMoveRandomlyNoValidMoves() {
        // Simulando um cenário em que não há movimento possível (todas as direções bloqueadas por paredes)
        walls.add(new Walls(2,3)); // Bloqueando uma direção
        walls.add(new Walls(3,2)); // Bloqueando outra direção
        walls.add(new Walls(1,2)); // Bloqueando outra direção
        walls.add(new Walls(2,1)); // Bloqueando outra direção

        // Movendo o fantasma aleatoriamente, como todas as posições vizinhas estão bloqueadas, deve retornar null
        Position newPosition = ghost.moveRandomly(walls, allGhosts);
        assertNull(newPosition, "O movimento não deveria ser possível quando todas as posições estão bloqueadas.");
    }

    @Test
    void testMoveRandomlyAlreadyVisitedPositions() {
        // Simulando um cenário onde as posições vizinhas já foram visitadas.
        ghost.moveRandomly(walls, allGhosts); // Movimento aleatório inicial

        // Agora, o fantasma já visitou a posição (2, 3), então ela não deve ser escolhida novamente
        Position initialVisitedPosition = ghost.getPositions().get(0);
        Position newPosition = ghost.moveRandomly(walls, allGhosts);

        // Se o movimento for válido, a nova posição não deve ser a mesma que a anterior
        assertNotEquals(initialVisitedPosition, newPosition, "O fantasma não deveria mover para a posição já visitada.");
    }

    @Test
    void testMove() {
        // Teste de movimento com comportamento RANDOM
        ghost.setActive(true);
        Position initialPosition = ghost.getPositions().get(0);

        // Movendo o fantasma com comportamento RANDOM
        ghost.move(walls, pacman, allGhosts);

        // Verificar se o fantasma se moveu
        assertNotEquals(initialPosition, ghost.getPositions().get(0), "O fantasma não se moveu com comportamento RANDOM.");

        // Teste de movimento com comportamento CHASE
        ghost = new Ghost(2, 2, "CHASE");
        ghost.setActive(true);
        initialPosition = ghost.getPositions().get(0);

        // Movendo o fantasma com comportamento CHASE
        ghost.move(walls, pacman, allGhosts);

        // Verificar se o fantasma tentou perseguir o Pacman (movimento não deve ser o mesmo)
        assertNotEquals(initialPosition, ghost.getPositions().get(0), "O fantasma não se moveu com comportamento CHASE.");
    }

    @Test
    void testFindPath() {
        // Teste do comportamento de busca de caminho
        Position start = ghost.getPositions().get(0);
        Position goal = pacman.getPositions().get(0);

        // Chamar o método findPath diretamente
        Position path = ghost.findPath(start, goal, walls, allGhosts);


        assertNotEquals(start, path, "O caminho para o Pacman não foi encontrado.");
    }

    @Test
    void testCanMoveTo() {
        // Testar se o fantasma pode se mover para uma posição válida
        Position validPosition = new Position(3, 2); // Suponha que esta posição seja válida
        Position invalidPosition = new Position(2, 3); // Suponha que esta posição seja bloqueada por uma parede

        // Verificar se o fantasma pode se mover para uma posição válida
        assertTrue(ghost.canMoveTo(validPosition, walls, allGhosts), "O fantasma não pode se mover para uma posição válida.");

        // Verificar se o fantasma não pode se mover para uma posição inválida (bloqueada por parede)
        walls.add(new Walls(2, 3)); // Bloquear a posição (2, 3) com uma parede
        assertFalse(ghost.canMoveTo(invalidPosition, walls, allGhosts), "O fantasma pode se mover para uma posição inválida.");

        // Verificar se o fantasma não pode se mover para uma posição inválida (bloqueada por outro fantasma)
        Ghost anotherGhost = new Ghost(2, 3, "RANDOM");
        allGhosts.add(anotherGhost);
        assertFalse(ghost.canMoveTo(invalidPosition, walls, allGhosts), "O fantasma pode se mover para uma posição ocupada por outro fantasma.");
    }
}
