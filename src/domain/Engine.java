package domain;

public class Engine {
    private boolean isRunning;

    public Engine(){
        this.isRunning = false;
    };

    public void start(){
        if(!isRunning){
            isRunning = true;
            System.out.println("Silnik URUCHOMIONY!");
        }
    }

    public void stop(){
        if(isRunning){
            isRunning = false;
            System.out.println("Silnik ZATRZYMANY!");
        }
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }
}
