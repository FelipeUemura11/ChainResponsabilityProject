package br.com.padroes.chain.handler.impl;

import br.com.padroes.chain.handler.Handler;

public class HandlerC extends Handler {

    @Override
    protected boolean podeProcessar(String requisicao) {
        return requisicao != null && requisicao.startsWith("C");
    }

    @Override
    protected boolean processarRequisicao(String requisicao) {
        System.out.println("HandlerC processou: " + requisicao);
        return true;
    }
}
