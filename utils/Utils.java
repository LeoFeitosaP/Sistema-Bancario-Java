//Método para formatar valores em reais

package utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Utils {

    static NumberFormat formatter = new DecimalFormat("R$ 0.00");

    public static String doubleToString(Double valor) {
        return formatter.format(valor);
    }

}
