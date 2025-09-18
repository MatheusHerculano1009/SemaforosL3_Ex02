package view;

import java.util.concurrent.Semaphore;
import controller.Thread02;

public class Thread02_View {
        
    public static void main (String [] args){
        
        Semaphore semaforo = new Semaphore(1);
        for (int pessoa = 1; pessoa <= 4; pessoa ++){
            Thread02 t = new Thread02(pessoa, semaforo);
            t.start();
        }
        
    }
    
}
