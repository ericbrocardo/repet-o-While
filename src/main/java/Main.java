
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        int i = 0, Soma = 0;
        double Media = 0;
        while (i <= 1000) {// while serve para fazer repetições quando n sabe a quantidade de vezes q ele for usado
            // sabe a quantidade de ciclos usa for n sabe usa while. 
            Soma += i;
            i++;
        }
        Media = Soma / 1000;
        JOptionPane.showMessageDialog(null, Media);

    }
}
