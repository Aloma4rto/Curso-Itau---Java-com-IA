
public class Main{
    
    public static void main(String[] args){
        var value1 = 6;
var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro Número da Operação %s (Representação Binária)\n: ", value1, binary1);
        var value2 = 5;
        var binary2 = Integer.toBinaryString(value2);
        var result = value1 | value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("Segundo Número da Operação %s (Representação Binária)\n: ", value2, binary2);
        System.out.printf("%s | %s = %s (representação binaria)%s\n", value1, value2, result, binaryResult);
    }
/*Operadores Bitwise
Integer.toBinaryString() - Converte um número inteiro em uma representação binária.

*/
}

