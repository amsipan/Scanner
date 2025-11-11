import java.util.Scanner;

public class App {


    static String[] keywords = {
        "int","float","char","if","else","while","for",
        "return","void","double","struct","break","continue"
    };

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese: ");
        String input = sc.nextLine();
        isLine(input);
        sc.close();
    }

    public static boolean isKeywords(String input){
        for(int i=0; i<keywords.length; i++){
            if (input.equals(keywords[i])) return true;
    }   
        return false;
    }

    public static boolean isIdentifier(String input){
        char c = input.charAt(0);
        boolean res = false;
        if(!Character.isDigit(c) || c == '_' || c == '$' || Character.isAlphabetic(c)){
            for(int i = 0; i<input.length(); i++){
                if (Character.isDigit(input.charAt(i)) || Character.isAlphabetic(input.charAt(i)) || input.charAt(i) == '_' || input.charAt(i) == '@'){
                    res = true;
                }
            }
        }
        return res;
    }


    public static boolean isInteger(String input){
        char c = input.charAt(0);

        if(c == '-' || c == '+' || Character.isDigit(c)){
            for (int i = 1; i<input.length(); i++){
                if(Character.isAlphabetic(input.charAt(i)) || input.charAt(i) == '.') return false;
            }
            return true;
        }

        return false;
    }

    public static boolean isFloat(String input){
        char c = input.charAt(0);
        int dot = 0;
        int digits = 0; 

        if(c == '-' || c == '+' || Character.isDigit(c)){
            for (int i = 0; i<input.length(); i++){
                if(Character.isAlphabetic(input.charAt(i))){
                    return false;
                } else if (input.charAt(i) == '.'){
                    dot++;
                    if(dot != 1 ) return false;
                } else if (Character.isDigit(input.charAt(i))){
                    digits = 1;
                }
            }
        }

        if (digits == 1 && dot == 1) return true;
        return false;

    }

    public static boolean isSymbol(String input){
        String[] symbols = {
            "+","-","*","/","=","==","!=","<",">",">=","<=",    
            ";",",","(",")","{","}"
        };

        for(int i = 0; i<symbols.length;i++){
            if(input.equals(symbols[i])) return true;
        }
        return false;
    }
    

    public static boolean isSymbolCharacter(char c){
        char[] symbols = {
            '+','-','*','/','=','!','<','>',
            ';',',','(',')','{','}'
        };

        for(int i = 0; i<symbols.length;i++){
            if(c == symbols[i]) return true;
        }
        return false;
    }

    public static boolean isOneLineComment(String input){
        if(input.length() < 2) return false;

        if(input.charAt(0) == '/' && input.charAt(1) == '/'){
            System.out.println("Comentario de una linea");
            return true;
        }
        return false;
    }

    public static boolean isMultipleLineComment (String input){
        if (input.length() < 4) return false;

        if(input.charAt(0) == '/' && input.charAt(1) == '*' && input.charAt(input.length()-1) == '*' && input.charAt(input.length()) == '/'){
            System.out.println("Comentario de más de una linea");
            return true;
        }
        return false;

    }

    public static boolean isOctal (String input){
        if(input.length() < 2) return false;
        
        char c = input.charAt(0);

        if(c == '0'){
            if(Character.isAlphabetic(input.charAt(1)) || input.charAt(1) == '.') return false;
            for (int i = 1; i<input.length(); i++){
                char digit = input.charAt(i);
                if(digit < '0' || digit > '7'){
                    return false;
                }
            }
            return true;
        }

        return false;
    }

    public static boolean isHexadecimal (String input){
        if (input.length() < 3) return false;

        if(input.charAt(0) == '0' && (input.charAt(1) == 'X' || input.charAt(1) == 'x')){
            for (int i = 2; i < input.length(); i++){
                char digit = input.charAt(i);
                // Debe ser 0-9, A-F, o a-f
                if(!((digit >= '0' && digit <= '9') || 
                     (digit >= 'A' && digit <= 'F') || 
                     (digit >= 'a' && digit <= 'f'))){
                    return false;
                }
            }
            return true;
        }
        
        return false;
    }


    public static boolean isLine (String input){
        int inicio = 0;
        int progresoArray = 0;
        String[] arrayRes = new String[10];
        int type = 0; //  1 -> numeros, letras y simbolos especificos, 2 -> simbolos
        int lastType = 0;
        int secciones = 0;


        for (int ultimo = 0; ultimo<input.length(); ultimo++){
            if (Character.isDigit(input.charAt(ultimo)) || Character.isAlphabetic(input.charAt(ultimo)) || input.charAt(ultimo) == '.' || input.charAt(ultimo) == '$'){
                type = 1;
            } else if(isSymbolCharacter(input.charAt(ultimo))){
                type = 2;
            } else if (input.charAt(ultimo) == ' '){
                type = 3;
            }

            if (lastType != 0 && lastType != type){
                if (type == 3){
                    if (ultimo>inicio){
                        StringBuilder sb = new StringBuilder();
                        for (int i = inicio; i < ultimo; i++){
                            sb.append(input.charAt(i));
                        }
                        arrayRes[progresoArray] = sb.toString();
                        progresoArray++;
                        secciones++;
                    }
                    inicio = ultimo + 1;
                    lastType = type;
                    continue;
                }

                if (ultimo>inicio){
                    StringBuilder sb = new StringBuilder();
                    for (int i = inicio; i < ultimo; i++){
                        sb.append(input.charAt(i));
                    }
                    arrayRes[progresoArray] = sb.toString();
                    progresoArray++;
                    secciones++;
                }

                inicio = ultimo;

            }
            lastType = type;
        }
        
        // Capturar el último token si existe
        if (inicio < input.length()){
            StringBuilder sb = new StringBuilder();
            for (int i = inicio; i < input.length(); i++){
                if (input.charAt(i) != ' '){
                    sb.append(input.charAt(i));
                }
            }
            if (sb.length() > 0){
                arrayRes[progresoArray] = sb.toString();
                secciones++;
            }
        }
        
        System.out.println("Cantidad de Tokens: " + secciones);
        validar(arrayRes, secciones);
        return true;
    }

    public static void validar (String[] input, int secciones){
        for (int i = 0; i<secciones; i++){
            if(isKeywords(input[i])){
                System.out.println("Palabra clave: " + input[i]);
            } else if (isIdentifier(input[i])){
                System.out.println("Identificador: " + input[i]);
            } else if (isHexadecimal(input[i])) {
                System.out.println("Hexadecimal: " + input[i]);
            } else if(isOctal(input[i])) {
                System.out.println("Octal: " + input[i]);
            } else if (isInteger(input[i])) {
                System.out.println("Integer: " + input[i]);
            } else if (isFloat(input[i])){
                System.out.println("Float: " + input[i]);
            } else if(isSymbol(input[i])) {
                System.out.println("Simbolo: " + input[i]);
            } else {
                System.out.println("Token no valido: " + input[i]);
            }
        }
    }
}
