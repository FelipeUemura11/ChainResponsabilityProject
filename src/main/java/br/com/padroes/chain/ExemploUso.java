package br.com.padroes.chain;

/**
 * Classe de exemplo demonstrando como o programador de borda deve usar o ChainProcessor.
 */
class ExemploUso {

    public static void main(String[] args) {
        ChainProcessor processor = ChainProcessor.criar();

        System.out.println("=== Exemplo de Uso do Chain of Responsibility ===\n");
        System.out.println("1. Processando requisição do tipo A:");
        processor.processar("A123");

        System.out.println("\n2. Processando requisição do tipo B:");
        processor.processar("B456");

        System.out.println("\n3. Processando requisição do tipo C:");
        processor.processar("C789");

        System.out.println("\n4. Processando requisição desconhecida:");
        processor.processar("XYZ");
    }
}
