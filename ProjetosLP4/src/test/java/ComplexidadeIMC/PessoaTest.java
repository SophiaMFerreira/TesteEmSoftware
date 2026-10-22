package ComplexidadeIMC;

import static org.junit.jupiter.api.Assertions.*;
import static org.easymock.EasyMock.*;
import org.easymock.*;

class PessoaTest {

    @org.junit.jupiter.api.Test
    public void deveTestarSexoFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        assertEquals("Feminino", pessoa.getSexo());
    }

    @org.junit.jupiter.api.Test
    public void deveTestarSexoMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        assertEquals("Masculino", pessoa.getSexo());
    }

    @org.junit.jupiter.api.Test
    public void deveTestarSexoException() {
        Pessoa pessoa = new Pessoa();
        try{
            pessoa.setSexo("Masc");
        } catch (Exception e) {
            assertEquals("Sexo desconhecido", e.getMessage());
        }
    }

    @org.junit.jupiter.api.Test
    public void deveTestarAltura() {
        Pessoa pessoa = new Pessoa();
        pessoa.setAltura(0.001);
        assertEquals(0.001, pessoa.getAltura());
    }

    @org.junit.jupiter.api.Test
    public void deveTestarAlturaException() {
        Pessoa pessoa = new Pessoa();
        try{
            pessoa.setAltura(0);
        } catch (Exception e) {
            assertEquals("Altura deve ser maior que 0", e.getMessage());
        }
    }

    @org.junit.jupiter.api.Test
    public void deveTestarPeso() {
        Pessoa pessoa = new Pessoa();
        pessoa.setPeso(0.001);
        assertEquals(0.001, pessoa.getPeso());
    }

    @org.junit.jupiter.api.Test
    public void deveTestarPesoException() {
        Pessoa pessoa = new Pessoa();
        try{
            pessoa.setPeso(0);
        } catch (Exception e) {
            assertEquals("Peso deve ser maior que 0", e.getMessage());
        }
    }

    //--------------------------------------------

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAbaixoPesoFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        pessoa.setPeso(19.09);
        pessoa.setAltura(1);

        assertEquals("abaixo do peso", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAbaixoPesoMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        pessoa.setPeso(20.69);
        pessoa.setAltura(1);

        assertEquals("abaixo do peso", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcPesoNormalFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        pessoa.setPeso(25.79);
        pessoa.setAltura(1);

        assertEquals("no peso normal", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcPesoNormalMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        pessoa.setPeso(26.39);
        pessoa.setAltura(1);

        assertEquals("no peso normal", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcMarginalmenteAcimaPesoFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        pessoa.setPeso(26.29);
        pessoa.setAltura(1);

        assertEquals("marginalmente acima do peso", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcMarginalmenteAcimaPesoMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        pessoa.setPeso(27.79);
        pessoa.setAltura(1);

        assertEquals("marginalmente acima do peso", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAcimaPesoFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        pessoa.setPeso(32.29);
        pessoa.setAltura(1);

        assertEquals("acima do peso ideal", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAcimaPesoMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        pessoa.setPeso(31.09);
        pessoa.setAltura(1);

        assertEquals("acima do peso ideal", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcObesoFeminino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Feminino");
        pessoa.setPeso(32.3);
        pessoa.setAltura(1);

        assertEquals("obeso", pessoa.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcObesoMasculino() {
        Pessoa pessoa = new Pessoa();
        pessoa.setSexo("Masculino");
        pessoa.setPeso(31.1);
        pessoa.setAltura(1);

        assertEquals("obeso", pessoa.calcularImc());
    }

    //--------------------------------------------

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAbaixoPesoMock() {
        ImcMock imcMock = createMock(ImcMock.class);
        expect(imcMock.calcularImc()).andReturn("abaixo do peso");
        replay(imcMock);

        assertEquals("abaixo do peso", imcMock.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcPesoNormalMock() {
        ImcMock imcMock = createMock(ImcMock.class);
        expect(imcMock.calcularImc()).andReturn("no peso normal");
        replay(imcMock);

        assertEquals("no peso normal", imcMock.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcMarginalmenteAcimaPesoMock() {
        ImcMock imcMock = createMock(ImcMock.class);
        expect(imcMock.calcularImc()).andReturn("marginalmente acima do peso");
        replay(imcMock);
        assertEquals("marginalmente acima do peso", imcMock.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcAcimaPesoMock() {
        ImcMock imcMock = createMock(ImcMock.class);
        expect(imcMock.calcularImc()).andReturn("acima do peso ideal");
        replay(imcMock);

        assertEquals("acima do peso ideal", imcMock.calcularImc());
    }

    @org.junit.jupiter.api.Test
    public void deveCalcularImcObesoMock() {
        ImcMock imcMock = createMock(ImcMock.class);
        expect(imcMock.calcularImc()).andReturn("obeso");
        replay(imcMock);

        assertEquals("obeso", imcMock.calcularImc());
    }
}