/*import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
        int n1,n2;
        n1 = Integer.parseInt(JOptionPane.showInputDialog(null," Digite o numero inteiro: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog(null," Digite um outro numero inteiro: "));
        
        if ( n1 > n2){
            JOptionPane.showMessageDialog(null," O numero " + n1 + " é maior que o " + n2);
            
        }else if ( n2 > n1){
            JOptionPane.showMessageDialog(null," O numero " + n2 + " é maior que o " + n1);
        } else {
            JOptionPane.showMessageDialog(null," O dois numeros sao iguais");
        }
        
    }
}
*/
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        int n1,n2;
        System.out.println(" Digite um numero: ");
        n1 = sc.nextInt();
        System.out.println(" Digite outro numero: ");
        n2 = sc.nextInt();
        
        if ( n1 > n2){
            System.out.println(" O numero " + n1 +" é maior que o numero " + n2);
            
        } else if ( n2 > n1) {
            System.out.println(" O numero " + n2 +" é maior que o numero " + n1);
        }else{
            System.out.println(" Os numeros sao iguais ");
        }
        
        
    }
    }