import java.text.Collator;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Ninja> listaDeNinjas = new LinkedList<>();
        boolean programaAtivo = true;

        listaDeNinjas.add(new Ninja("Naruto", 12, "Aldeia da Folha"));
        listaDeNinjas.add(new Ninja("Sasuke", 12, "Aldeia da Folha"));
        listaDeNinjas.add(new Ninja("Sakura", 12, "Aldeia da Folha"));
        listaDeNinjas.add(new Ninja("Kakashi", 27, "Aldeia da Folha"));
        listaDeNinjas.add(new Ninja("Gaara", 12, "Aldeia da Areia"));
        listaDeNinjas.add(new Ninja("Rock Lee", 13, "Aldeia da Folha"));
        listaDeNinjas.add(new Ninja("Neji", 13, "Aldeia da Folha"));

        while (programaAtivo) {
            System.out.println("======================== PROGRAMA NINJA ========================");
            System.out.println("Selecione a opção desejada");
            System.out.println("1- Adicionar ninja \n" +
                    "2- Remover ninja \n" +
                    "3- Listar ninjas \n" +
                    "4- Buscar ninja \n" +
                    "5- Buscar ninja pelo nome \n" +
                    "6- Ordenar Lista \n" +
                    "7- Finalizar programa \n");
            System.out.println("===============================================================");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Informe o nome do ninja");
                    String nome = scanner.nextLine();

                    System.out.println("Informe a idade do ninja");
                    int idade = scanner.nextInt();

                    System.out.println("Informe a aldeia do ninja");
                    String aldeia = scanner.nextLine();

                    listaDeNinjas.addFirst(new Ninja(nome, idade, aldeia));
                    break;
                case 2:
                    if (listaDeNinjas.isEmpty()) {
                        System.out.println("A lista de ninjas está vazia.");
                        break;
                    }

                    System.out.println("Removendo ninja..." + listaDeNinjas.getFirst().getName());
                    listaDeNinjas.removeFirst();
                    System.out.println("Ninja removido.");
                    break;
                case 3:
                    if (listaDeNinjas.isEmpty()) {
                        System.out.println("A lista de ninjas está vazia.");
                        break;
                    }

                    for (int i = 0; i < listaDeNinjas.size(); i++) {
                        System.out.println((i + 1) + " - " + listaDeNinjas.get(i));
                    }
                    break;
                case 4:
                    if (listaDeNinjas.isEmpty()) {
                        System.out.println("A lista de ninjas está vazia.");
                        break;
                    }

                    System.out.println("O ninja de qual você deseja ver?");
                    int ninjaPosicao = scanner.nextInt();

                    if (ninjaPosicao <= 0 || ninjaPosicao > listaDeNinjas.size()) {
                        System.out.println("A posição selecionada é inválida");
                        break;
                    }

                    System.out.println(listaDeNinjas.get(ninjaPosicao - 1));
                    break;
                case 5:
                    if (listaDeNinjas.isEmpty()) {
                        System.out.println("A lista de ninjas está vazia.");
                        break;
                    }

                    System.out.println("Informe o nome do ninja");
                    String nomeNinjaParaPesquisar = scanner.nextLine().toLowerCase();

                    for (Ninja ninja : listaDeNinjas) {
                        if (ninja.getName().toLowerCase().equals(nomeNinjaParaPesquisar)) {
                            System.out.println("Achei o ninja que você procura :)");
                            System.out.println(ninja);
                            break;
                        } else {
                            System.out.println("Infelizmente não consegui achar um ninja com esse nome :(");
                            break;
                        }
                    }
                case 6:
                    if (listaDeNinjas.isEmpty()) {
                        System.out.println("A lista de ninjas está vazia.");
                        break;
                    }

                    System.out.println("Informe a forma de ordenação desejada: ");
                    System.out.println("1- Nome \n" +
                            "2- Idade \n" +
                            "3- Vila");
                    int opcaoOrdenacao = scanner.nextInt();

                    if (opcaoOrdenacao == 1) {
                        Ordenar ordenarPorNome = new Ordenar(listaDeNinjas);
                        ordenarPorNome.porNome();

                    } else if(opcaoOrdenacao == 2) {
                        Ordenar ordenarPorIdade = new Ordenar(listaDeNinjas);
                        ordenarPorIdade.porIdade();

                    } else if (opcaoOrdenacao == 3) {
                        Ordenar ordenarPorAldeia = new Ordenar(listaDeNinjas);
                        ordenarPorAldeia.porAldeia();

                    } else {
                        System.out.println("Opção inválida");
                    }
                    break;
                case 7:
                    System.out.println("Finalizando programa.");
                    programaAtivo = false;
                    break;
                default:
                    System.out.println("Opção selecionada é inválida.");
                    break;
            }
        }
    }
}
