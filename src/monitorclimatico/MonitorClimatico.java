package monitorclimatico;

import java.util.Arrays;

public class MonitorClimatico {
 
    // Genera un array de 7 temperaturas aleatorias entre los valores minimo y maximo.
    public static int [] temperaturasAleatorias(int min, int max){
        int[] temperaturas = new int[7];
        for(int n =0;  n < temperaturas.length; n++) {
            temperaturas[n] = (int) (Math.random() * (max-min+1)) + min;
        }
        return temperaturas;
    }
    
    // Devuelve la temperatura mas baja registrada.
    public static int temperaturaMinima(int[] temperaturas){
        int min = temperaturas[0]; 
        for(int n = 1; n < temperaturas.length; n++ ){
            if(temperaturas[n] < min){
                min = temperaturas[n]; 
            }
        }  
        return min;
    }
     
    // Devuelve la temperatura mas alta registrada.
    public static int temperaturaMaxima(int[] temperaturas){
        int max = temperaturas[0]; 
        for(int s = 1; s < temperaturas.length; s++){
            if(temperaturas[s] > max){
                max = temperaturas[s];
            }
        }
        return max;
    }
    
    // Calcula la temperatura promedio de la semana.
    public static double mediaTemperaturas(int[] temperaturas){
        int suma = 0;
        for(int t : temperaturas){
            suma += t;
        }
        return (double) suma / temperaturas.length;
    }
    
    // Calcula la desviacion estandar.
    public static double desviacionEstandar(int[] temperaturas){
        double media = mediaTemperaturas(temperaturas);
        double suma = 0;
        for(int t : temperaturas){
            suma += Math.pow(t - media, 2);
        }
        return Math.sqrt(suma / temperaturas.length);
    }
    
    // Indica si una temperatura especifica fue registrada.
    public static boolean hayTemperatura(int[] temperaturas, int valor){
        for(int t : temperaturas){
            if(t == valor){
                return true;
            }
        }
        return false;
    }
    
    // Devuelve el indice del dia en que se registro una temperatura especifica.
    public static int diaDeTemperatura(int[] temperaturas, int valor){
        for(int i = 0; i < temperaturas.length; i++){
            if(temperaturas[i] == valor){
                return i; // 0 = lunes, 6 = domingo
            }
        }
        return -1; // si no existe
    }
    
    // Invierte el orden de las temperaturas.
    public static void invertirTemperaturas(int[] temperaturas){
        for(int i = 0, j = temperaturas.length-1; i < j; i++, j--){
            int temp = temperaturas[i];
            temperaturas[i] = temperaturas[j];
            temperaturas[j] = temp;
        }
    }
    
    // Rota las temperaturas n dias a la derecha.
    public static void rotarTemperaturasDerecha(int[] temperaturas, int n){
        n = n % temperaturas.length;
        for(int r = 0; r < n; r++){
            int ultimo = temperaturas[temperaturas.length-1];
            for(int i = temperaturas.length-1; i > 0; i--){
                temperaturas[i] = temperaturas[i-1];
            }
            temperaturas[0] = ultimo;
        }
    }
    
    // Rota las temperaturas n dias a la izquierda.
    public static void rotarTemperaturasIzquierda(int[] temperaturas, int n){
        n = n % temperaturas.length;
        for(int r = 0; r < n; r++){
            int primero = temperaturas[0];
            for(int i = 0; i < temperaturas.length-1; i++){
                temperaturas[i] = temperaturas[i+1];
            }
            temperaturas[temperaturas.length-1] = primero;
        }
    }
    
    // Clasifica las temperaturas en Frio, Templado o Caliente.
    public static String[] clasificarTemperaturas(int[] temperaturas){
        String[] etiquetas = new String[temperaturas.length];
        for(int i = 0; i < temperaturas.length; i++){
            if(temperaturas[i] < 18) etiquetas[i] = "Frio";
            else if(temperaturas[i] <= 25) etiquetas[i] = "Templado";
            else etiquetas[i] = "Caliente";
        }
        return etiquetas;
    }
    
    // Detecta anomalias (temperaturas que se desvien mas de 1.5 veces la desviacion estandar).
    public static int[] detectarAnomalias(int[] temperaturas){
        double media = mediaTemperaturas(temperaturas);
        double desv = desviacionEstandar(temperaturas);
        double limite = 1.5 * desv;
        
        int contador = 0;
        for(int i = 0; i < temperaturas.length; i++){
            if(Math.abs(temperaturas[i] - media) > limite){
                contador++;
            }
        }
        
        int[] dias = new int[contador];
        int pos = 0;
        for(int i = 0; i < temperaturas.length; i++){
            if(Math.abs(temperaturas[i] - media) > limite){
                dias[pos++] = i;
            }
        }
        return dias;
    }
          
    public static void main(String[] args) {
        int[] Semana = temperaturasAleatorias(10, 35);
        System.out.println("Temperaturas de la semana: " + Arrays.toString(Semana));
        
        System.out.println("Minima: " + temperaturaMinima(Semana));
        System.out.println("Maxima: " + temperaturaMaxima(Semana));
        System.out.println("Media: " + mediaTemperaturas(Semana));
        System.out.println("Desviacion estandar: " + desviacionEstandar(Semana));
        
        System.out.println("Existe 20?: " + hayTemperatura(Semana, 20));
        System.out.println("Dia de temperatura 25: " + diaDeTemperatura(Semana, 25));
        
        invertirTemperaturas(Semana);
        System.out.println("Invertidas: " + Arrays.toString(Semana));
        
        rotarTemperaturasDerecha(Semana, 2);
        System.out.println("Rotadas derecha 2: " + Arrays.toString(Semana));
        
        rotarTemperaturasIzquierda(Semana, 3);
        System.out.println("Rotadas izquierda 3: " + Arrays.toString(Semana));
        
        System.out.println("Clasificacion: " + Arrays.toString(clasificarTemperaturas(Semana)));
        System.out.println("Anomalias en dias: " + Arrays.toString(detectarAnomalias(Semana)));
    }
}






