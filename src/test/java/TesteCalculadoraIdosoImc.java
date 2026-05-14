import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TesteCalculadoraIdosoImc {

    CalculadoraIdosoImc calculadora;

    @Before
    public void setup() {
        calculadora = new CalculadoraIdosoImc();
    }

    // ===================== FEMININO =====================

    // Teste 1F - Baixo peso: fronteira superior (IMC = 21.9)
    // peso=63.29, altura=1.70 → IMC ≈ 21.9
    @Test
    public void testeFemininoBaixoPesoFronteiraSuperior() {
        Assert.assertEquals("Baixo peso", calculadora.classificar(63.29, 1.70, 66, "F"));
    }

    // Teste 2F - Peso normal: fronteira inferior (IMC = 22.0)
    // peso=63.58, altura=1.70 → IMC ≈ 22.0
    @Test
    public void testeFemininoPesoNormalFronteiraInferior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(63.58, 1.70, 66, "F"));
    }

    // Teste 3F - Peso normal: fronteira superior (IMC = 27.0)
    // peso=78.03, altura=1.70 → IMC ≈ 27.0
    @Test
    public void testeFemininoPesoNormalFronteiraSuperior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(78.03, 1.70, 66, "F"));
    }

    // Teste 4F - Sobrepeso: fronteira inferior (IMC = 27.1)
    // peso=78.32, altura=1.70 → IMC ≈ 27.1
    @Test
    public void testeFemininoSobrepesoFronteiraInferior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(78.32, 1.70, 66, "F"));
    }

    // Teste 5F - Sobrepeso: fronteira superior (IMC = 32.0)
    // peso=92.48, altura=1.70 → IMC ≈ 32.0
    @Test
    public void testeFemininoSobrepesoFronteiraSuperior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(92.48, 1.70, 66, "F"));
    }

    // Teste 6F - Obesidade grau I: fronteira inferior (IMC = 32.1)
    // peso=92.77, altura=1.70 → IMC ≈ 32.1
    @Test
    public void testeFemininoObesidadeGrauIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(92.77, 1.70, 66, "F"));
    }

    // Teste 7F - Obesidade grau I: fronteira superior (IMC = 37.0)
    // peso=106.93, altura=1.70 → IMC ≈ 37.0
    @Test
    public void testeFemininoObesidadeGrauIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(106.93, 1.70, 66, "F"));
    }

    // Teste 8F - Obesidade grau II: fronteira inferior (IMC = 37.1)
    // peso=107.22, altura=1.70 → IMC ≈ 37.1
    @Test
    public void testeFemininoObesidadeGrauIIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(107.22, 1.70, 66, "F"));
    }

    // Teste 9F - Obesidade grau II: fronteira superior (IMC = 41.9)
    // peso=121.09, altura=1.70 → IMC ≈ 41.9
    @Test
    public void testeFemininoObesidadeGrauIIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(121.09, 1.70, 66, "F"));
    }

    // Teste 10F - Obesidade grau III: fronteira inferior (IMC = 42.0)
    // peso=121.38, altura=1.70 → IMC ≈ 42.0
    @Test
    public void testeFemininoObesidadeGrauIIIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau III (obesidade mórbida)", calculadora.classificar(121.38, 1.70, 66, "F"));
    }

    // ===================== MASCULINO =====================

    // Teste 1M - Baixo peso: fronteira superior (IMC = 21.9)
    // peso=63.29, altura=1.70 → IMC ≈ 21.9
    @Test
    public void testeMasculinoBaixoPesoFronteiraSuperior() {
        Assert.assertEquals("Baixo peso", calculadora.classificar(63.29, 1.70, 66, "M"));
    }

    // Teste 2M - Peso normal: fronteira inferior (IMC = 22.0)
    // peso=63.58, altura=1.70 → IMC ≈ 22.0
    @Test
    public void testeMasculinoPesoNormalFronteiraInferior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(63.58, 1.70, 66, "M"));
    }

    // Teste 3M - Peso normal: fronteira superior (IMC = 27.0)
    // peso=78.03, altura=1.70 → IMC ≈ 27.0
    @Test
    public void testeMasculinoPesoNormalFronteiraSuperior() {
        Assert.assertEquals("Peso normal", calculadora.classificar(78.03, 1.70, 66, "M"));
    }

    // Teste 4M - Sobrepeso: fronteira inferior (IMC = 27.1)
    // peso=78.32, altura=1.70 → IMC ≈ 27.1
    @Test
    public void testeMasculinoSobrepesoFronteiraInferior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(78.32, 1.70, 66, "M"));
    }

    // Teste 5M - Sobrepeso: fronteira superior (IMC = 30.0)
    // peso=86.70, altura=1.70 → IMC ≈ 30.0
    @Test
    public void testeMasculinoSobrepesoFronteiraSuperior() {
        Assert.assertEquals("Sobrepeso", calculadora.classificar(86.70, 1.70, 66, "M"));
    }

    // Teste 6M - Obesidade grau I: fronteira inferior (IMC = 30.1)
    // peso=86.99, altura=1.70 → IMC ≈ 30.1
    @Test
    public void testeMasculinoObesidadeGrauIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(86.99, 1.70, 66, "M"));
    }

    // Teste 7M - Obesidade grau I: fronteira superior (IMC = 35.0)
    // peso=101.15, altura=1.70 → IMC ≈ 35.0
    @Test
    public void testeMasculinoObesidadeGrauIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau I", calculadora.classificar(101.15, 1.70, 66, "M"));
    }

    // Teste 8M - Obesidade grau II: fronteira inferior (IMC = 35.1)
    // peso=101.44, altura=1.70 → IMC ≈ 35.1
    @Test
    public void testeMasculinoObesidadeGrauIIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(101.44, 1.70, 66, "M"));
    }

    // Teste 9M - Obesidade grau II: fronteira superior (IMC = 39.9)
    // peso=115.28, altura=1.70 → IMC ≈ 39.9
    @Test
    public void testeMasculinoObesidadeGrauIIFronteiraSuperior() {
        Assert.assertEquals("Obesidade grau II", calculadora.classificar(115.28, 1.70, 66, "M"));
    }

    // Teste 10M - Obesidade grau III: fronteira inferior (IMC = 40.0)
    // peso=115.60, altura=1.70 → IMC ≈ 40.0 (maior que 39.9)
    @Test
    public void testeMasculinoObesidadeGrauIIIFronteiraInferior() {
        Assert.assertEquals("Obesidade grau III (obesidade mórbida)", calculadora.classificar(115.60, 1.70, 66, "M"));
    }
}