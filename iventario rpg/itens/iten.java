package itens;
public abstract class iten {
    protected  String nome;
    protected  String raridade;
    protected  float  durabilidade;
    protected  String passiva;

    public iten(String nome, String raridade, float durabilidade, String passiva){
        this.nome = nome;
        this.raridade = raridade;
        this.durabilidade = durabilidade;
        this.passiva= passiva;
    }

    public iten(String nome, String raridade, String passiva){
        this.nome = nome;
        this.raridade = raridade;
        this.passiva= passiva;
    }

     public iten(String nome, String raridade){
        this.nome = nome;
        this.raridade = raridade;
    }


    public void mostrarinfoEquipamentos(){
        System.out.println("nome: "+ nome);
        System.out.println("raridade: "+ raridade);
        System.out.println("durabilidade: "+ durabilidade);
        System.out.println("passiva: "+ passiva);
    }

    public void mostrarinfo(){
        System.out.println("nome: "+ nome);
        System.out.println("raridade: "+ raridade);
    }

    public String getNome(){
        return nome;
    }

    public String getRaridade(){
        return raridade;
    }

    public float getDurabilidade(){
        return durabilidade;
    }

    public String getPassiva(){
        return passiva;
    }

    
}
