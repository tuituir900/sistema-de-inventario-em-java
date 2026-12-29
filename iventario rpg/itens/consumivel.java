package itens;

public class consumivel extends iten{
    public String efeito;

    public consumivel(String nome, String raridade, String efeito){
        super(nome, raridade);
        this.efeito = efeito;
    }
    

    @Override
    public void mostrarinfo() {
        super.mostrarinfo();
        System.out.println("Efeito: "+ efeito);
    }
}
