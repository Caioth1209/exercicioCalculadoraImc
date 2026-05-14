public class CalculadoraIdosoImc {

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

        if(idade <= 65){
            throw new IllegalArgumentException("Idade fora da faixa");
        }

        double imc = this.calcularValorImc(peso, altura);
        if(sexo.equalsIgnoreCase("M")){
            if(imc <= 21.9){
                return "Baixo peso";
            } else if(imc >= 22 && imc <= 27){
                return "Peso normal";
            } else if(imc >= 27.1 && imc <= 30){
                return "Sobrepeso";
            } else if(imc >= 30.1 && imc <= 35){
                return "Obesidade grau I";
            } else if(imc >= 35.1 && imc <= 39.9){
                return "Obesidade grau II";
            } else {
                return "Obesidade grau III (obesidade mórbida)";
            }

        } else if(sexo.equalsIgnoreCase("F")){
            if(imc <= 21.9){
                return "Baixo peso";
            } else if(imc >= 22 && imc <= 27){
                return "Peso normal";
            } else if(imc >= 27.1 && imc <= 32){
                return "Sobrepeso";
            } else if(imc >= 32.1 && imc <= 37){
                return "Obesidade grau I";
            } else if(imc >= 37.1 && imc <= 41.9){
                return "Obesidade grau II";
            } else {
                return "Obesidade grau III (obesidade mórbida)";
            }

        } else {
            throw new IllegalArgumentException("Sexo inválido");
        }
    }
}