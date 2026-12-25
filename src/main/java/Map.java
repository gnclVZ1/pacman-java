import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.util.*;


public class Map {
    private int width;
    private int height;
    private Pacman pacman;
    private List<Ghost> ghosts;
    private List<Walls> walls;
    private List<Items> items;
    private List<SpecialItems> specialItems;
    private String direction = "RIGHT";
    private List<Timer> ghostTimers;
    private Game game;
    private int ghostMoveCounter = 0;
    private CollectibleDots collectibleDots;

    public Map(int w, int h, Game game) { // Adiciona o parâmetro Game ao construtor
        this.width = w;
        this.height = h;
        this.game = game; // Inicializa a referência ao objeto Game
        this.pacman = new Pacman(width/2, height/2-1);
        this.walls = createWalls();
        this.items = createItems();
        this.specialItems = createSpecialItems();
        this.ghosts = createGhosts();
        this.collectibleDots = new CollectibleDots(width, height, walls);
        this.ghostTimers = new ArrayList<>();
        startGhostTimers();
    }

    private void startGhostTimers() {
        int[] delays = {5000, 10000, 20000, 30000};
        for(int i = 0; i<ghosts.size(); i++){
            Timer timer = new Timer();
            Ghost ghost = ghosts.get(i);
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    ghost.setActive(true);
                }
            }, delays[i]);
            ghostTimers.add(timer);
        }
    }

    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');

        for (Walls wall : walls) {
            wall.draw(graphics);
        }
        collectibleDots.drawDots(graphics);

        for (Items item : items) {
            item.draw(graphics);
        }

        for (SpecialItems specialItem : specialItems) {
            specialItem.draw(graphics);
        }

        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));

        graphics.enableModifiers(SGR.BOLD);

        pacman.draw(graphics);
        //graphics.putString(new TerminalPosition(pacman.getPosition().getX(), pacman.getPosition().getY()), "P");

        for (Ghost ghost : ghosts) {
            ghost.draw(graphics);
        }
        graphics.setForegroundColor(TextColor.Factory.fromString("#f1af09"));
        graphics.putString(1, 0, "SCORE: " + pacman.getScore());
        String hearts = "LIVES: ";
        for (int i = 0; i < pacman.getLives(); i++) {
            hearts += "\u2665 ";  }
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF0000"));
        graphics.putString(1, height - 1, hearts);

    }

    public List<Walls> createWalls() {
        List<Walls> walls = new ArrayList<>();



        //Columns
        for (int c = 0; c < width; c++) {

            //Paredes A volta do mapa
            walls.add(new Walls(c, 0));
            walls.add(new Walls(c, height - 1));




            // Paredes do meio na vertical a fazer caminho
            if (c==6 || c==9 || c==19 || c==22 || c==width-6-1 || c==width-9-1 || c==width-19-1 || c==width-22-1){
                if(c==19|| c==22 || c==width-19-1 || c==width-22-1){
                    for (int r=height/2-13; r<=height/2+13; r++){
                        if(!(r==height/2 || r== height/2-1)) {
                            walls.add(new Walls(c, r));
                        }
                    }
                }
                else {
                    for (int r = height / 2 - 10; r <= height / 2 + 10; r++) {
                        if (!(r == height / 2 || r == height / 2 - 1)) {
                            walls.add(new Walls(c, r));
                        }
                    }
                }
            }

            if(c>=12 && c<=16 || c<=width-1-12 && c>=width-1-16){
                for (int i=height/2-7; i<=height/2+6; i++){
                    if (i>=height/2-4 && i<=height/2+3){
                        continue;
                    }
                    else {
                        walls.add(new Walls(c, i));
                    }
                }
                //walls.add(new Walls(c, height/2-7));


            }

            if (c==12 || c==16 || c==width-1-12 || c==width-1-16){
                for (int i = height/2-13; i<= height/2+13; i++){
                    if(i>=height/2-9 && i<=height/2+8){
                        continue;
                    }
                    else {
                        walls.add(new Walls(c, i));
                    }
                }
            }

            if (c==3 || c==width-1-3){
                for (int r=height/2-13; r<=height/2+13; r++){
                    if (r==height/2-10 || r==height/2-9 || r== height/2+8 || r==height/2+9){
                        continue;
                    }
                    else if (! (r>=height/2-4 && r<=height/2+3)){
                        walls.add(new Walls(c, r));
                    }
                }
            }


            if (c>=25 && c<=width-26) {
                if (c==25 || c==width-26){
                    for (int i=height/2-13; i<height/2+13; i++){
                        boolean flag =true;

                        if (i>=height/2-4 && i<=height/2+3){
                            flag=false;
                        }

                        if (flag){
                            walls.add(new Walls(c, i));
                        }
                    }
                }
                if(c>=28 && c<=35 || c<=width-1-28 && c>=width-1-35){
                    walls.add(new Walls(c, height/2-5));
                }
                walls.add(new Walls(c, height/2-13));
                walls.add(new Walls(c, height/2+13));
            }



            if (c==width/2-1 || c==width/2+1 || c==width/2-2 || c==width/2){
                for (int i= height/2-10; i<=height/2-5; i++){
                    walls.add(new Walls(c, i));
                }
                for (int i= height/2+9; i<=height/2+10; i++){
                    walls.add(new Walls(c, i));
                }
                //walls.add(new Walls(c, height/2-5));
            }


            if (c==width/2-12 || c==width/2-8 || c==width/2+7 || c==width/2+11){
                for (int r=height/2+5; r<=height/2+10; r++) {
                    if(r!=height/2+7 && r!=height/2+8){
                        walls.add(new Walls(c, r));
                    }
                }
            }

            if(c==width/2-12 || c== width/2-5 || c==width/2+4 || c==width/2+11){
                for (int r=height/2-10; r<=height/2-5; r++){

                    walls.add(new Walls(c, r));

                }
            }

            if(c==width/2-9 || c==width/2-8 || c==width/2+7 || c==width/2+8){
                for (int r=height/2-10; r<=height/2-5; r++){
                    if(r!=height/2-8 && r!=height/2-7){
                        walls.add(new Walls(c, r));
                    }
                }
            }
        }





        //Rows
        for (int r = 0; r < height; r++) {

            //Faz as aberturas no meio
            if(r==height/2-1){
                continue;
            }
            else if (r==height/2-2 || r==height/2+1){
                for (int j=0; j<width; j++){

                    if(j>=width/2-2 && j<=width/2+1){
                        continue;
                    }
                    else if (j==6 || j==7 || j==8 || j==20 || j==21 || j==width-7-1 || j==width-8-1 || j==width-20-1 || j==width-21-1){
                        continue;
                    }
                    else {
                        walls.add(new Walls(j, r));
                    }
                }
            }
            else if(r==height/2+2 || r==height/2+3 || r==height/2+4 || r==height/2+5 ) {
                walls.add(new Walls(width / 2 - 5, r));
                walls.add(new Walls(width / 2 + 4, r));
                walls.add(new Walls(0, r));
                walls.add(new Walls(width - 1, r));
            }
            else if (r==height/2+6){
                for (int c=width/2-5; c<=width/2+4; c++){
                    walls.add(new Walls(c, r));
                }
                walls.add(new Walls(0, r));
                walls.add(new Walls(width - 1, r));
            }
            else if(r==height/2-16 || r== height/2+16){
                for (int i = 3; i<20; i++){
                    walls.add(new Walls(i, r));
                    walls.add(new Walls(width-i-1, r));
                }
            }
            if (r!=height/2) {
                walls.add(new Walls(0, r));
                walls.add(new Walls(width - 1, r));
            }
            if(r==height/2+13 || r==height/2-13){
                for (int i=6; i<=11; i++){
                    walls.add(new Walls(i, r));
                }

                for (int j = width-7; j>=width-12; j--){
                    walls.add(new Walls(j, r));
                }
            }

            if(r==height/2+4){
                for (int i=width/2-12; i<=width/2-8; i++) {
                    walls.add(new Walls(i, r));
                }
                for (int i=width/2+7; i<=width/2+11; i++){
                    walls.add(new Walls(i, r));
                }
            }

            if(r==height/2-16 || r==height/2+16){
                for (int c=width/2-16; c<=width/2+15; c++){
                    walls.add(new Walls(c, r));
                }
            }



        }

        return walls;
    }


    public List<Items> createItems() {
        return new ArrayList<>();
    }

    public List<SpecialItems> createSpecialItems() {
        List<SpecialItems> specialItems = new ArrayList<>();
        specialItems.add(new SpecialItems(5, 5, "PowerPellet"));
        specialItems.add(new SpecialItems(10, 10, "ExtraLife"));
        specialItems.add(new SpecialItems(15, 15, "SpeedBoost"));
        return specialItems;
    }

    public List<Ghost> createGhosts() {
        List<Ghost> ghosts = new ArrayList<>();
        ghosts.add(new Ghost(width/2+2, height/2+2, "CHASE"));
        ghosts.add(new Ghost(width/2-4, height/2+2, "CHASE"));
        ghosts.add(new Ghost(width/2-4, height/2+4, "CHASE"));
        ghosts.add(new Ghost(width/2+2, height/2+4, "CHASE"));

        return ghosts;
    }

    public void processKey(KeyStroke key) {
        if (key.getKeyType() == KeyType.ArrowUp) {
            movePacman("UP");
        } else if (key.getKeyType() == KeyType.ArrowDown) {
            movePacman("DOWN");
        } else if (key.getKeyType() == KeyType.ArrowLeft) {
            movePacman("LEFT");
        } else if (key.getKeyType() == KeyType.ArrowRight) {
            movePacman("RIGHT");
        }
        gameLoop();
    }

    public boolean canPacmanMove(Position position) {
        for (Walls wall : walls) {
            if (position.equals(wall.getPosition())) {
                return false;
            }
        }
        return position.getX() <= width && position.getY() <= height && position.getX() >= 0 && position.getY() >= 0;
    }

    public void movePacman(String direction) {
        List<Position> newPositions = new ArrayList<>();
        for (Position position : pacman.getPositions()) {
            Position newPosition = null;
            switch (direction) {
                case "UP":
                    newPosition = new Position(position.getX(), position.getY() - 1);
                    break;
                case "DOWN":
                    newPosition = new Position(position.getX(), position.getY() + 1);
                    break;
                case "LEFT":
                    newPosition = new Position(position.getX() - 1, position.getY());
                    break;
                case "RIGHT":
                    newPosition = new Position(position.getX() + 1, position.getY());
                    break;
            }
            if (newPosition != null && canPacmanMove(newPosition)) {
                newPositions.add(newPosition);
            } else {
                return; // If any new position is invalid, do not move Pacman
            }

        }
        pacman.setPositions(newPositions);
        collectibleDots.checkForCollection(pacman);
    }

    /*private void checkForSpecialItemCollection() {
        Iterator<SpecialItems> iterator = specialItems.iterator();
        while (iterator.hasNext()) {
            SpecialItems item = iterator.next();

            if (pacman.getPosition().equals(item.getPosition())) {
                item.applyEffect(pacman);
                iterator.remove();
                break;
            }
        }
    }*/

    public void checkForGhostCollision() {
        for (Ghost ghost : ghosts) {
            for (Position ghostPosition : ghost.getPositions()) {
                for (Position pacmanPosition : pacman.getPositions()) {
                    if (pacmanPosition.equals(ghostPosition)) {
                        pacman.loseLife();
                        if (pacman.getLives() <= 0) {
                            System.out.println("Game Over! Final Score: " + pacman.getScore());
                            game.setRunning(false); // Sinaliza para o jogo que o Pacman ficou sem vidas
                        } else {
                            System.out.println("Life lost! Remaining lives: " + pacman.getLives());
                            resetGameState(); // Reseta o estado do jogo
                        }
                        return; // Sai do método após tratar a colisão
                    }
                }
            }
        }
    }



    private boolean canMoveTo(Position newPosition, List<Walls> walls) {
        for (Walls wall : walls) {
            if (newPosition.equals(wall.getPosition())) {
                return false;
            }
        }
        return newPosition.getX() >= 0 && newPosition.getY() >= 0;
    }



    private void resetGameState() {
        pacman.setPositions(Arrays.asList(
                new Position(width / 2, height / 2 - 1),
                new Position(width / 2 + 1, height / 2 - 1),
                new Position(width / 2, height / 2),
                new Position(width / 2 + 1, height / 2)
        )); // Posição inicial

        this.ghosts = createGhosts();
        this.ghostTimers.forEach(Timer::cancel); // Cancela os timers antigos
        this.ghostTimers.clear(); // Limpa a lista de timers
        startGhostTimers(); // Reinicia os timers dos fantasmas
    }




    public void gameLoop() {
        ghostMoveCounter++;
        for (Ghost ghost : ghosts) {
            if (ghost.isActive() && ghostMoveCounter % 5 == 0) { // Move os fantasmas a cada 5 iterações
                ghost.move(walls, pacman, ghosts);
            }
        }
        checkForGhostCollision();
    }


    public Pacman getPacman() {
        return pacman;
    }

    public CollectibleDots getCollectibleDots() {
        return collectibleDots;
    }
    public List<Walls> getWalls() {
        return walls;
    }
    public List<Ghost> getGhosts() {
        return ghosts;
    }
    private int randomX() {
        return new Random().nextInt(width);
    }

    private int randomY() {
        return new Random().nextInt(height);
    }


}
