import java.util.Scanner;

public class SistemaLogin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GeradorCaptcha gerador = new GeradorCaptcha();
        LoginManager loginManager = LoginManager.getInstancia();

        int tentativas = 0;
        boolean logado = false;

        System.out.println("=== Sistema de Login ===");
        System.out.println("Usuarios: admin / joao / maria");

        while (tentativas < 3 && !logado) {
            tentativas++;
            System.out.println("\nTentativa " + tentativas + " de 3");

            System.out.print("Usuario: ");
            String usuario = scanner.nextLine();

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            String captcha = gerador.gerarCodigo();
            System.out.println("CAPTCHA: " + captcha);
            System.out.print("Digite o CAPTCHA: ");
            String captchaDigitado = scanner.nextLine();

            logado = loginManager.realizarLogin(usuario, senha, captcha, captchaDigitado, gerador);
        }

        if (!logado) {
            System.out.println("\nAcesso bloqueado. Tentativas esgotadas.");
        }

        scanner.close();
    }
}
