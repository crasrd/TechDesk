# TechDesk

Sistema de chamados de suporte técnico em Java. Pelo terminal, você pode cadastrar usuários, abrir chamados com diferentes prioridades, atribuir técnicos e acompanhar quantos atendimentos foram resolvidos.

## Executar no VS Code

1. Abra a pasta que contém este README e a pasta `src`.
2. Use o **JDK 21** (versão testada) e instale o **Extension Pack for Java** no VS Code.
3. Abra [App.java](src/Model/App.java) e clique em **Run** acima do método `main`.
4. No terminal integrado, digite o número da opção desejada e pressione Enter.

Também é possível compilar e executar pelo terminal, na pasta deste README, com o JDK no `PATH`.

```powershell
javac -encoding UTF-8 -d bin -sourcepath src src/Model/App.java
java -cp bin Model.App
```

## Primeiro atendimento

Experimente este fluxo em uma sessão nova. Os números na primeira coluna correspondem ao menu principal.

| Opção | O que fazer |
| --- | --- |
| 1 · Cadastrar usuário | Escolha **3 – Solicitante**. Informe o ID `10`, o nome `Ana` e o setor `RH`. |
| 1 · Cadastrar usuário | Escolha **1 – Técnico**. Informe o ID `20`, o nome `Leo` e a especialidade `Redes`. |
| 3 · Abrir chamado | Informe o solicitante `10`, o título `Sem internet`, a descrição `Falha no Wi-Fi` e a prioridade **3 – Alta**. Anote o ID gerado. |
| 6 · Atribuir técnico | Digite o ID do chamado e depois `20`. O status muda para `EM_ATENDIMENTO`. |
| 5 · Alterar status | Digite o ID do chamado e escolha **3 – Resolvido**. |
| 9 · Gerar relatório | Confira o resultado esperado de **2 usuários, 1 chamado e 1 resolvido**. |

Para consultar os cadastros, use **2** para listar usuários, **4** para listar chamados ou **7** para buscar um chamado pelo ID. A opção **8** remove um chamado e **0** encerra o programa.

> **Ao encerrar, os cadastros e chamados são perdidos.** O sistema mantém os dados em memória. O arquivo `log_execucao.txt`, criado na pasta de execução, registra eventos e erros, mas não restaura a sessão.

## Organização do código

- [Model](src/Model/) contém o menu, a classe `Chamado`, os tipos de status e prioridade e a hierarquia de usuários. `Tecnico`, `Gerente` e `Solicitante` herdam de `Usuario` e implementam sua própria versão de `exibirInformacoes()`.
- [SistemaChamados.java](src/Service/SistemaChamados.java) gerencia usuários e chamados, valida mudanças de status e gera o relatório.
- [Logger.java](src/Util/Logger.java) grava eventos com data e hora.
