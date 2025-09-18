package controller;

import java.util.concurrent.Semaphore;

public class Thread02 extends Thread {
    
    private int pessoa;
    public Semaphore semaforo;
    
    public Thread02(int pessoa, Semaphore semaforo){
        this.pessoa = pessoa;
        this.semaforo = semaforo;
    }
    
    public void run(){
        Caminhar();
        try {
            semaforo.acquire();
            Porta();
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            System.out.println(pessoa+ " TERMINOU de atravessou a porta.");
            semaforo.release();
        }
    }
    
    public void Caminhar(){
        int caminhadoTotal = 0;
        while (caminhadoTotal < 200){
            int caminhado = (int) (Math.random() * ((6 - 4) + 1) + 4);
            caminhadoTotal += caminhado;   
            System.out.println(pessoa+ " caminhou " +caminhado+ "m. Totalizando " +caminhadoTotal+ "m."); 
            try {
                sleep(1000);
            } catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    
    public void Porta(){
        System.out.println(pessoa+ " COMECOU a atravessar a porta");
        int tempo = (int) (Math.random() * ((2 - 1) + 1) + 1);
        try {
            sleep (tempo * 1000);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    
}

    
