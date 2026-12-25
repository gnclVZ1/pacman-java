import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class HomeScreenTest {

    private Screen mockScreen;
    private HomeScreen homeScreen;
    private TextGraphics mockTextGraphics;

    @BeforeEach
    public void setUp() {
        mockScreen = mock(Screen.class); // Mock da tela Lanterna
        mockTextGraphics = mock(TextGraphics.class); // Mock do TextGraphics
        when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics); // Configura o Screen mockado para retornar o mockTextGraphics

        homeScreen = new HomeScreen(mockScreen); // Instância da classe HomeScreen usando o mock
    }

    @Test
    public void testShowStartGame() throws IOException {
        // Configura os inputs simulados: seta para baixo e enter
        when(mockScreen.readInput())
                .thenReturn(new KeyStroke(KeyType.ArrowDown, false, false)) // Move para "Exit"
                .thenReturn(new KeyStroke(KeyType.ArrowUp, false, false))   // Volta para "Start Game"
                .thenReturn(new KeyStroke(KeyType.Enter, false, false));   // Seleciona "Start Game"

        // Executa o método show
        homeScreen.show();

        // Verifica se a tela foi limpa e redesenhada
        verify(mockScreen, atLeastOnce()).clear();
        verify(mockScreen, atLeastOnce()).refresh();
    }

    @Test
    public void testArrowKeyNavigation() throws IOException {
        // Configura os inputs simulados: seta para cima e seta para baixo
        when(mockScreen.readInput())
                .thenReturn(new KeyStroke(KeyType.ArrowUp, false, false))   // Move para cima
                .thenReturn(new KeyStroke(KeyType.ArrowDown, false, false)) // Move para baixo
                .thenReturn(new KeyStroke(KeyType.Enter, false, false));    // Confirma a seleção

        // Executa o método show
        homeScreen.show();

        // Verifica se o método clear e refresh foi chamado pelo menos uma vez
        verify(mockScreen, atLeastOnce()).clear();
        verify(mockScreen, atLeastOnce()).refresh();

        // Verifica se o método putString foi chamado para desenhar as opções
        verify(mockTextGraphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString(), any(), any());
    }
}
