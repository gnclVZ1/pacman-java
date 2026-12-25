import java.util.Objects;

public class Position {
    private int x;
    private int y;

    // Construtor
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters e Setters
    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    // Sobrescreve o método equals para comparar corretamente as instâncias de Position
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Verifica se é a mesma instância
        if (o == null || getClass() != o.getClass()) return false; // Verifica se é da mesma classe

        Position position = (Position) o;
        return x == position.x && y == position.y; // Compara os valores de x e y
    }

    // Sobrescreve o método hashCode para garantir consistência com o equals
    @Override
    public int hashCode() {
        return Objects.hash(x, y); // Gera um hash baseado nos valores de x e y
    }

    // Sobrescreve o método toString para facilitar a visualização da posição
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
