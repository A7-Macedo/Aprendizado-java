public class para {

    public static void main(String[] args) {
        int quantImpar = 0, quantPar = 0;
    for (int i = 1;i <= 10; i++) {

    if( i % 2 == 0) {
    quantPar++;
    } else {
     quantImpar++;
    }
    System.out.println(i);
}
System.out.println("Quantidade de impares: " + quantImpar);
System.out.println("Quantidade de Pares: " + quantPar);

    }
    
}
