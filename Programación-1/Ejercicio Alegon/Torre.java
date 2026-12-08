public class Torre {
    private String nombre;
    private int vida;
    private int vidaMax;
    private int dano;
    
    
    public Torre(String nombre, int vida, int vidaMax, int dano) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMax = vidaMax;
        this.dano = dano;
    }

    public void recibirDano (int cantidad){
        vida -= dano;
        if (vida<0){
            vida = 0;
        }
    }

    public boolean estaDestruida(){

        return vida == 0;
    }

    public void atacar(Campeon campeon){
        campeon.recibirDano (dano);
        System.out.println("La torre te ha disparado, has perdido " + dano + " de vida");
    }

    public void mostrarInfo(){
        
    }

    
}