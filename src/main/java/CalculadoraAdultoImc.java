public class CalculadoraAdultoImc {

    // peso em quilos, altura em metros
    public double calcularValorImc(double peso, double altura){
        if(altura <= 0){
            throw new IllegalArgumentException("Altura deve ser maior ou igual a zero");
        }
        double imc = peso / (altura * altura);
        // duas casas decimais
        return Math.round(imc * 100.0) / 100.0;
    }

    public String classificar(double peso, double altura, int idade, String sexo){

        if(idade < 20 || idade > 65){
            throw new IllegalArgumentException("Idade fora da faixa");
        }

        double imc = this.calcularValorImc(peso, altura);

        if (imc < 16) {
            return "Baixo peso muito grave";
        } else if (imc >= 16 && imc <= 16.99) {
            return "Baixo peso grave";
        } else if (imc >= 17 && imc <= 18.49) {
            return "Baixo peso";
        } else if (imc >= 18.50 && imc <= 24.99) {
            return "Peso normal";
        } else if (imc >= 25 && imc <= 29.99) {
            return "Sobrepeso";
        } else if (imc >= 30 && imc <= 34.99) {
            return "Obesidade grau I";
        } else if (imc >= 35 && imc <= 40) {
            return "Obesidade grau II";
        } else {
            return "Obesidade grau III (obesidade mórbida)";
        }
    }
}
