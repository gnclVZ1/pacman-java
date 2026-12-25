import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.*;

public class Ghost extends MultiPositionElement {
    private Random random;
    private String behavior;
    private boolean active;
    private Deque<Position> positionHistory;
    private Set<Position> visitedPositions;
    private static final int HISTORY_SIZE = 10;

    public Ghost(int x, int y, String behavior) {
        super(Arrays.asList(
                new Position(x, y),
                new Position(x + 1, y),
                new Position(x, y + 1),
                new Position(x + 1, y + 1)
        ));
        this.random = new Random();
        this.behavior = behavior;
        this.active = false;
        this.positionHistory = new LinkedList<>();
        this.visitedPositions = new HashSet<>();
    }

    @Override
    public void draw(TextGraphics graphics) {
        for (Position position : getPositions()) {
            graphics.setCharacter(position.getX(), position.getY(), new TextCharacter('⚫', TextColor.Factory.fromString("#DA70D6"), TextColor.ANSI.DEFAULT));
        }
    }

    public void move(List<Walls> walls, Pacman pacman, List<Ghost> allGhosts) {
        if (!active) return;

        Position current = getPositions().get(0);
        Position target = pacman.getPositions().get(0);

        Position nextStep;
        if (behavior.equals("CHASE")) {
            nextStep = findPath(current, target, walls, allGhosts);
        } else {
            nextStep = moveRandomly(walls, allGhosts);
        }

        if (nextStep != null) {
            applyNewPosition(current, nextStep);
            updatePositionHistory(nextStep);
        } else {
            updatePositionHistory(current);
        }
    }

    private void applyNewPosition(Position current, Position newPosition) {
        int offsetX = newPosition.getX() - current.getX();
        int offsetY = newPosition.getY() - current.getY();

        List<Position> newPositions = new ArrayList<>();
        for (Position position : getPositions()) {
            newPositions.add(new Position(position.getX() + offsetX, position.getY() + offsetY));
        }
        setPositions(newPositions);
    }

    public Position moveRandomly(List<Walls> walls, List<Ghost> allGhosts) {
        List<Position> possiblePositions = getNeighbors(getPositions().get(0));
        Collections.shuffle(possiblePositions);

        for (Position pos : possiblePositions) {
            if (canMoveTo(pos, walls, allGhosts) && !visitedPositions.contains(pos)) {
                visitedPositions.add(pos);
                return pos;
            }
        }

        return null;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return this.active;
    }

    public void setPositions(List<Position> positions) {
        super.setPositions(positions);
    }

    public Position findPath(Position start, Position goal, List<Walls> walls, List<Ghost> allGhosts) {
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingInt(Node::getF));
        Set<Position> closedList = new HashSet<>();
        List<Edge> pathEdges = new ArrayList<>();
        List<Position> visited = new ArrayList<>();
        int iterationLimit = 1000; // Limite de iterações para evitar ciclos infinitos
        int iterations = 0;

        openList.add(new Node(start, heuristic(start, goal)));

        while (!openList.isEmpty()) {
            if (iterations++ > iterationLimit) {
                break; // Sai do loop se o limite de iterações for atingido
            }

            Node currentNode = openList.poll();
            Position current = currentNode.position;

            if (current.equals(goal)) {
                return reconstructPathWithoutMap(pathEdges, start, current);
            }

            closedList.add(current);

            for (Position neighbor : getNeighbors(current)) {
                if (closedList.contains(neighbor) || visitedPositions.contains(neighbor) || !canMoveTo(neighbor, walls, allGhosts)) {
                    continue;
                }

                if (!visited.contains(neighbor)) {
                    pathEdges.add(new Edge(current, neighbor));
                    visited.add(neighbor);
                    int tentativeGScore = heuristic(start, neighbor);
                    int fScore = tentativeGScore + heuristic(neighbor, goal);
                    openList.add(new Node(neighbor, fScore));
                }
            }
        }

        return start; // Retorna a posição inicial se não encontrar um caminho
    }

    private Position reconstructPathWithoutMap(List<Edge> pathEdges, Position start, Position goal) {
        Position path = goal;
        List<Position> reversePath = new ArrayList<>();

        while (!path.equals(start)) {
            reversePath.add(0, path);
            boolean found = false;

            for (Edge edge : pathEdges) {
                if (edge.to.equals(path)) {
                    path = edge.from;
                    found = true;
                    break;
                }
            }

            if (!found) {
                break;
            }
        }

        if (!reversePath.isEmpty()) {
            return reversePath.get(0);
        }

        return start;
    }

    public List<Position> getNeighbors(Position position) {
        List<Position> neighbors = new ArrayList<>();
        neighbors.add(new Position(position.getX() + 1, position.getY()));
        neighbors.add(new Position(position.getX() - 1, position.getY()));
        neighbors.add(new Position(position.getX(), position.getY() + 1));
        neighbors.add(new Position(position.getX(), position.getY() - 1));
        return neighbors;
    }

    public boolean canMoveTo(Position newPosition, List<Walls> walls, List<Ghost> allGhosts) {
        // Calcula o deslocamento baseado na nova posição
        int offsetX = newPosition.getX() - getPositions().get(0).getX();
        int offsetY = newPosition.getY() - getPositions().get(0).getY();

        // Verifica a colisão para todas as posições do fantasma
        for (Position position : getPositions()) {
            Position newGhostPosition = new Position(position.getX() + offsetX, position.getY() + offsetY);

            // Verificando se a nova posição do fantasma colide com uma parede
            for (Walls wall : walls) {
                if (newGhostPosition.equals(wall.getPosition())) {
                    return false;
                }
            }

            // Verificando se a nova posição colide com outro fantasma
            for (Ghost ghost : allGhosts) {
                if (ghost != this) {
                    for (Position ghostPosition : ghost.getPositions()) {
                        if (newGhostPosition.equals(ghostPosition)) {
                            return false;
                        }
                    }
                }
            }

            // Verificando se a nova posição está fora do limite (posição negativa)
            if (newGhostPosition.getX() < 0 || newGhostPosition.getY() < 0) {
                return false;
            }
        }

        return true;
    }


    private int heuristic(Position a, Position b) {
        int baseHeuristic = Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
        if (positionHistory.contains(a)) {
            baseHeuristic += 20;
        }
        return baseHeuristic;
    }

    private void updatePositionHistory(Position newPosition) {
        if (positionHistory.size() >= HISTORY_SIZE) {
            positionHistory.removeFirst();
        }
        positionHistory.addLast(newPosition);
    }

    private static class Node {
        Position position;
        int f;

        Node(Position position, int f) {
            this.position = position;
            this.f = f;
        }

        public int getF() {
            return f;
        }
    }

    private static class Edge {
        Position from;
        Position to;

        Edge(Position from, Position to) {
            this.from = from;
            this.to = to;
        }
    }

    public Deque<Position> getPositionHistory() {
        return positionHistory;
    }

    public String getBehavior(){
        return behavior;
    }

    public Set<Position> getVisitedPositions(){
        return visitedPositions;
    }
}
