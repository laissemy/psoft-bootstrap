public interface Item {
    int getCod();
 
    String getNome();
 
    double getValor();
 
    String listar(int nivel);
 
    default String listar() {
        return listar(0);
    }
}