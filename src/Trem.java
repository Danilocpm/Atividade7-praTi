class Trem implements IMeioTransporte {
    private double velocidadeAtual = 0;
    private final double VELOCIDADE_MAXIMA = 350.0;
    private final double INCREMENTO_VELOCIDADE = 30.0;
    private final String LINHA;

    public Trem(String linha) {
        this.LINHA = linha;
    }

    @Override
    public void acelerar() {
        if (velocidadeAtual >= VELOCIDADE_MAXIMA) {
            throw new IllegalStateException("O trem da linha '" + LINHA + "' já atingiu sua velocidade máxima de " + VELOCIDADE_MAXIMA + " km/h.");
        }
        velocidadeAtual = Math.min(velocidadeAtual + INCREMENTO_VELOCIDADE, VELOCIDADE_MAXIMA);
        System.out.printf("Trem '%s' acelerou. Velocidade atual: %.1f km/h\n", LINHA, velocidadeAtual);
    }

    @Override
    public void frear() {
        if (velocidadeAtual <= 0) {
            throw new IllegalStateException("O trem da linha '" + LINHA + "' já está parado.");
        }
        velocidadeAtual = Math.max(velocidadeAtual - INCREMENTO_VELOCIDADE, 0);
        System.out.printf("Trem '%s' freou. Velocidade atual: %.1f km/h\n", LINHA, velocidadeAtual);
    }

    @Override
    public double getVelocidadeAtual() { return velocidadeAtual; }
}