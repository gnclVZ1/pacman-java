import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class GameWinScreenTest {

    private Screen mockScreen;
    private GameWinScreen gameWinScreen;
    private TextGraphics mockTextGraphics;

    @BeforeEach
    public void setUp() {
        mockScreen = mock(Screen.class); // Mock da tela Lanterna
        mockTextGraphics = mock(TextGraphics.class); // Mock do TextGraphics
        when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics); // Configura o Screen mockado para retornar o mockTextGraphics

        gameWinScreen = new GameWinScreen(mockScreen); // Instância da classe GameWinScreen usando o mock
    }

    @Test
    public void testShow() throws Exception {
        // Simula a execução do método show
        gameWinScreen.show();

        // Verifica se o método clear foi chamado para limpar a tela
        verify(mockScreen).clear();

        // Verifica se o método draw foi chamado, o que resulta em putString sendo invocado
        verify(mockTextGraphics).putString(35, 20, "You Win!", SGR.BOLD, SGR.REVERSE);

        // Verifica se o método refresh foi chamado para atualizar a tela
        verify(mockScreen).refresh();

        // Como queremos evitar que o tempo de espera de 5 segundos afete o teste, não verificamos sleep() diretamente
        // O foco é apenas verificar as interações com o Screen e TextGraphics
    }
}
