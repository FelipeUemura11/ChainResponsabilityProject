package br.com.padroes.chain.handler.impl;

import br.com.padroes.chain.handler.Handler;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HandlerTest {

    @Test
    public void testHandlerA() {
        Handler handlerA = new HandlerA();
        
        assertTrue(handlerA.processar("A123"));
        assertFalse(handlerA.processar("B123"));
        assertFalse(handlerA.processar("C123"));
    }

    @Test
    public void testHandlerB() {
        Handler handlerB = new HandlerB();
        
        assertFalse(handlerB.processar("A123"));
        assertTrue(handlerB.processar("B123"));
        assertFalse(handlerB.processar("C123"));
    }

    @Test
    public void testHandlerC() {
        Handler handlerC = new HandlerC();
        
        assertFalse(handlerC.processar("A123"));
        assertFalse(handlerC.processar("B123"));
        assertTrue(handlerC.processar("C123"));
    }

    @Test
    public void testHandlerDefault() {
        Handler handlerDefault = new HandlerDefault();
        assertTrue(handlerDefault.processar("XYZ"));
        assertTrue(handlerDefault.processar(null));
        assertTrue(handlerDefault.processar(""));
    }

    @Test
    public void testCadeiaSimples() {   
        Handler handlerB = new HandlerB();
        
        handlerA.setProximo(handlerB);
        
        assertTrue(handlerA.processar("A123"));
        assertTrue(handlerA.processar("B123"));
        assertFalse(handlerA.processar("C123"));
    }

    @Test
    public void testCadeiaCompleta() {
        Handler handlerA = new HandlerA();
        Handler handlerB = new HandlerB();
        Handler handlerC = new HandlerC();
        Handler handlerDefault = new HandlerDefault();
        
        handlerA.setProximo(handlerB);
        handlerB.setProximo(handlerC);
        handlerC.setProximo(handlerDefault);
        
        assertTrue(handlerA.processar("A123"));
        assertTrue(handlerA.processar("B123"));
        assertTrue(handlerA.processar("C123"));
        assertTrue(handlerA.processar("XYZ"));
    }
}
