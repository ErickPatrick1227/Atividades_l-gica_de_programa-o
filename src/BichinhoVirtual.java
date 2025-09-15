import java.util.Scanner;

public class BichinhoVirtual {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Crie seu bichinho virtual!");
        System.out.print("Digite o nome do seu bichinho: ");
        String nome = ler.nextLine();

        System.out.print("Digite a classe do seu bichinho: ");
        String nomeClasse = ler.nextLine();
        System.out.print("Digite a família do seu bichinho: ");
        String nomeFamilia = ler.nextLine();

        Classe classe = new Classe(nomeClasse);
        Familia familia = new Familia(nomeFamilia);

        Animal bichinho = new Animal();
        bichinho.nascer(nome, classe, familia);

        while (bichinho.estaVivo()){
            bichinho.mostrarEstado();
            System.out.println("O que voce deseja fazer?");
            System.out.println("1 - Comer");
            System.out.println("2 - Correr");
            System.out.println("3 - Dormir");
            System.out.println("4 - Sair do jogo");
            System.out.print("Escolha uma opcao: ");
            int opcao = ler.nextInt();
            ler.nextLine();

            switch (opcao){
                case 1:
                    bichinho.comer();
                    break;
                case 2:
                    bichinho.correr();
                    break;
                case 3:
                    bichinho.dormir();
                    break;
                case 4:
                    System.exit(0);
                    return;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        }
        ler.close();
        System.out.println("Seu bichinho morreu. Fim de jogo.");
    }
}
