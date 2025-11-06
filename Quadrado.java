public class Quadrado {
    
     double lado; 
     double area;
     double perimetro;

     public Quadrado (double lado) {
         this.lado = lado;
     }
     public void calcularArea (){
        this.area = this.lado * this.lado;
     }
     public void calcularPerimetro(){
        this.perimetro = this.lado * 4;
     }
     public void imprimir() {
        System.out.println("Lado: " + this.lado);
        System.out.println("Area: " + this.area);
        System.out.println("Perimetro " + this.perimetro);
     }
}
