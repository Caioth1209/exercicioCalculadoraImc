import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TesteCalculadoraCriancaImc {

    CalculadoraCriancaImc calculadora;

    // Altura fixa 1.70m para todos os testes

    @Before
    public void setup() {
        calculadora = new CalculadoraCriancaImc();
    }

    // ========================================================
    // MENINOS
    // ========================================================

    // --- Meninos - Idade 2 (P5=14.8, P85=18.2, P95=19.2) ---

    @Test
    public void testeMeninoIdade2BaixoPeso() {
        // IMC = 14.8 - 0.01 = 14.79 → peso = 14.79 * 2.89 = 42.74
        Assert.assertEquals("Baixo peso", calculadora.classificar(42.74, 1.70, 2, "M"));
    }

    @Test
    public void testeMeninoIdade2PesoNormalFronteiraInferior() {
        // IMC = 14.8 → peso = 14.8 * 2.89 = 42.77
        Assert.assertEquals("Peso normal", calculadora.classificar(42.77, 1.70, 2, "M"));
    }

    @Test
    public void testeMeninoIdade2PesoNormalFronteiraSuperior() {
        // IMC = 18.2 → peso = 18.2 * 2.89 = 52.60
        Assert.assertEquals("Peso normal", calculadora.classificar(52.60, 1.70, 2, "M"));
    }

    @Test
    public void testeMeninoIdade2SobrepesoFronteiraInferior() {
        // IMC = 18.21 → peso = 18.21 * 2.89 = 52.63
        Assert.assertEquals("Sobrepeso", calculadora.classificar(52.63, 1.70, 2, "M"));
    }

    @Test
    public void testeMeninoIdade2SobrepesoFronteiraSuperior() {
        // IMC = 19.2 → peso = 19.2 * 2.89 = 55.49
        Assert.assertEquals("Sobrepeso", calculadora.classificar(55.49, 1.70, 2, "M"));
    }

    @Test
    public void testeMeninoIdade2Obesidade() {
        // IMC = 19.21 → peso = 19.21 * 2.89 = 55.52
        Assert.assertEquals("Obesidade", calculadora.classificar(55.52, 1.70, 2, "M"));
    }

    // --- Meninos - Idade 4 (P5=13.8, P85=17.0, P95=17.8) ---

    @Test
    public void testeMeninoIdade4BaixoPeso() {
        // IMC = 13.79 → peso = 13.79 * 2.89 = 39.85
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.85, 1.70, 4, "M"));
    }

    @Test
    public void testeMeninoIdade4PesoNormalFronteiraInferior() {
        // IMC = 13.8 → peso = 13.8 * 2.89 = 39.88
        Assert.assertEquals("Peso normal", calculadora.classificar(39.88, 1.70, 4, "M"));
    }

    @Test
    public void testeMeninoIdade4PesoNormalFronteiraSuperior() {
        // IMC = 17.0 → peso = 17.0 * 2.89 = 49.13
        Assert.assertEquals("Peso normal", calculadora.classificar(49.13, 1.70, 4, "M"));
    }

    @Test
    public void testeMeninoIdade4SobrepesoFronteiraInferior() {
        // IMC = 17.01 → peso = 17.01 * 2.89 = 49.16
        Assert.assertEquals("Sobrepeso", calculadora.classificar(49.16, 1.70, 4, "M"));
    }

    @Test
    public void testeMeninoIdade4SobrepesoFronteiraSuperior() {
        // IMC = 17.8 → peso = 17.8 * 2.89 = 51.44
        Assert.assertEquals("Sobrepeso", calculadora.classificar(51.44, 1.70, 4, "M"));
    }

    @Test
    public void testeMeninoIdade4Obesidade() {
        // IMC = 17.81 → peso = 17.81 * 2.89 = 51.47
        Assert.assertEquals("Obesidade", calculadora.classificar(51.47, 1.70, 4, "M"));
    }

    // --- Meninos - Idade 6 (P5=13.8, P85=17.0, P95=18.4) ---

    @Test
    public void testeMeninoIdade6BaixoPeso() {
        // IMC = 13.79 → peso = 39.85
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.85, 1.70, 6, "M"));
    }

    @Test
    public void testeMeninoIdade6PesoNormalFronteiraInferior() {
        // IMC = 13.8 → peso = 39.88
        Assert.assertEquals("Peso normal", calculadora.classificar(39.88, 1.70, 6, "M"));
    }

    @Test
    public void testeMeninoIdade6PesoNormalFronteiraSuperior() {
        // IMC = 17.0 → peso = 49.13
        Assert.assertEquals("Peso normal", calculadora.classificar(49.13, 1.70, 6, "M"));
    }

    @Test
    public void testeMeninoIdade6SobrepesoFronteiraInferior() {
        // IMC = 17.01 → peso = 49.16
        Assert.assertEquals("Sobrepeso", calculadora.classificar(49.16, 1.70, 6, "M"));
    }

    @Test
    public void testeMeninoIdade6SobrepesoFronteiraSuperior() {
        // IMC = 18.4 → peso = 18.4 * 2.89 = 53.18
        Assert.assertEquals("Sobrepeso", calculadora.classificar(53.18, 1.70, 6, "M"));
    }

    @Test
    public void testeMeninoIdade6Obesidade() {
        // IMC = 18.41 → peso = 53.20
        Assert.assertEquals("Obesidade", calculadora.classificar(53.20, 1.70, 6, "M"));
    }

    // --- Meninos - Idade 8 (P5=13.8, P85=17.8, P95=20.0) ---

    @Test
    public void testeMeninoIdade8BaixoPeso() {
        // IMC = 13.79 → peso = 39.85
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.85, 1.70, 8, "M"));
    }

    @Test
    public void testeMeninoIdade8PesoNormalFronteiraInferior() {
        // IMC = 13.8 → peso = 39.88
        Assert.assertEquals("Peso normal", calculadora.classificar(39.88, 1.70, 8, "M"));
    }

    @Test
    public void testeMeninoIdade8PesoNormalFronteiraSuperior() {
        // IMC = 17.8 → peso = 51.44
        Assert.assertEquals("Peso normal", calculadora.classificar(51.44, 1.70, 8, "M"));
    }

    @Test
    public void testeMeninoIdade8SobrepesoFronteiraInferior() {
        // IMC = 17.81 → peso = 51.47
        Assert.assertEquals("Sobrepeso", calculadora.classificar(51.47, 1.70, 8, "M"));
    }

    @Test
    public void testeMeninoIdade8SobrepesoFronteiraSuperior() {
        // IMC = 20.0 → peso = 20.0 * 2.89 = 57.80
        Assert.assertEquals("Sobrepeso", calculadora.classificar(57.80, 1.70, 8, "M"));
    }

    @Test
    public void testeMeninoIdade8Obesidade() {
        // IMC = 20.01 → peso = 57.83
        Assert.assertEquals("Obesidade", calculadora.classificar(57.83, 1.70, 8, "M"));
    }

    // --- Meninos - Idade 10 (P5=14.2, P85=19.4, P95=22.0) ---

    @Test
    public void testeMeninoIdade10BaixoPeso() {
        // IMC = 14.19 → peso = 14.19 * 2.89 = 41.01
        Assert.assertEquals("Baixo peso", calculadora.classificar(41.01, 1.70, 10, "M"));
    }

    @Test
    public void testeMeninoIdade10PesoNormalFronteiraInferior() {
        // IMC = 14.2 → peso = 14.2 * 2.89 = 41.04
        Assert.assertEquals("Peso normal", calculadora.classificar(41.04, 1.70, 10, "M"));
    }

    @Test
    public void testeMeninoIdade10PesoNormalFronteiraSuperior() {
        // IMC = 19.4 → peso = 19.4 * 2.89 = 56.07
        Assert.assertEquals("Peso normal", calculadora.classificar(56.07, 1.70, 10, "M"));
    }

    @Test
    public void testeMeninoIdade10SobrepesoFronteiraInferior() {
        // IMC = 19.41 → peso = 56.09
        Assert.assertEquals("Sobrepeso", calculadora.classificar(56.09, 1.70, 10, "M"));
    }

    @Test
    public void testeMeninoIdade10SobrepesoFronteiraSuperior() {
        // IMC = 22.0 → peso = 22.0 * 2.89 = 63.58
        Assert.assertEquals("Sobrepeso", calculadora.classificar(63.58, 1.70, 10, "M"));
    }

    @Test
    public void testeMeninoIdade10Obesidade() {
        // IMC = 22.01 → peso = 63.61
        Assert.assertEquals("Obesidade", calculadora.classificar(63.61, 1.70, 10, "M"));
    }

    // ========================================================
    // MENINAS
    // ========================================================

    // --- Meninas - Idade 2 (P5=14.2, P85=18.0, P95=19.2) ---

    @Test
    public void testeMeninaIdade2BaixoPeso() {
        // IMC = 14.19 → peso = 41.01
        Assert.assertEquals("Baixo peso", calculadora.classificar(41.01, 1.70, 2, "F"));
    }

    @Test
    public void testeMeninaIdade2PesoNormalFronteiraInferior() {
        // IMC = 14.2 → peso = 41.04
        Assert.assertEquals("Peso normal", calculadora.classificar(41.04, 1.70, 2, "F"));
    }

    @Test
    public void testeMeninaIdade2PesoNormalFronteiraSuperior() {
        // IMC = 18.0 → peso = 18.0 * 2.89 = 52.02
        Assert.assertEquals("Peso normal", calculadora.classificar(52.02, 1.70, 2, "F"));
    }

    @Test
    public void testeMeninaIdade2SobrepesoFronteiraInferior() {
        // IMC = 18.01 → peso = 52.05
        Assert.assertEquals("Sobrepeso", calculadora.classificar(52.05, 1.70, 2, "F"));
    }

    @Test
    public void testeMeninaIdade2SobrepesoFronteiraSuperior() {
        // IMC = 19.2 → peso = 55.49
        Assert.assertEquals("Sobrepeso", calculadora.classificar(55.49, 1.70, 2, "F"));
    }

    @Test
    public void testeMeninaIdade2Obesidade() {
        // IMC = 19.21 → peso = 55.52
        Assert.assertEquals("Obesidade", calculadora.classificar(55.52, 1.70, 2, "F"));
    }

    // --- Meninas - Idade 4 (P5=13.8, P85=16.8, P95=18.0) ---

    @Test
    public void testeMeninaIdade4BaixoPeso() {
        // IMC = 13.79 → peso = 39.85
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.85, 1.70, 4, "F"));
    }

    @Test
    public void testeMeninaIdade4PesoNormalFronteiraInferior() {
        // IMC = 13.8 → peso = 39.88
        Assert.assertEquals("Peso normal", calculadora.classificar(39.88, 1.70, 4, "F"));
    }

    @Test
    public void testeMeninaIdade4PesoNormalFronteiraSuperior() {
        // IMC = 16.8 → peso = 16.8 * 2.89 = 48.55
        Assert.assertEquals("Peso normal", calculadora.classificar(48.55, 1.70, 4, "F"));
    }

    @Test
    public void testeMeninaIdade4SobrepesoFronteiraInferior() {
        // IMC = 16.81 → peso = 48.58
        Assert.assertEquals("Sobrepeso", calculadora.classificar(48.58, 1.70, 4, "F"));
    }

    @Test
    public void testeMeninaIdade4SobrepesoFronteiraSuperior() {
        // IMC = 18.0 → peso = 52.02
        Assert.assertEquals("Sobrepeso", calculadora.classificar(52.02, 1.70, 4, "F"));
    }

    @Test
    public void testeMeninaIdade4Obesidade() {
        // IMC = 18.01 → peso = 52.05
        Assert.assertEquals("Obesidade", calculadora.classificar(52.05, 1.70, 4, "F"));
    }

    // --- Meninas - Idade 6 (P5=13.6, P85=17.0, P95=18.8) ---

    @Test
    public void testeMeninaIdade6BaixoPeso() {
        // IMC = 13.59 → peso = 13.59 * 2.89 = 39.27
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.27, 1.70, 6, "F"));
    }

    @Test
    public void testeMeninaIdade6PesoNormalFronteiraInferior() {
        // IMC = 13.6 → peso = 13.6 * 2.89 = 39.30
        Assert.assertEquals("Peso normal", calculadora.classificar(39.30, 1.70, 6, "F"));
    }

    @Test
    public void testeMeninaIdade6PesoNormalFronteiraSuperior() {
        // IMC = 17.0 → peso = 49.13
        Assert.assertEquals("Peso normal", calculadora.classificar(49.13, 1.70, 6, "F"));
    }

    @Test
    public void testeMeninaIdade6SobrepesoFronteiraInferior() {
        // IMC = 17.01 → peso = 49.16
        Assert.assertEquals("Sobrepeso", calculadora.classificar(49.16, 1.70, 6, "F"));
    }

    @Test
    public void testeMeninaIdade6SobrepesoFronteiraSuperior() {
        // IMC = 18.8 → peso = 18.8 * 2.89 = 54.33
        Assert.assertEquals("Sobrepeso", calculadora.classificar(54.33, 1.70, 6, "F"));
    }

    @Test
    public void testeMeninaIdade6Obesidade() {
        // IMC = 18.81 → peso = 54.36
        Assert.assertEquals("Obesidade", calculadora.classificar(54.36, 1.70, 6, "F"));
    }

    // --- Meninas - Idade 8 (P5=13.8, P85=18.2, P95=20.6) ---

    @Test
    public void testeMeninaIdade8BaixoPeso() {
        // IMC = 13.79 → peso = 39.85
        Assert.assertEquals("Baixo peso", calculadora.classificar(39.85, 1.70, 8, "F"));
    }

    @Test
    public void testeMeninaIdade8PesoNormalFronteiraInferior() {
        // IMC = 13.8 → peso = 39.88
        Assert.assertEquals("Peso normal", calculadora.classificar(39.88, 1.70, 8, "F"));
    }

    @Test
    public void testeMeninaIdade8PesoNormalFronteiraSuperior() {
        // IMC = 18.2 → peso = 52.60
        Assert.assertEquals("Peso normal", calculadora.classificar(52.60, 1.70, 8, "F"));
    }

    @Test
    public void testeMeninaIdade8SobrepesoFronteiraInferior() {
        // IMC = 18.21 → peso = 52.63
        Assert.assertEquals("Sobrepeso", calculadora.classificar(52.63, 1.70, 8, "F"));
    }

    @Test
    public void testeMeninaIdade8SobrepesoFronteiraSuperior() {
        // IMC = 20.6 → peso = 20.6 * 2.89 = 59.53
        Assert.assertEquals("Sobrepeso", calculadora.classificar(59.53, 1.70, 8, "F"));
    }

    @Test
    public void testeMeninaIdade8Obesidade() {
        // IMC = 20.61 → peso = 59.56
        Assert.assertEquals("Obesidade", calculadora.classificar(59.56, 1.70, 8, "F"));
    }

    // --- Meninas - Idade 10 (P5=14.0, P85=20.0, P95=23.0) ---

    @Test
    public void testeMeninaIdade10BaixoPeso() {
        // IMC = 13.99 → peso = 13.99 * 2.89 = 40.43
        Assert.assertEquals("Baixo peso", calculadora.classificar(40.43, 1.70, 10, "F"));
    }

    @Test
    public void testeMeninaIdade10PesoNormalFronteiraInferior() {
        // IMC = 14.0 → peso = 14.0 * 2.89 = 40.46
        Assert.assertEquals("Peso normal", calculadora.classificar(40.46, 1.70, 10, "F"));
    }

    @Test
    public void testeMeninaIdade10PesoNormalFronteiraSuperior() {
        // IMC = 20.0 → peso = 57.80
        Assert.assertEquals("Peso normal", calculadora.classificar(57.80, 1.70, 10, "F"));
    }

    @Test
    public void testeMeninaIdade10SobrepesoFronteiraInferior() {
        // IMC = 20.01 → peso = 57.83
        Assert.assertEquals("Sobrepeso", calculadora.classificar(57.83, 1.70, 10, "F"));
    }

    @Test
    public void testeMeninaIdade10SobrepesoFronteiraSuperior() {
        // IMC = 23.0 → peso = 23.0 * 2.89 = 66.47
        Assert.assertEquals("Sobrepeso", calculadora.classificar(66.47, 1.70, 10, "F"));
    }

    @Test
    public void testeMeninaIdade10Obesidade() {
        // IMC = 23.01 → peso = 66.50
        Assert.assertEquals("Obesidade", calculadora.classificar(66.50, 1.70, 10, "F"));
    }
}