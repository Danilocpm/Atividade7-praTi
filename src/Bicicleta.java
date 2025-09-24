class Bicicleta implements IMeioTransporte {
    private double velocidadeAtual = 0;
    private final double VELOCIDADE_MAXIMA = 40.0;
    private final double INCREMENTO_VELOCIDADE = 5.0;
    private final String MARCA;

    public Bicicleta(String marca) {
        this.MARCA = marca;
    }

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("A bicicleta '" + MARCA + "' já atingiu sua velocidade máxima de " + VELOCIDADE_MAXIMA + " km/h.");
        }
        velocidadeAtual = Math.min(velocidadeAtual + INCREMENTO_VELOCIDADE, VELOCIDADE_MAXIMA);
        System.out.printf("Bicicleta '%s' acelerou. Velocidade atual: %.1f km/h\n", MARCA, velocidadeAtual);
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("A bicicleta '" + MARCA + "' já está parada.");
        }
        velocidadeAtual = Math.max(velocidadeAtual - INCREMENTO_VELOCIDADE, 0);
        System.out.printf("Bicicleta '%s' freou. Velocidade atual: %.1f km/h\n", MARCA, velocidadeAtual);
    }

    @Override
    public double getVelocidadeAtual() { return velocidadeAtual; }
}