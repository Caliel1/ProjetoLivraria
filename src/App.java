public class App {
    public static void main(String[] args) throws Exception {
        Livros livroA = new Livros();
        livroA.titulo = "Harry Potter";
        livroA.pag = 304;
        livroA.anoPublicacao = 1997;
        livroA.preco = 25.90;

        Livros livroB = new Livros();
        livroB.titulo = "Diario de Anne Frank";
        livroB.pag = 199;
        livroB.anoPublicacao = 1947;
        livroB.preco = 12.00;
    
        livroA.setPreco(60.0);

        System.out.println("livro A: ");
        livroA.imprimirDetalhes();

        System.out.println("livro B: ");
        livroB.imprimirDetalhes();
    }
}
