package adapter;

public class ConductorEEUU implements Conductor {
    public double velocidadMediaEEUU;


    public void setVelocidadMedia(double velocidad) {
        if (velocidad > 55) {
            System.out.println("Esta velocidad supera el limite legal de 55 m/h, no se hará el calculo correcto");
        return;
        }else {
            this.velocidadMediaEEUU = velocidad;
        }
    }
   public double calcDistanciaMax() {
        return velocidadMediaEEUU*8;
   }



}
