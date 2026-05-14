public class CalculadoraCriancaImc {

    // peso em quilos, altura em metros
    public double calcularValorImc(double peso, double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("Altura deve ser maior ou igual a zero");
        }
        double imc = peso / (altura * altura);
        return Math.round(imc * 100.0) / 100.0;
    }

    // Retorna [p5, p85, p95] para a idade e sexo informados
    private double[] getPercentis(int idade, String sexo) {
        if (sexo.equalsIgnoreCase("M")) {
            switch (idade) {
                case 2:  return new double[]{14.8, 18.2, 19.2};
                case 4:  return new double[]{13.8, 17.0, 17.8};
                case 6:  return new double[]{13.8, 17.0, 18.4};
                case 8:  return new double[]{13.8, 17.8, 20.0};
                case 10: return new double[]{14.2, 19.4, 22.0};
                default: return null;
            }
        } else if (sexo.equalsIgnoreCase("F")) {
            switch (idade) {
                case 2:  return new double[]{14.2, 18.0, 19.2};
                case 4:  return new double[]{13.8, 16.8, 18.0};
                case 6:  return new double[]{13.6, 17.0, 18.8};
                case 8:  return new double[]{13.8, 18.2, 20.6};
                case 10: return new double[]{14.0, 20.0, 23.0};
                default: return null;
            }
        }
        return null;
    }

    public String classificar(double peso, double altura, int idade, String sexo) {

        if (idade >= 20) {
            throw new IllegalArgumentException("idade fora da faixa");
        }

        double[] percentis = getPercentis(idade, sexo);

        if (percentis == null) {
            throw new IllegalArgumentException("Idade ou sexo inválido");
        }

        double p5  = percentis[0];
        double p85 = percentis[1];
        double p95 = percentis[2];

        double imc = this.calcularValorImc(peso, altura);

        if (imc < p5) {
            return "Baixo peso";
        } else if (imc <= p85) {
            return "Peso normal";
        } else if (imc <= p95) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}