import java.util.Scanner;

public class CodHamming {

    Scanner s = new Scanner(System.in);

    public void hamming(String codigo) {

        int D1 = Character.getNumericValue(codigo.charAt(0));
        int D2 = Character.getNumericValue(codigo.charAt(1));
        int D3 = Character.getNumericValue(codigo.charAt(2));
        int D4 = Character.getNumericValue(codigo.charAt(3));

        int P1 = ((D1 + D2 + D4) % 2) == 0 ? 0 : 1;// if ternário
        int P2 = ((D1 + D3 + D4) % 2) == 0 ? 0 : 1;
        int P3 = ((D2 + D3 + D4) % 2) == 0 ? 0 : 1;

        int palavCodificada[] = {
                P1, P2, D1, P3, D2, D3, D4
        };

        System.out.println("P1 = " + P1);
        System.out.println("P2 = " + P2);
        System.out.println("P3 = " + P3);
        System.out.println("Palavra codificada com os bits de paridade:");
        System.out.println("P1 | P2 | D1 | P3 | D2 | D3 | D4 |");
        System.out.print(" " + P1 + "    " + P2 + "    " + D1 + "    " + P3 + "    " + D2 + "    " + D3 + "    " + D4 + "\n");

        System.out.println("--------------------------------------------------------------");

        System.out.println("Deseja simular um erro de transmissão? (Digite 1 para sim e 2 para não)");
        int resposta = s.nextInt();

        if (resposta == 1) {

            System.out.println("Digite a posição do bit que voce quer mudar (Digite entre P1 à D4)");
            String bitResposta = s.next();
            boolean respondeu = true;
            while (respondeu) {
                if (bitResposta.equals("P1") && P1 == 0) {
                    P1 = 1;
                    break;
                } else if (bitResposta.equals("P1") && P1 == 1) {
                    P1 = 0;
                    break;
                } else if (bitResposta.equals("P2") && P2 == 0) {
                    P2 = 1;
                    break;
                } else if (bitResposta.equals("P2") && P2 == 1) {
                    P2 = 0;
                    break;
                } else if (bitResposta.equals("P3") && P3 == 0) {
                    P3 = 1;
                    break;
                } else if (bitResposta.equals("P3") && P3 == 1) {
                    P3 = 0;
                    break;
                } else if (bitResposta.equals("D1")&& D1 == 0) {
                    D1 = 1;
                    break;
                } else if (bitResposta.equals("D1") && D1 == 1) {
                    D1 = 0;
                    break;
                } else if (bitResposta.equals("D2") && D2 == 0) {
                    D2 = 1;
                    break;
                } else if (bitResposta.equals("D2") && D2 == 1) {
                    D2 = 0;
                    break;
                } else if (bitResposta.equals("D3") && D3 == 0) {
                    D3 = 1;
                    break;
                } else if (bitResposta.equals("D3") && D3 == 1) {
                    D3 = 0;
                    break;
                } else if (bitResposta.equals("D4") && D4 == 0) {
                    D4 = 1;
                    break;
                } else if (bitResposta.equals("D4") && D4 == 1) {
                    D4 = 0;
                    break;
                } else {
                    System.out.println("Digite uma das opções (Entre P1 à D4)");
                    bitResposta = s.next();
                }
            }
            System.out.println("--------------------------------------------------------------");
            System.out.println("Palavra corrompida:");
            System.out.println("P1 | P2 | D1 | P3 | D2 | D3 | D4 |");
            System.out.print(" " + P1 + "    " + P2 + "    " + D1 + "    " + P3 + "    " + D2 + "    " + D3 + "    " + D4 + "\n");

            int palavCorrompida[] = {
                    P1, P2, D1, P3, D2, D3, D4
            };

            int matrizH[][] = {
                    {1, 0, 1, 0, 1, 0, 1},
                    {0, 1, 1, 0, 0, 1, 1},
                    {0, 0, 0, 1, 1, 1, 1}
            };//matriz verificadora

            int resultado[] = new int[3];

            for (int i = 0; i < matrizH.length; i++) {
                for (int j = 0; j < matrizH[i].length; j++) {
                    resultado[i] += matrizH[i][j] * palavCorrompida[j];
                }
            }

            resultado[0] = resultado[0] % 2;
            resultado[1] = resultado[1] % 2;
            resultado[2] = resultado[2] % 2;

            System.out.println("\nSindrome = [" + resultado[2] + ", " + resultado[1] + ", " + resultado[0] + "]");
            String binario = "" +resultado[2] + "" +resultado[1] + "" +resultado[0];
            int posiçãoErro = binarioDecimal(binario);
            System.out.println("Erro na posição: " + posiçãoErro);

            if (palavCorrompida[posiçãoErro - 1] == 0) {
                palavCorrompida[posiçãoErro - 1] = 1;
            } else {
                palavCorrompida[posiçãoErro - 1] = 0;
            }
            System.out.println("Palavra recebida:");
            System.out.println("P1 | P2 | D1 | P3 | D2 | D3 | D4 |");
            System.out.print(" " + P1 + "    " + P2 + "    " + D1 + "    " + P3 + "    " + D2 + "    " + D3 + "    " + D4 + "\n");
            System.out.println("--------------------------------------------------------------");
            System.out.println("Palavra corrigida:");
            System.out.println("P1 | P2 | D1 | P3 | D2 | D3 | D4 |");
            System.out.print(" " + palavCorrompida[0] + "    "
                    + palavCorrompida[1]  + "    " + palavCorrompida[2]  + "    "
                    + palavCorrompida[3]  + "    " + palavCorrompida[4]  + "    "
                    + palavCorrompida[5]  + "    " + palavCorrompida[6]  + "\n");

        } else {
            int matrizH[][] = {
                    {1, 0, 1, 0, 1, 0, 1},
                    {0, 1, 1, 0, 0, 1, 1},
                    {0, 0, 0, 1, 1, 1, 1}
            };

            int resultado[] = new int[3];

            for (int i = 0; i < matrizH.length; i++) {
                for (int j = 0; j < matrizH[i].length; j++) {
                    resultado[i] += matrizH[i][j] * palavCodificada[j];
                }
            }

            resultado[0] = resultado[0] % 2;
            resultado[1] = resultado[1] % 2;
            resultado[2] = resultado[2] % 2;
            System.out.println("Palavra recebida:");
            System.out.println("P1 | P2 | D1 | P3 | D2 | D3 | D4 |");
            System.out.print(" " + P1 + "    " + P2 + "    " + D1 + "    " + P3 + "    " + D2 + "    " + D3 + "    " + D4 + "\n");
            System.out.println("Sindrome = [" + resultado[0] + ", " + resultado[1] + ", " + resultado[2] + "]");
            System.out.println("Não houve erro");
        }
    }

    public int binarioDecimal(String binario) {
        int n1 = (Character.getNumericValue(binario.charAt(0))) * 4;
        int n2 = (Character.getNumericValue(binario.charAt(1))) * 2;
        int n3 = (Character.getNumericValue(binario.charAt(2))) * 1;
        return (n1 + n2 + n3);
    }
}