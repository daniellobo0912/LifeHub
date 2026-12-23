# Módulo: Tarefas

## 1. Descrição

O módulo de Tarefas permite que o usuário registre, organize e acompanhe suas atividades, com prazo opcional, prioridade e status.

Seus dados também alimentam o Dashboard, como tarefas pendentes, atrasadas e concluídas.

## 2. Funcionalidades

### Versão 1

#### TAR01 — Criar tarefa
Cadastrar uma tarefa com título, descrição, prazo e prioridade.

#### TAR02 — Listar tarefas
Exibir as tarefas cadastradas pelo usuário.

#### TAR03 — Editar tarefa
Alterar os dados de uma tarefa existente.

#### TAR04 — Excluir tarefa
Excluir uma tarefa de forma definitiva, após confirmação do usuário.

#### TAR05 — Concluir e reabrir tarefa
Marcar uma tarefa como concluída ou reabrir uma tarefa já concluída.

#### TAR06 — Filtrar tarefas
Filtrar por status, prioridade e prazo, permitindo combinar os filtros e buscar tarefas sem prazo.

#### TAR07 — Identificar tarefas atrasadas
Exibir as tarefas que passaram do prazo e ainda não foram concluídas.

### Versões futuras

- **TAR08 — Categorias:** organizar tarefas por categorias, podendo uma tarefa ter várias.
- **TAR09 — Subtarefas:** dividir uma tarefa em partes menores.
- **TAR10 — Tarefas recorrentes:** repetir tarefas automaticamente, como toda segunda-feira.

## 3. Regras de negócio

- **RN01:** o título é obrigatório e tem no máximo 100 caracteres.
- **RN02:** toda tarefa nova começa com o status pendente.
- **RN03:** ao concluir uma tarefa, o sistema registra a data de conclusão. Ao reabri-la, essa data é apagada. O prazo não muda em nenhum dos casos.
- **RN04:** ao criar a tarefa ou alterar o prazo, a data não pode ser anterior à atual.
- **RN05:** uma tarefa está atrasada quando tem prazo, o prazo é anterior à data atual e ela não foi concluída.

## 4. Dados da tarefa

| Campo | Obrigatório | Observação |
|---|---|---|
| Título | Sim | Até 100 caracteres |
| Descrição | Não | Até 500 caracteres |
| Prazo | Não | Somente data, sem hora |
| Prioridade | Sim | `BAIXA`, `MEDIA` (padrão) ou `ALTA` |
| Status | Sim | `PENDENTE` (padrão), `EM_ANDAMENTO` ou `CONCLUIDO` |
| Data de conclusão | Não | Preenchida pelo sistema |
| Usuário | Sim | Dono da tarefa |

## 5. Observações

- "Atrasada" não é um status gravado no banco: é calculada na consulta, conforme a RN05.
- Tarefas sem prazo nunca são consideradas atrasadas.
- Atividades com hora marcada pertencem ao módulo de Compromissos.

## 6. Status

**Escopo inicial do módulo definido.**
