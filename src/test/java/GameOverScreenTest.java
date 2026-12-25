import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class GameOverScreenTest {

    private Screen mockScreen;
    private GameOverScreen gameOverScreen;
    private TextGraphics mockTextGraphics;

    @BeforeEach
    public void setUp() {
        mockScreen = mock(Screen.class); // Mock da tela Lanterna
        mockTextGraphics = mock(TextGraphics.class); // Mock do TextGraphics
        when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics); // Configura o Screen mockado para retornar o mockTextGraphics

        gameOverScreen = new GameOverScreen(mockScreen); // Instância da classe GameOverScreen usando o mock
    }

    @Test
    public void testShow() throws Exception {
        // Simula a execução do método show
        gameOverScreen.show();

        // Verifica se o método clear foi chamado para limpar a tela
        verify(mockScreen).clear();

        // Verifica se o método draw foi chamado, o que resulta em putString sendo invocado
        verify(mockTextGraphics).putString(35, 20, "Game Over", SGR.BOLD, SGR.REVERSE);

        // Verifica se o método refresh foi chamado para atualizar a tela
        verify(mockScreen).refresh();

        // Como o foco é apenas verificar as interações com a tela, não é necessário verificar o Thread.sleep()
    }
}
