package adapter;

public class Main {
    public static void main(String[] args) {
        ConductorEuropeo conductorEU = new ConductorEuropeo();
        ConductorEEUU conductorEEUU = new ConductorEEUU();


        conductorEU.setVelocidadMedia(80); // en Km/h
        System.out.println("Distancia Maxima (Europa): " + conductorEU.calcDistanciaMax());

        //conductor EEUU adaptado
        Conductor conductorAdpt = new AdaptadorConductorEEUU(conductorEEUU);
        conductorAdpt.setVelocidadMedia(80); //Tambien en km/h para mantener la interfaz en comun
        System.out.println("Distancia Maxima (EEUU): " + conductorAdpt.calcDistanciaMax());

    }
}
