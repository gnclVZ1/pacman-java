import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class Game {
    private com.googlecode.lanterna.screen.Screen screen;
    private Map map;
    private Pacman pacman = new Pacman(20, 20);
    private String direction = "RIGHT";
    private boolean running = true;
    private Thread inputThread; // Variável para controlar o inputThread

    public Game() {
        try {
            Font customFont = new Font("Monospaced", Font.PLAIN, 25);
            AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(customFont);

            TerminalSize terminalSize = new TerminalSize(80, 40);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
            Terminal terminal = terminalFactory.createTerminal();

            screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            // Adiciona um WindowListener para detectar quando a janela é fechada
            if (terminal instanceof com.googlecode.lanterna.terminal.swing.SwingTerminalFrame) {
                com.googlecode.lanterna.terminal.swing.SwingTerminalFrame swingTerminal = (com.googlecode.lanterna.terminal.swing.SwingTerminalFrame) terminal;
                swingTerminal.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        stopGame();  // Chama o método para parar o jogo ao fechar a janela
                    }
                });
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        HomeScreen homeScreen = new HomeScreen(screen);
        homeScreen.show();
        this.map = new Map(80, 40, this); // Passa a referência do objeto Game para o Map
        this.run();
    }

    public void draw() {
        try {
            screen.clear();
            map.draw(screen.newTextGraphics());
            screen.refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        startInputThread(); // Chama o método para iniciar o thread de input

        try {
            while (running) {
                this.draw();
                map.movePacman(direction);
                map.gameLoop();
                if (map.getCollectibleDots().allDotsCollected()) {
                    showGameWinScreen();
                    running = false;
                    break;
                }
                if (!running) {
                    showGameOverScreen();
                }
                Thread.sleep(100);
                // Verifica se o thread foi interrompido e sai do loop caso tenha sido
                if (Thread.interrupted()) {
                    break;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restaura o status de interrupção
            running = false; // Garante que o loop termine
        }
    }

    private void startInputThread() {
        // Verifica se o inputThread já está rodando e interrompe se necessário
        if (inputThread != null && inputThread.isAlive()) {
            inputThread.interrupt();
        }

        inputThread = new Thread(() -> {
            try {
                while (running) {
                    // Verifica se o thread foi interrompido
                    if (Thread.interrupted()) {
                        break; // Sai do loop de leitura de input
                    }

                    KeyStroke key = null;
                    try {
                        key = screen.readInput(); // Pode lançar IOException
                    } catch (IOException e) {
                        if (Thread.interrupted()) {
                            break; // Sai se o thread foi interrompido
                        }
                        e.printStackTrace();
                    } catch (RuntimeException e) {
                        if (e.getMessage().contains("Blocking input was interrupted")) {
                            break; // Sai se a leitura de input foi interrompida
                        }
                        e.printStackTrace();
                    }

                    if (key != null) {
                        if (key.getKeyType() == KeyType.EOF) {
                            running = false;
                            break;
                        } else {
                            processKey(key);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        inputThread.start(); // Inicia o thread de input
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    private void stopGame() {
        running = false;
        if (inputThread != null && inputThread.isAlive()) {
            inputThread.interrupt();  // Interrompe o thread de entrada
        }

        // Interrompe explicitamente a thread principal se ainda estiver rodando
        Thread.currentThread().interrupt();

        try {
            screen.stopScreen(); // Encerra a tela de terminal corretamente
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showGameOverScreen() {
        GameOverScreen gameOverScreen = new GameOverScreen(screen);
        gameOverScreen.show();
        HomeScreen homeScreen = new HomeScreen(screen);
        homeScreen.show();
        pacman = new Pacman(20, 20); // Reseta o Pacman
        map = new Map(80, 40, this); // Reseta o Mapa
        running = true; // Reinicia o loop do jogo
        this.run(); // Reinicia o jogo
    }

    private void showGameWinScreen() {
        GameWinScreen gameWinScreen = new GameWinScreen(screen);
        gameWinScreen.show();
        HomeScreen homeScreen = new HomeScreen(screen);
        homeScreen.show();
        pacman = new Pacman(20, 20); // Reset Pacman
        map = new Map(80, 40, this); // Reset Map
        running = true; // Restart the game loop
        this.run(); // Restart the game
    }

    private void processKey(KeyStroke key) {
        switch (key.getKeyType()) {
            case ArrowUp:
                direction = "UP";
                break;
            case ArrowDown:
                direction = "DOWN";
                break;
            case ArrowLeft:
                direction = "LEFT";
                break;
            case ArrowRight:
                direction = "RIGHT";
                break;
        }
    }
}