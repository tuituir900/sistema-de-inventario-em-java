package itens;

public class materiais extends iten{
    public int quantidade;

    public materiais(String nome, String raridade, int quantidade){
        super(nome, raridade);
        this.quantidade = quantidade;
    }

    @Override
    public void mostrarinfo() {
        super.mostrarinfo();
        System.out.println("quantidade: "+ quantidade);
    }
}
