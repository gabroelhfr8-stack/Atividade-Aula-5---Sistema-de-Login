import java.util.HashMap;
import java.util.Map;

public class LoginManager {

    private static LoginManager instancia = null;
    private Map<String, Usuario> usuarios = new HashMap<>();

    private LoginManager() {
        usuarios.put("admin", new Usuario("admin", "admin123"));
        usuarios.put("joao",  new Usuario("joao",  "joao@2024"));
        usuarios.put("maria", new Usuario("maria",  "senha456"));
    }

    public static synchronized LoginManager getInstancia() {
        if (instancia == null) {
            instancia = new LoginManager();
        }
        return instancia;
    }

    public boolean realizarLogin(String nomeUsuario, String senha,
                                 String captchaGerado, String captchaDigitado,
                                 GeradorCaptcha gerador) {

        if (!gerador.verificarCodigo(captchaGerado, captchaDigitado)) {
            System.out.println("CAPTCHA incorreto! Acesso negado.");
            return false;
        }

        if (!usuarios.containsKey(nomeUsuario)) {
            System.out.println("Usuário não encontrado.");
            return false;
        }

        if (!usuarios.get(nomeUsuario).verificarSenha(senha)) {
            System.out.println("Senha incorreta.");
            return false;
        }

        System.out.println("Login realizado com sucesso! Bem-vindo, " + nomeUsuario + "!");
        return true;
    }
}
