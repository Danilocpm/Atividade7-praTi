class Carro implements IMeioTransporte {
    private double velocidadeAtual = 0;
    private final double VELOCIDADE_MAXIMA = 220.0;
    private final double INCREMENTO_VELOCIDADE = 15.0;
    private final String IDENTIFICADOR;

    public Carro(String identificador) {
        this.IDENTIFICADOR = identificador;
    }

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("O carro '" + IDENTIFICADOR + "' já atingiu sua velocidade máxima de " + VELOCIDADE_MAXIMA + " km/h.");
        }
        velocidadeAtual = Math.min(velocidadeAtual + INCREMENTO_VELOCIDADE, VELOCIDADE_MAXIMA);
        System.out.printf("Carro '%s' acelerou. Velocidade atual: %.1f km/h\n", IDENTIFICADOR, velocidadeAtual);
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("O carro '" + IDENTIFICADOR + "' já está parado.");
        }
        velocidadeAtual = Math.max(velocidadeAtual - INCREMENTO_VELOCIDADE, 0);
        System.out.printf("Carro '%s' freou. Velocidade atual: %.1f km/h\n", IDENTIFICADOR, velocidadeAtual);
    }

    @Override
    public double getVelocidadeAtual() { return velocidadeAtual; }
}
