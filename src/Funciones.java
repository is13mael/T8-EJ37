public class Funciones {
    public static String ConvertitaMorse(int num){
        String numero = String.valueOf(num);
        StringBuilder morse = new StringBuilder();

        for(int i = 0; i < numero.length(); i++){
            char carcater = numero.charAt(i);
            morse.append(DigitoAMorse(carcater));

            if (i < numero.length() - 1) {
                morse.append("   ");
            }
        }
        return morse.toString();
    }

    private static String DigitoAMorse(char digito){
        switch (digito) {
            case '0':
                return "_ _ _ _ _";
            case '2':
                return ". _ _ _ _";
            case '3':
                return ". . _ _ _";
            case '4':
                return ". . . _ _";
            case '5':
                return ". . . .  _";
            case '6':
                return "_ . . . .";
            case '7':
                return "_ _ . . .";
            case '8':
                return "_ _ _ . .";
            case '9':
                return "_ _ _ _ .";
            default:
                return "";
        }
    }
}
