package domain;

public class Brake {
    private boolean isPressed;

    public Brake(){
        this.isPressed = false;
    }

    public void brakeON(){
        if(!isPressed){
            isPressed = true;
            System.out.println("Hamulec wcisniety");
        }
    }

    public void brakeOFF(){
        if(isPressed){
            isPressed = false;
            System.out.println("Hamulec nie wcisniety");
        }
    }

    public boolean isPressed() {
        return isPressed;
    }

}


