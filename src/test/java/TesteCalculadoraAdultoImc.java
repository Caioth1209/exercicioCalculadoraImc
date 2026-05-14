import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TesteCalculadoraAdultoImc {

    CalculadoraAdultoImc calculadora;

    @Before
    public void setup() {
        calculadora = new CalculadoraAdultoImc();
    }

    // Teste 1 - Baixo peso muito grave: fronteira superior (IMC = 15.99)
    // peso=46.21, altura=1.70 → IMC ≈ 15.99
    @Test
    public void testeBaixoPesoMuitoGrave() {
        Assert.assertEquals("Baixo peso muito grave", calculadora.classificar(46.21, 1.70, 20, "M"));

    }

    // Teste 2 - Baixo peso grave: fronteira inferior (IMC = 16.0)
    // peso=46.24, altura=1.70 → IMC ≈ 16.0
    @Test
    public void testeBaixoPesoGraveFronteiraInferior() {
        Assert.assertEquals("Baixo peso grave", calculadora.classificar(46.24, 1.70, 20, "M"));
    }

    // Teste 3 - Baixo peso grave: fronteira superior (IMC = 16.99)
    // peso=49.10, altura=1.70 → IMC ≈ 16.99
    @Test
    public void testeBaixoPesoGraveFronteiraSuperior() {
        Assert.assertEquals("Baixo peso grave", calculadora.classificar(49.10, 1.70, 20, "M"));
    }

    // Teste 4 - Baixo peso: fronteira inferior (IMC = 17.0)
    // peso=49.13, altura=1.70 → IMC ≈ 17.0
    @Test
    public void testeBaixoPesoFronteiraInferior() {
        Assert.assertEquals("Baixo peso", calculadora.classificar(49.13, 1.70, 20, "M"));
    }

    // Teste 5 - Baixo peso: fronteira superior (IMC = 18.49)
    // peso=53.44, altura=1.70 → IMC ≈ 18.49
    @Test
    public void testeBaixoPesoFronteiraSuperior() {
        Assert.assertEquals("Baixo peso", calculadora.classificar(53.44, 1.70, 20, "M"));
    }

    // Teste 6 - Peso normal: fronteira inferior (IMC = 18.50)
    // peso=53.47, altura=1.70 → IMC ≈ 18.50
    @Test
    public void testePesoNormalFronteiraInferior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(53.47, 1.70, 20, "M"));
    }

    // Teste 7 - Peso normal: fronteira superior (IMC = 24.99)
    // peso=72.22, altura=1.70 → IMC ≈ 24.99
    @Test
    public void testePesoNormalFronteiraSuperior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(72.22, 1.70, 20, "M"));
    }

    // Teste 8 - Sobrepeso: fronteira inferior (IMC = 25.0)
    // peso=72.25, altura=1.70 → IMC ≈ 25.0
    @Test
    public void testeSobrepesoFronteiraInferior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(72.25, 1.70, 20, "M"));
    }

    // Teste 9 - Sobrepeso: fronteira superior (IMC = 29.99)
    // peso=86.67, altura=1.70 → IMC ≈ 29.99
    @Test
    public void testeSobrepesoFronteiraSuperior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(86.67, 1.70, 20, "M"));
    }

    // Teste 10 - Obesidade grau I: fronteira inferior (IMC = 30.0)
    // peso=86.70, altura=1.70 → IMC ≈ 30.0
    @Test
    public void testeObesidadeGrauIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(86.70, 1.70, 20, "M"));
    }

    // Teste 11 - Obesidade grau I: fronteira superior (IMC = 34.99)
    // peso=101.12, altura=1.70 → IMC ≈ 34.99
    @Test
    public void testeObesidadeGrauIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(101.12, 1.70, 20, "M"));
    }

    // Teste 12 - Obesidade grau II: fronteira inferior (IMC = 35.0)
    // peso=101.15, altura=1.70 → IMC ≈ 35.0
    @Test
    public void testeObesidadeGrauIIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(101.15, 1.70, 20, "M"));
    }

    // Teste 13 - Obesidade grau II: fronteira superior (IMC = 40)
    // peso=115.57, altura=1.70 → IMC ≈ 40
    @Test
    public void testeObesidadeGrauIIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(115.57, 1.70, 20, "M"));
    }

    // Teste 14 - Obesidade grau III: fronteira inferior (IMC = 40.01)
    // peso=115.63, altura=1.70 → IMC ≈ 40.01
    @Test
    public void testeObesidadeGrauIII() {
        Assert.assertEquals("Obesidade grau III (obesidade mórbida)", calculadora.classificar(115.63, 1.70, 20, "M"));
    }
}