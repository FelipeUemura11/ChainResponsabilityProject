# Chain of Responsibility Pattern - Implementação Encapsulada

Demonstrar uma implementação do Chain of Responsibility onde:
- O programador de borda **só precisa conhecer a classe de nível mais alto** (`ChainProcessor`)
- O programador **não precisa se preocupar** com:
  - A sequência do encadeamento
  - A construção dos objetos concretos da cadeia
  - Os detalhes de implementação dos handlers

### Classes Principais

#### 1. `ChainProcessor` (Classe de Nível Mais Alto)
- **Única classe pública** que o programador de borda precisa conhecer
- Encapsula toda a construção e configuração da cadeia
- Oferece método estático `criar()` para instanciação
- Método público `processar(String requisicao)` para processar requisições

#### 2. `Handler` (Classe Abstrata)
- Define o contrato para todos os handlers
- Gerencia o encadeamento entre handlers
- Implementa o método `processar()` que percorre a cadeia

#### 3. Handlers Concretos
- `HandlerA`: Processa requisições que começam com "A"
- `HandlerB`: Processa requisições que começam com "B"
- `HandlerC`: Processa requisições que começam com "C"
- `HandlerDefault`: Processa requisições que não foram processadas por nenhum outro handler

## Conceitos do Padrão Chain of Responsibility

O Chain of Responsibility é um padrão comportamental que permite passar uma requisição ao longo de uma cadeia de handlers. Cada handler decide se processa a requisição ou a passa para o próximo handler na cadeia.

### Quando usar:
- Quando há múltiplos objetos que podem processar uma requisição
- Quando você quer especificar os handlers dinamicamente
- Quando você quer evitar acoplamento entre o remetente e os handlers
