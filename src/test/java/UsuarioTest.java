import org.example.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    public void testCadastrarUsuarioValido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("João Silva", 25, "teste@teste.com");
        Assertions.assertTrue(resultado);
        Assertions.assertEquals("João Silva", usuario.getNome());
        Assertions.assertEquals(25, usuario.getIdade());
        Assertions.assertEquals("teste@teste.com", usuario.getEmail());
    }

    @Test
    public void testCadastrarUsuarioNomeInvalido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("", 25, "teste@teste.com");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuarioNomeNulo() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.cadastrar(null, 25, "teste@teste.com"));
    }

    @Test
    public void testCadastrarUsuarioIdadeInvalida() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("João", 17, "teste@teste.com");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuarioIdadeIgual18() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("João", 18, "teste@teste.com");
        Assertions.assertTrue(resultado); // AGORA TEM QUE SER TRUE
    }

    @Test
    public void testCadastrarUsuarioEmailInvalido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("João", 25, "emailinvalido");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void validarEmailValido() {
        Usuario usuario = new Usuario();
        Assertions.assertTrue(usuario.validarEmail("teste@teste.com.br"));
    }

    @Test
    public void validarEmailInvalido() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.validarEmail(null));
        Assertions.assertFalse(usuario.validarEmail("emailinvalido"));
        Assertions.assertFalse(usuario.validarEmail("@com"));
        Assertions.assertFalse(usuario.validarEmail(".com"));
    }

    @Test
    public void validarEmailSemPontoDepois() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.validarEmail("teste@dominio")); // falta o "."
    }
}
