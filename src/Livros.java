

public class Livros {
    String titulo;
    int pag;
    int anoPublicacao;
    double preco;
    public void setPreco (double preco){
        this.preco = preco;
    } 

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao(){
        return anoPublicacao;
    }

    public int getPag (){
        return pag;
    }

    public double getPreco(){
        return preco;
    }

    public void imprimirDetalhes() {
        System.out.println("Titulo: " + titulo );
        System.out.println("Páginas: "+ pag);
        System.out.println(":Ano da publicação "+ anoPublicacao);
        System.out.println("Preço: "+ preco);
    }
    
}