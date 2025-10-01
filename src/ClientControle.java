import java.rmi.Naming;
import java.util.Scanner;

public class ClientControle {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("digite o IP do server:");
            String ip = scanner.nextLine();

            Controle controle = (Controle) Naming.lookup("rmi://"+ip+"/ControleRemoto");

            int opcao = -1;
            while (opcao != 0) {
                System.out.println("\n===CONTROLE REMOTO===");
                System.out.println("1 - ligar ou desligar aparelho");
                System.out.println("2 - aumentar o volume");
                System.out.println("3 - diminuir o volume");
                System.out.println("4 - passar canal");
                System.out.println("5 - voltar canal");
                System.out.println("6 - mutar audio");
                System.out.println("7 - Status");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1: controle.ligarDesligar(); break;
                    case 2: controle.aumentarVolume(); break;
                    case 3: controle.diminuirVolume(); break;
                    case 4: controle.proximoCanal(); break;
                    case 5: controle.canalAnterior(); break;
                    case 6: controle.toggleMute(); break;
                    case 7: System.out.println("informações: "+controle.status()); break;
                    default: System.out.println("Sair"); break;
                }
            }
        }catch (Exception e) {
            System.out.println("Erro no cliente: " + e);
        }
    }
}
