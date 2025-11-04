package br.com.padroes.chain.handler.impl;

import br.com.padroes.chain.handler.Handler;

public class HandlerDefault extends Handler {

    @Override
    protected boolean podeProcessar(String requisicao) {
        return true;
    }

    @Override
    protected boolean processarRequisicao(String requisicao) {
        System.out.println("HandlerDefault processou: " + requisicao + " (nenhum handler específico encontrado)");
        return true;
    }
}
