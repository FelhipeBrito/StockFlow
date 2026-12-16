public void menu(){
    System.out.println("================================");
    System.out.println("\tSTOCKFLOW SYSTEM");
    System.out.println("================================");

    System.out.println("[1] Cadastrar produto");
    System.out.println("[2] Listar produtos");
    System.out.println("[3] Atualizar produto");
    System.out.println("[4] Remover produto");
    System.out.println("[5] Valor total do estoque");
    System.out.println("[0] Sair");
    System.out.println();
    System.out.println("================================");
    System.out.print("Escolha uma opção: ");
}

void main() {

    Scanner sc = new Scanner(System.in);
    int op;
    List<Produto> listaProdutos = new ArrayList<>();

   do {
       menu();
    op = sc.nextInt();
    sc.nextLine();

       switch (op){
           case 1:
               System.out.print("Nome: ");
               String nome = sc.nextLine();
               System.out.print("Descrição: ");
               String descricao = sc.nextLine();
               System.out.print("Preço de custo: ");
               double precoCusto = sc.nextDouble();
               System.out.print("Preço de venda: ");
               double precoVenda = sc.nextDouble();
               System.out.print("Quantidade em estoque: ");
               int quantidadeEstoque = sc.nextInt();

               listaProdutos.add(new Produto(nome,descricao,precoCusto,precoVenda,quantidadeEstoque));
               System.out.println("Produto Cadastrado com sucesso!");
               sc.nextLine();

               break;
           case 2:
               if (listaProdutos.isEmpty()){
                   System.out.println("\nLista vazia!\n");
               }else {
                   for(Produto p : listaProdutos){
                       System.out.println(p);
                   }
               }
               break;
           case 3:
               if (listaProdutos.isEmpty()){
                   System.out.println("\nLista vazia!\n");
               }else {
                   for (Produto p : listaProdutos){
                       System.out.println(p);
                   }

                   System.out.print("Digite o ID do produto para editar: ");
                   int id = sc.nextInt();
                   sc.nextLine();

                   boolean produtoEncontrado = false;

                  for (Produto p: listaProdutos){
                      if (id == p.getId()){
                          System.out.print("Nome: ");
                          p.setNome(sc.nextLine());

                          System.out.print("Descrição: ");
                          p.setDescricao(sc.nextLine());

                          System.out.print("Preço de custo: ");
                          p.setPrecoCusto(sc.nextDouble());

                          System.out.print("Preço de venda: ");
                          p.setPrecoVenda(sc.nextDouble());

                          System.out.print("Quantidade em estoque: ");
                          p.setQuantidadeEstoque(sc.nextInt());
                          sc.nextLine();

                          System.out.println("Produto Editado com sucesso!");

                          produtoEncontrado = true;
                          break;

                      }

                  }

                   if (!produtoEncontrado){
                       System.out.println("ID " + id + " NÃO ENCONTRADO!");
                   }
               }
               break;
           case 4:
                if (listaProdutos.isEmpty()){
                    System.out.println("\nLista Vazia!\n");
                }else {
                    for (Produto p: listaProdutos){
                        System.out.println(p);
                    }

                    System.out.print("Digite o ID do produto para remover: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean produtoEncontrado = false;

                    for (Produto p :listaProdutos){
                        if (id == p.getId()){
                            listaProdutos.remove(p);
                            System.out.println("\nProduto removido com sucesso!\n");
                            produtoEncontrado = true;
                            break;
                        }
                    }

                    if (!produtoEncontrado){
                        System.out.println("ID " + id + " NÃO ENCONTRADO!");
                    }
                }

               break;

           case 5:
               if (listaProdutos.isEmpty()){
                   System.out.println("\nEstoque Vazio!\n");
               }else {
                   double totalEstoqueCusto = 0;
                   double totalEstoqueVenda = 0;
                   for (Produto p : listaProdutos){
                       totalEstoqueCusto += p.getPrecoCusto() * p.getQuantidadeEstoque();
                       totalEstoqueVenda += p.getPrecoVenda() * p.getQuantidadeEstoque();
                   }
                   System.out.println("Total preço estoque - Custo: " + String.format("%.2f",totalEstoqueCusto));
                   System.out.println("Total preço estoque - Venda: " + String.format("%.2f",totalEstoqueVenda));

               }
               break;
           case 0:
               System.out.println("Saindo do sistema..asta la vista,baby :)");
               break;
           default:
               System.out.println("OP desconhecida");
       }
   }while (op != 0);



}
