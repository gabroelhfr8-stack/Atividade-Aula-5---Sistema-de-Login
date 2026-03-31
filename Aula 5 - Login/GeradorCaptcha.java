import java.util.Random;

public class GeradorCaptcha {

    private static final String CARACTERES = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789@#$%&*!?";
    private Random random = new Random();

    public String gerarCodigo() {
        StringBuilder captcha = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            captcha.append(CARACTERES.charAt(random.nextInt(CARACTERES.length())));
        }
        return captcha.toString();
    }

    public boolean verificarCodigo(String gerado, String digitado) {
        return gerado.equals(digitado.trim());
    }
}
