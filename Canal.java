public class Canal {
    int numero;
    String nome;


   final private int id;
   private boolean ligada = false;
   private int volume;
   private ArrayList<Canal> canais = new ArrayList <> ();
   private Canal canal_atual;

   public Televisao(int id, ArrayList<>Canal> canais){
    this.id = id;
    this.volume = 99;
    this.canais= canais;
    this.canal_atual = casais.getFirst();

   }
      public Canal(int numero, String nome) {
        this.numero = numero;
        this.nome = nome;
    }

    void definirNome(String novoNome) {
        nome = novoNome;
    }

    void mostrarInfo() {
        System.out.println("Canal: " + numero + " - " + nome);
    }

}
