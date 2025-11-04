package br.com.padroes.chain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ChainProcessorTest {

    private ChainProcessor processor;

    @BeforeEach
    public void setUp() {
        processor = ChainProcessor.criar();
    }

    @Test
    public void testProcessarRequisicaoA() {
        boolean resultado = processor.processar("A123");
        assertTrue(resultado, "A requisição A123 deveria ser processada");
    }

    @Test
    public void testProcessarRequisicaoB() {
        boolean resultado = processor.processar("B456");
        assertTrue(resultado, "A requisição B456 deveria ser processada");
    }

    @Test
    public void testProcessarRequisicaoC() {
        boolean resultado = processor.processar("C789");
        assertTrue(resultado, "A requisição C789 deveria ser processada");
    }

    @Test
    public void testProcessarRequisicaoDesconhecida() {
        boolean resultado = processor.processar("XYZ");
        assertTrue(resultado, "A requisição desconhecida deveria ser processada pelo HandlerDefault");
    }

    @Test
    public void testProcessarRequisicaoNula() {  
        boolean resultado = processor.processar(null);
        assertTrue(resultado, "A requisição nula deveria ser processada pelo HandlerDefault");
    }

    @Test
    public void testProcessarRequisicaoVazia() {
        boolean resultado = processor.processar("");
        assertTrue(resultado, "A requisição vazia deveria ser processada pelo HandlerDefault");
    }

    @Test
    public void testEncapsulamento() {
        ChainProcessor processor1 = ChainProcessor.criar();
        ChainProcessor processor2 = ChainProcessor.criar();
        
        assertNotSame(processor1, processor2, "Cada chamada deve criar uma nova instância");
        
        assertTrue(processor1.processar("A123"));
        assertTrue(processor2.processar("B456"));
    }

    @Test
    public void testSequenciaCadeia() {
        assertTrue(processor.processar("A"));
        assertTrue(processor.processar("B"));
        assertTrue(processor.processar("C"));
        assertTrue(processor.processar("D"));
    }
}
