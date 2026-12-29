package itens.durabilidade;

import itens.iten;

public class armadura extends iten{
    public float resistencia;

    public armadura(String nome, String raridade, float durabilidade, String passiva, float resistencia){
        super(nome, raridade, durabilidade, passiva);
        this.resistencia = resistencia;
    }

    @Override
    public void mostrarinfoEquipamentos(){
        super.mostrarinfoEquipamentos();
        System.out.println("resistencia: "+resistencia);
    }
}