import java.util.ArrayList;
import java.util.List;

class Atividade4 {
    public static void main(String[] args) {
        // Criando uma lista que pode conter qualquer objeto que implemente IMeioTransporte
        List<IMeioTransporte> meiosDeTransporte = new ArrayList<>();
        meiosDeTransporte.add(new Carro("SUV"));
        meiosDeTransporte.add(new Bicicleta("Speed"));
        meiosDeTransporte.add(new Trem("Expresso Leste-Oeste"));

        // 1. Acelerando todos os veículos algumas vezes
        System.out.println("--- 1. ACELERANDO TODOS OS VEÍCULOS ---");
        for (IMeioTransporte veiculo : meiosDeTransporte) {
            try {
                veiculo.acelerar(); // 1ª aceleração
                veiculo.acelerar(); // 2ª aceleração
            } catch (IllegalStateException e) {
                System.err.println("Erro: " + e.getMessage());
            }
            System.out.println("--------------------");
        }

        // 2. Freando todos os veículos
        System.out.println("\n--- 2. FREANDO TODOS OS VEÍCULOS UMA VEZ ---");
        for (IMeioTransporte veiculo : meiosDeTransporte) {
            try {
                veiculo.frear();
            } catch (IllegalStateException e) {
                System.err.println("Erro: " + e.getMessage());
            }
            System.out.println("--------------------");
        }

        // 3. Testando os limites e exceções de um veículo específico (a bicicleta)
        System.out.println("\n--- 3. TESTANDO LIMITES E EXCEÇÕES COM A BICICLETA ---");
        IMeioTransporte bicicleta = meiosDeTransporte.get(1); // Pega a bicicleta da lista
        System.out.printf("Velocidade inicial da bicicleta: %.1f km/h\n", bicicleta.getVelocidadeAtual());

        // Acelerando até o limite
        try {
            System.out.println("Acelerando a bicicleta até o máximo...");
            while(true) { // Loop infinito que será interrompido pela exceção
                bicicleta.acelerar();
            }
        } catch (IllegalStateException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }

        // Freando até parar
        try {
            System.out.println("\nFreando a bicicleta até parar...");
            while(true) {
                bicicleta.frear();
            }
        } catch (IllegalStateException e) {
            System.err.println("Exceção capturada (esperado): " + e.getMessage());
        }
    }
}
