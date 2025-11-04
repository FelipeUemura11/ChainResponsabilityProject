package br.com.padroes.chain.handler.impl;

import br.com.padroes.chain.handler.Handler;

public class HandlerA extends Handler {

    @Override
    protected boolean podeProcessar(String requisicao) {
        return requisicao != null && requisicao.startsWith("A");
    }

    @Override
    protected boolean processarRequisicao(String requisicao) {
        System.out.println("HandlerA processou: " + requisicao);
        return true;
    }
}
