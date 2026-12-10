package parqueadero.util;

import java.util.Locale;

public class FormatoMoneda {

     public static String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
    
}
