import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Iterator;

public class CollectibleDots {
    private final List<CollectibleItems> dots;
    private final Random random;

    public CollectibleDots(int width, int height, List<Walls> walls) {
        dots = new ArrayList<>();
        random = new Random();

        // Calcula a área total utilizável (excluindo as bordas)
        int totalUsableArea = (width - 2) * (height - 2); // Exclui as bordas

        int numberOfDots = (int) (totalUsableArea * 0.30);

        // Gera pontos dentro de 30% da área utilizável
        while (dots.size() < numberOfDots) {
            int x = random.nextInt(width - 2) + 1; // Evita as bordas
            int y = random.nextInt(height - 2) + 1; // Evita as bordas

            Position potentialPosition = new Position(x, y);
            boolean isWall = false;
            boolean isOccupied = false;

            // Verifica se a posição é uma parede
            for (Walls wall : walls) {
                if (wall.getPosition().equals(potentialPosition)) {
                    isWall = true;
                    break;
                }
            }

            // Verifica se o ponto já está colocado na posição potencial
            for (CollectibleItems dot : dots) {
                if (dot.getPosition().equals(potentialPosition)) {
                    isOccupied = true;
                    break;
                }
            }

            // Se a posição for válida (não for uma parede ou ocupada), adiciona o ponto
            if (!isWall && !isOccupied) {
                dots.add(new CollectibleItems(x, y));
            }
        }
    }

    public void addDot(CollectibleItems dot) {
        dots.add(dot);
    }

    public void drawDots(TextGraphics graphics) {

        for (CollectibleItems dot : dots) {

            dot.draw(graphics);
        }
    }


    public boolean checkForCollection(Pacman pacman) {
        List<Position> pacmanPositions = pacman.getPositions();
        boolean collected = dots.removeIf(dot -> pacmanPositions.contains(dot.getPosition()));
        if (collected) {
            pacman.addScore(10);
        }
        return collected;
    }


    public boolean allDotsCollected() {
        return dots.isEmpty();
    }

    /*public boolean checkForCollection(Pacman pacman) {
        boolean collected = dots.removeIf(dot -> dot.getPosition().equals(pacman.getPosition()));
        if (collected) {
            pacman.addScore(10);
        }
        return collected;
    }*/
}
