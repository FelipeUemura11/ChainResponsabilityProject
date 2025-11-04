package br.com.padroes.chain.handler.impl;

import br.com.padroes.chain.handler.Handler;

public class HandlerB extends Handler {

    @Override
    protected boolean podeProcessar(String requisicao) {
        return requisicao != null && requisicao.startsWith("B");
    }

    @Override
    protected boolean processarRequisicao(String requisicao) {
        System.out.println("HandlerB processou: " + requisicao);
        return true;
    }
}
