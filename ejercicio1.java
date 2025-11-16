import java.util.*;
class ejercicio1{
  public static void main(String[] args){
    Scanner o = new Scanner(System.in);
    //valores de segundo grado
    System.out.println("Ingrese su valor a ");
    double a = o.nextDouble();
    System.out.println("Ingrese su valor b ");
    double b = o.nextDouble();
    System.out.println("Ingrese su valor c ");
    double c = o.nextDouble();

    //Verificacion de ser cuadratica:
    if(a == 0){
      System.out.println("NO ES ECUACIÓN CUADRÁTICA (a no puede ser 0)");
    } else {
      double discriminante = (b * b) - (4 * a * c);
      
      
    if(discriminante > 0){
      double resto1 = (-b + Math.sqrt(discriminante))/ (2 * a);
      double resto2 = (-b - Math.sqrt(discriminante))/ (2 * a);
      System.out.println("DOS SOLUCIONES REALES:");
      System.out.printf("Los resultados son: %.2f\n%.2f\n", resto1, resto2);

    } else if(discriminante == 0){
       double resto = (-b)/ (2 * a);
       System.out.println("UNA SOLUCION REAL:");
       System.out.printf("EL resultado es: %.2f", resto);

    }else{
      System.out.println("SIN SOLUCIONES REALES");
    }
  }
      o.close();
   }
}
