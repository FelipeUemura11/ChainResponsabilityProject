package br.com.padroes.chain.handler;

/**
 * Interface abstrata que define o contrato para os handlers da cadeia de responsabilidades.
 * Cada handler pode processar uma requisição ou passá-la para o próximo handler.
 */
public abstract class Handler {
    protected Handler proximoHandler;

    public Handler setProximo(Handler handler) {
        this.proximoHandler = handler;
        return handler;
    }

    public boolean processar(String requisicao) {
        if (podeProcessar(requisicao)) {
            return processarRequisicao(requisicao);
        } else if (proximoHandler != null) {
            return proximoHandler.processar(requisicao);
        }
        return false;
    }

    protected abstract boolean podeProcessar(String requisicao);
    protected abstract boolean processarRequisicao(String requisicao);
}
