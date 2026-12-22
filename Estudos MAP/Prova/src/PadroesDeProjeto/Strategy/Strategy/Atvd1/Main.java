package PadroesDeProjeto.Strategy.Strategy.Atvd1;

public class Main {

    public static void main(String[] args) {
        double[] entregas = {4.0, 5.0, 3.0, 6.0, 5.0, 4.0};

        Drone drone = new Drone("DRONE-01", new DroneRapido());
        boolean modoEconomico = false;

        for (double km : entregas) {
            drone.entregar(km);

            if (!modoEconomico && drone.getBateria() <= 40.0) {
                System.out.println(">>> Bateria baixa! Ativando o modo economico...");

                drone.setModoDeVoo(new DroneEconomico());
                modoEconomico = true;
            }
        }

        drone.exibirResumo();
    }
}
