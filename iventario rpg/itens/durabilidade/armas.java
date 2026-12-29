package itens.durabilidade;

import itens.iten;

public class armas extends iten {
    public float dano;

    public armas(String nome, String raridade, float durabilidade, float dano, String passiva){
        super(nome, raridade, durabilidade, passiva);
        this.dano = dano;
    }


    @Override
    public void mostrarinfoEquipamentos(){
        super.mostrarinfoEquipamentos();
        System.out.println("dano: "+dano);
    }
}