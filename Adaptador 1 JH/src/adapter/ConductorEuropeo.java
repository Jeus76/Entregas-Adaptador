package adapter;

public class ConductorEuropeo implements Conductor {
    public double velocidadMediaEU;


    @Override
    public void setVelocidadMedia(double velocidad) {
    if (velocidad > 100) {
        System.out.println("Esta velocidad supera el limite legal de 100 km/h, no se hará el calculo correcto");
        return;
    }else {
       this.velocidadMediaEU = velocidad;
    }
    }

 public double calcDistanciaMax() {
        return velocidadMediaEU*7.5;
 }
}
