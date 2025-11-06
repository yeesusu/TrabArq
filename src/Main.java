import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        CodHamming c = new CodHamming();

        System.out.println("Digite uma sequencia de 4 bits");
        String palavra = s.nextLine();
        boolean flag = true;

        while (flag) {
            for (int i = 0; i < palavra.length(); i++) {
                if ((palavra.charAt(i) == '1') || (palavra.charAt(i) == '0')) {
                    flag = false;
                } else {
                    System.out.println("Digite no formato correto (apenas 0 e 1)");
                    palavra = s.nextLine();
                    break;
                }
            }
        }
        c.hamming(palavra);
    }
}