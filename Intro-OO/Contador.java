public class Contador{
    //atributos 
    private int valor;

    //construtor
    public Contador(){
        valor = 0;
    } 

    //metodos
    public void incrementa(){
        valor++;

   }

    public void zera(){
        valor = 0;
    }

    public int getValor(){
        return valor;
    }
}