package itens;
import itens.durabilidade.armadura;
import itens.durabilidade.armas;

public class estruturaArray {

    public armas[] espacoArmas = new armas[5];
    public int contadorArmas = 0;

    public void adicionarArmas(armas a){
        if(contadorArmas < espacoArmas.length){
            espacoArmas[contadorArmas] = a;
            contadorArmas++;
        } else {
            System.out.println("Arsenal cheio!");
        }
    }


    public armadura[] espacoArmaduras = new armadura[2];
    public int contadorArmaduras = 0;

    public void adicionarArmadura(armadura am){
        if(contadorArmaduras < espacoArmaduras.length){
            espacoArmaduras[contadorArmaduras] = am;
            contadorArmaduras++;
        } else {
            System.out.println("Slot de armadura cheio!");
        }
    }


    public consumivel[] espacoConsumivel = new consumivel[10];
    public int contadorConsumivel = 0;

    public void adicionarConsumivel(consumivel c){
        if(contadorConsumivel < espacoConsumivel.length){
            espacoConsumivel[contadorConsumivel] = c;
            contadorConsumivel++;
        } else {
            System.out.println("Bolsa cheia!");
        }
    }

    
    public materiais[] espacoMateriais = new materiais[30];
    public int contadorMateriais = 0;

    public void adicionarMateriais(materiais m){
        if(contadorMateriais < espacoMateriais.length){
            espacoMateriais[contadorMateriais] = m;
            contadorMateriais++;
        } else {
            System.out.println("Bolsa cheia!");
        }
    }
    //=============================================
    public void mostrarInventario() {

    System.out.println("========== ARMAS ==========");
    for (int i = 0; i < contadorArmas; i++) {
        System.out.println((i + 1)+ "º Arma");
        espacoArmas[i].mostrarinfoEquipamentos();
    }

    System.out.println("========== ARMADURAS ==========");
    for (int i = 0; i < contadorArmaduras; i++) {
        System.out.println((i + 1)+ "º Armadura");
        espacoArmaduras[i].mostrarinfoEquipamentos();
    }

    System.out.println("========== CONSUMÍVEIS ==========");
    for (int i = 0; i < contadorConsumivel; i++) {
        System.out.println((i + 1)+ "º Consumíveis");
        espacoConsumivel[i].mostrarinfo();
    }

    System.out.println("========== MATERIAIS ==========");
        for (int i = 0; i < contadorMateriais; i++) {
            System.out.println((i + 1)+ "º Materiais");
            espacoMateriais[i].mostrarinfo();
        }
    }

    public void mostrarArmas(){
        System.out.println("===========Armas===========");
        if(contadorArmas == 0){
            System.out.println("Sem armas no Inventario");
            return;
        }

        for(int i = 0; i < contadorArmas; i++){
            System.out.println((i + 1) + "º Arma");

            espacoArmas[i].mostrarinfoEquipamentos();
        }
    }

    public void mostrarArmadura(){
        System.out.println("===========Armadura===========");
        if(contadorArmaduras == 0){
            System.out.println("Sem Armadura no Inventario");
            return;
        }

        for(int i = 0; i < contadorArmaduras; i++){
            System.out.println((i + 1) + "º Armadura");

            espacoArmaduras[i].mostrarinfoEquipamentos();
        }
    }

    public void mostrarConsumivel(){
        System.out.println("===========Consumiveis===========");
        if(contadorConsumivel == 0){
            System.out.println("Sem Consumiveis no Inventario");
            return;
        }

        for(int i = 0; i < contadorConsumivel; i++){
            System.out.println((i + 1) + "º Consumivel");

            espacoConsumivel[i].mostrarinfo();
        }
    }

    public void mostrarMateriais(){
        System.out.println("===========Materiais===========");
        if(contadorMateriais == 0){
            System.out.println("Sem Materiais no Inventario");
            return;
        }

        for(int i = 0; i < contadorMateriais; i++){
            System.out.println((i + 1) + "º Material");

            espacoMateriais[i].mostrarinfo();
        }
    }


    public void substituirArmas(int posicao, armas novaArmas){
        if(posicao >=0 && posicao < contadorArmas){
            espacoArmas[posicao] = novaArmas;
            System.out.println("Arma Subistituida!");
        } else {
            System.out.println("Posição Inválida!");
        }
    }

    public void substituirArmadura(int posicao, armadura novaArmadura){
        if(posicao >=0 && posicao < contadorArmaduras){
            espacoArmaduras[posicao] = novaArmadura;
            System.out.println("Arma Subistituida!");
        } else {
            System.out.println("Posição Inválida!");
        }
    }

    public void substituirConsumivel(int posicao, consumivel novoConsumivel){
        if(posicao >=0 && posicao < contadorConsumivel){
            espacoConsumivel[posicao] = novoConsumivel;
            System.out.println("Arma Subistituida!");
        } else {
            System.out.println("Posição Inválida!");
        }
    }

    public void substituirMateriais(int posicao, materiais novoMateriais){
        if(posicao >=0 && posicao < contadorMateriais){
            espacoMateriais[posicao] = novoMateriais;
            System.out.println("Arma Subistituida!");
        } else {
            System.out.println("Posição Inválida!");
        }
    }

    public void removerArma(int posicao){
        if(posicao >=0 && posicao < contadorArmas){
            for(int i = posicao; i < contadorArmas - 1; i++){
                espacoArmas[i] = espacoArmas[i + 1];
            }
            espacoArmas[contadorArmas - 1] = null;
            contadorArmas--;
            System.out.println("Arma removida");
        } else{
            System.out.println("Posição Inválida!");
        }  
    }

    public void removerArmadura(int posicao){
        if(posicao >=0 && posicao < contadorArmaduras){
            for(int i = posicao; i < contadorArmaduras - 1; i++){
                espacoArmaduras[i] = espacoArmaduras[i + 1];
            }
            espacoArmaduras[contadorArmaduras - 1] = null;
            contadorArmaduras--;
            System.out.println("Armadura removida");
        } else{
            System.out.println("Posição Inválida!");
        }  
    }

    public void removerConsumivel(int posicao){
        if(posicao >=0 && posicao < contadorConsumivel){
            for(int i = posicao; i < contadorConsumivel - 1; i++){
                espacoConsumivel[i] = espacoConsumivel[i + 1];
            }
            espacoConsumivel[contadorConsumivel - 1] = null;
            contadorConsumivel--;
            System.out.println("Consumivel removido");
        } else{
            System.out.println("Posição Inválida!");
        }  
    }

    public void removerMateriais(int posicao){
        if(posicao >=0 && posicao < contadorMateriais){
            for(int i = posicao; i < contadorMateriais - 1; i++){
                espacoMateriais[i] = espacoMateriais[i + 1];
            }
            espacoMateriais[contadorMateriais - 1] = null;
            contadorMateriais--;
            System.out.println("Material Removido");
        } else{
            System.out.println("Posição Inválida!");
        }  
    }
}
