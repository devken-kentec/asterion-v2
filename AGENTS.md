# Diretrizes do Repositório

## Estrutura do Projeto

Esta aplicação Java 17 usa Spring Boot e Maven. O código de produção fica em `src/main/java/br/com/kentec/asterion`, organizado por responsabilidade: `controller` para endpoints HTTP, `service` para regras de negócio, `repository` para persistência, `domain` para entidades, `DTO` para objetos de transferência e `configuration`/`util` para recursos compartilhados. Os arquivos de configuração ficam em `src/main/resources`. Os testes devem seguir o mesmo caminho de pacotes em `src/test/java`. Não edite como código-fonte os arquivos gerados em `target/` nem os arquivos compilados em `bin/`.

## Compilação, Testes e Execução

Use o Maven Wrapper para manter a versão do Maven consistente:

- `./mvnw clean package` (Windows: `mvnw.cmd clean package`) compila, executa os testes e empacota a aplicação.
- `./mvnw test` executa a suíte de testes.
- `./mvnw spring-boot:run` inicia a aplicação localmente.

A aplicação usa MySQL em tempo de execução. Antes de iniciá-la, configure um banco acessível e os parâmetros de conexão necessários no perfil Spring ativo. Não inclua credenciais no repositório.

## Estilo de Código e Nomenclatura

Siga o estilo Java existente: indentação de quatro espaços, um tipo público por arquivo e nomes de pacotes em minúsculas. Use `UpperCamelCase` para classes e `lowerCamelCase` para métodos e campos. Mantenha sufixos descritivos já adotados, como `Controller`, `Service`, `Repository` e `DTO`. Deixe os controllers responsáveis pelo tratamento de requisições e respostas; mantenha as regras de negócio nos services. O `pom.xml` não configura formatador ou linter; siga o padrão dos arquivos próximos.

## Testes

Os testes usam JUnit 5 e os recursos de teste do Spring Boot. Nomeie as classes de teste com o sufixo `Tests` e os métodos de acordo com o comportamento verificado. A suíte atual inclui um teste de inicialização do contexto; adicione testes específicos para novas regras de serviço e comportamentos de endpoints. Execute `./mvnw test` antes de enviar alterações. Não há percentual mínimo de cobertura configurado.

## Commits e Pull Requests

O histórico recente contém mensagens curtas e informais, inclusive em português, sem um padrão consistente. Escreva um resumo conciso e direto da alteração; use um escopo quando ajudar na leitura, por exemplo: `service: validar datas do período`. Pull requests devem explicar as mudanças de comportamento, informar impactos em configuração ou banco de dados, incluir links para issues relacionadas quando disponíveis e registrar os testes executados. Inclua capturas de tela para mudanças visíveis na interface.
