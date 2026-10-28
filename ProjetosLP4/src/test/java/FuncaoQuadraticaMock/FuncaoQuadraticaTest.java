package FuncaoQuadraticaMock;

import static org.easymock.EasyMock.*;
import static org.junit.jupiter.api.Assertions.*;

class FuncaoQuadraticaTest {
    @org.junit.jupiter.api.Test
    void deveTestarGetA() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(0.1, 0, 0);
        assertEquals(0.1, funcaoF.getA());
    }

    @org.junit.jupiter.api.Test
    void deveTestarGetB() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0.1, 0);
        assertEquals(0.1, funcaoF.getB());
    }

    @org.junit.jupiter.api.Test
    void deveTestarGetC() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0, 0.1);
        assertEquals(0.1, funcaoF.getC());
    }

    @org.junit.jupiter.api.Test
    void calcularRaizesNaoReais() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0, 0.25);
        Formula formulaDelta = new Formula();
        assertEquals("A função não possui raizes reais", funcaoF.calcularRaizes(formulaDelta));
    }

    @org.junit.jupiter.api.Test
    void calcularRaizReal() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 2, 1);
        Formula formulaDelta = new Formula();
        assertEquals("A função possui duas raizes reais iguais a -1.0", funcaoF.calcularRaizes(formulaDelta));
    }

    @org.junit.jupiter.api.Test
    void calcularRaizesReais() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0, -0.01);
        Formula formulaDelta = new Formula();
        assertEquals("A função possui duas raizes reais 0.1 e -0.1", funcaoF.calcularRaizes(formulaDelta));
    }

    //------------------------------------------------------------------------------------------------------------------

    @org.junit.jupiter.api.Test
    void calcularRaizesNaoReaisMock() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0, 0.25);

        double a = funcaoF.getA();
        double b = funcaoF.getB();
        double c = funcaoF.getC();

        Matematica formulaDeltaMock = createMock(Matematica.class);
        expect(formulaDeltaMock.calcularDelta(a, b, c)).andReturn(-1.00);
        replay(formulaDeltaMock);

        assertEquals("A função não possui raizes reais", funcaoF.calcularRaizes(formulaDeltaMock));
    }

    @org.junit.jupiter.api.Test
    void calcularRaizRealMock() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 2, 1);

        double a = funcaoF.getA();
        double b = funcaoF.getB();
        double c = funcaoF.getC();

        Matematica formulaDeltaMock = createMock(Matematica.class);
        expect(formulaDeltaMock.calcularDelta(a, b, c)).andReturn(0.00);
        replay(formulaDeltaMock);

        assertEquals("A função possui duas raizes reais iguais a -1.0", funcaoF.calcularRaizes(formulaDeltaMock));
    }

    @org.junit.jupiter.api.Test
    void calcularRaizesReaisMock() {
        FuncaoQuadratica funcaoF = new FuncaoQuadratica(1, 0, -0.01);

        double a = funcaoF.getA();
        double b = funcaoF.getB();
        double c = funcaoF.getC();

        Matematica formulaDeltaMock = createMock(Matematica.class);
        expect(formulaDeltaMock.calcularDelta(a, b, c)).andReturn(0.04);
        replay(formulaDeltaMock);

        assertEquals("A função possui duas raizes reais 0.1 e -0.1", funcaoF.calcularRaizes(formulaDeltaMock));
    }
}