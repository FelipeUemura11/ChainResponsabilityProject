package br.com.padroes.chain;

import br.com.padroes.chain.handler.Handler;
import br.com.padroes.chain.handler.impl.HandlerA;
import br.com.padroes.chain.handler.impl.HandlerB;
import br.com.padroes.chain.handler.impl.HandlerC;
import br.com.padroes.chain.handler.impl.HandlerDefault;

public class ChainProcessor {
    
    private Handler primeiroHandler;

    private ChainProcessor() {
        construirCadeia();
    }

    public static ChainProcessor criar() {
        return new ChainProcessor();
    }
    private void construirCadeia() {
        Handler handlerA = new HandlerA();
        Handler handlerB = new HandlerB();
        Handler handlerC = new HandlerC();
        Handler handlerDefault = new HandlerDefault();
        primeiroHandler = handlerA;
        handlerA.setProximo(handlerB);
        handlerB.setProximo(handlerC);
        handlerC.setProximo(handlerDefault);
    }

    public boolean processar(String requisicao) {
        if (primeiroHandler == null) {
            throw new IllegalStateException("Cadeia de responsabilidades não foi inicializada");
        }
        return primeiroHandler.processar(requisicao);
    }
}
