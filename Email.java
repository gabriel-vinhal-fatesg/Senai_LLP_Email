import java.util.Scanner;
import java.util.HashSet;

    public class Email{
        public static void main(String[] args) {
           String [] emails;

           if (args.length > 0) {
            emails = args;
           } else {
            Scanner leia = new Scanner(System.in);
            System.out.println("Digite os emails separados por um espaço ou por uma vírgula:");
            String input = leia.nextLine();
            emails = input.split("[,\\s]+");
           }

           HashSet<String> emailsUnicos = new HashSet<>();
           for (String email : emails) {
            if (!email.contains("@")) {
                continue;
            }

            String[] partes = email.split("@");
            String local = partes[0];
            String dominio = partes[1];

            if (local.contains("+")) {
                local = local.substring(0, local.indexOf("+"));
            }

            local = local.replace(".", "");
            String emailNovo = local + "@" + dominio;
            emailsUnicos.add(emailNovo);
           }

           System.out.printf("Emails únicos: %d", emailsUnicos.size());
        }
    }