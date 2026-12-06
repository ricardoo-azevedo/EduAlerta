# EduAlerta

**Sistema de monitoramento de frequência escolar e identificação de risco de evasão.**

O EduAlerta é uma aplicação web desenvolvida para apoiar instituições de ensino no acompanhamento da frequência escolar e na identificação antecipada de situações que podem indicar risco de evasão. A plataforma reúne informações de alunos, turmas, matrículas, períodos letivos, frequência, alertas e intervenções em um único sistema.

A solução permite acompanhar a trajetória escolar dos alunos, registrar aulas realizadas e faltas, calcular indicadores de frequência, classificar situações de risco e organizar as ações realizadas pela instituição. Também oferece recursos para gerenciar responsáveis, enviar notificações por e-mail, registrar encaminhamentos e consultar relatórios individuais.

O sistema utiliza autenticação pelo Supabase Auth, controle de acesso por perfil e uma API REST para centralizar as regras de negócio e a persistência dos dados. A interface web integra os recursos disponíveis e apresenta indicadores consolidados para apoiar o acompanhamento da rotina escolar.

## Integrantes do projeto

- José Ricardo
- Francileidy Conceição
- Adrielly Kauany
- Itamar Kauan
- Pedro Cauã Vicente
- Miguel Azevedo

## Objetivos do projeto

- Centralizar o gerenciamento de alunos, turmas, matrículas e períodos letivos.
- Facilitar o registro e a consulta da frequência escolar, distinguindo faltas justificadas e não justificadas.
- Calcular a frequência acumulada e identificar alunos que atingem faixas de risco.
- Gerar e atualizar alertas por aluno e período letivo, permitindo a consulta e a resolução manual.
- Apoiar o acompanhamento das situações identificadas por meio do registro de intervenções.
- Manter os dados dos responsáveis associados aos alunos e permitir o envio de notificações por e-mail.
- Registrar encaminhamentos relacionados aos alertas e acompanhar sua situação.
- Disponibilizar relatórios individuais com o histórico escolar e os registros relacionados ao acompanhamento do aluno.
- Aplicar autenticação e permissões de acesso adequadas aos usuários da instituição.

## Funcionalidades do sistema

### Gestão escolar e de usuários

O sistema permite autenticar usuários por meio do Supabase Auth e validar sua identidade na aplicação. Os perfis disponíveis são `ADM` e `SECRETARIA`. Conforme as permissões de cada perfil, é possível consultar usuários, cadastrar contas de secretaria, atualizar dados e ativar ou desativar contas.

A gestão escolar contempla o cadastro, a consulta, a edição e a alteração de status de alunos, turmas e períodos letivos. O gerenciamento de matrículas permite registrar vínculos entre alunos e turmas, consultar o histórico escolar, encerrar matrículas e realizar transferências sem perder os vínculos anteriores.

### Frequência escolar

A frequência é organizada por fechamentos semanais associados a uma turma e a um período letivo. Cada fechamento reúne os dias da semana e as quantidades de aulas realizadas. Para cada matrícula, podem ser registradas faltas não justificadas e justificadas.

O sistema valida os vínculos entre matrícula, turma e semana, verifica se as faltas não ultrapassam as aulas realizadas e impede alterações depois que o fechamento é concluído. Também disponibiliza a consulta da frequência acumulada por matrícula.

### Identificação e acompanhamento de risco

Ao concluir um fechamento semanal, o sistema calcula o percentual de faltas não justificadas por aluno e período letivo e cria ou atualiza o alerta correspondente. A classificação utiliza as faixas `PREVENTIVO` e `CRITICO`. Os alertas podem ser consultados com filtros e resolvidos manualmente por usuários autorizados.

Os acompanhamentos registram intervenções relacionadas a um alerta, incluindo tipo, descrição, resultado, data e usuário responsável. O registro de um acompanhamento é independente da resolução do alerta.

### Responsáveis, notificações e encaminhamentos

A plataforma permite cadastrar responsáveis, atualizar seus dados, alterar seu status e associá-los aos alunos, incluindo a identificação do responsável principal. Usuários autorizados podem iniciar o envio de notificações por e-mail aos responsáveis associados a um alerta. O sistema mantém o histórico dos envios e permite tentar novamente notificações que apresentaram falha.

Também é possível registrar encaminhamentos relacionados aos alertas e atualizar sua situação ao longo do acompanhamento.

### Painel e relatórios

O painel apresenta indicadores de alunos ativos, matrículas ativas, fechamentos concluídos e alertas ativos, além de destacar alertas recentes. Esses indicadores são calculados pela interface a partir dos dados disponibilizados pela API; não há um endpoint específico de dashboard.

Os relatórios individuais consolidam informações do aluno, histórico de matrículas, mudanças de turma, frequência, responsáveis, alertas, notificações, acompanhamentos e encaminhamentos. A interface permite imprimir o relatório ou utilizar a opção do navegador para salvá-lo em PDF.

---

## Perfis e permissões de acesso

O código atual possui dois perfis definidos no enum `Perfil`:

- `ADM`
- `SECRETARIA`

Não existe perfil `PROFESSOR` na implementação atual.

Cada perfil possui permissões específicas, definidas no backend.

| Operação | ADM | SECRETARIA |
|---|:---:|:---:|
| Acessar o sistema | Sim | Sim |
| Consultar a lista de usuários | Sim | Sim |
| Buscar usuários | Sim | Sim |
| Cadastrar novas secretarias | Sim | Não |
| Alterar o nome de outras secretarias | Sim | Não |
| Ativar contas de secretaria | Sim | Não |
| Desativar contas de secretaria | Sim | Não |
| Gerenciar alunos, turmas e matrículas | Sim | Sim |
| Gerenciar períodos letivos | Sim | Sim |
| Registrar e fechar frequências | Sim | Sim |
| Consultar alertas | Sim | Sim |
| Resolver alertas manualmente | Sim | Sim |
| Registrar acompanhamentos | Sim | Sim |

### ADM

O perfil `ADM` é responsável pelo gerenciamento das contas de secretaria.

Suas permissões incluem:

- Cadastrar novos usuários com perfil `SECRETARIA`.
- Consultar e buscar usuários cadastrados.
- Alterar o nome de outras contas `SECRETARIA`.
- Ativar e desativar contas `SECRETARIA`.
- Acessar as funcionalidades gerais do sistema.

As operações administrativas de alteração de nome e status não permitem que o ADM altere a própria conta por esses endpoints.

### SECRETARIA

O perfil `SECRETARIA` possui acesso às funcionalidades operacionais do EduAlerta.

Suas permissões atuais incluem:

- Consultar e buscar usuários cadastrados.
- Gerenciar alunos, turmas e matrículas.
- Gerenciar períodos letivos.
- Registrar e fechar frequências semanais.
- Consultar alertas.
- Resolver alertas manualmente.
- Registrar acompanhamentos e consultar o histórico de intervenções.

A secretaria também pode cadastrar responsáveis, associá-los aos alunos e gerenciar notificações e encaminhamentos relacionados aos alertas.

A secretaria não pode cadastrar novos usuários, alterar o nome de outras secretarias ou modificar o status de suas contas.

### Provisionamento inicial

Não existe cadastro público de usuários.

A primeira conta administrativa é provisionada manualmente no Supabase Auth e vinculada ao registro correspondente na tabela `tb_usuario`, com perfil `ADM`.

O registro local deve possuir o mesmo UUID de identidade do usuário no Supabase Auth, armazenado em `auth_user_id`.

Após esse provisionamento, o ADM pode cadastrar novas contas com perfil `SECRETARIA`.

### Cadastro de secretaria e primeiro acesso

Ao cadastrar uma secretaria:

1. O backend gera uma senha temporária.
2. Cria a identidade do usuário no Supabase Auth.
3. Persiste os dados locais em `tb_usuario`, com perfil `SECRETARIA`.
4. Marca `alterar_senha_obrigatorio` como `true`.
5. Envia a senha temporária por e-mail.
6. Se ocorrer falha durante a persistência local ou o envio do e-mail, o backend tenta excluir a identidade criada no Supabase.

No primeiro acesso, o usuário deve alterar a senha pelo endpoint `PUT /usuarios/me/senha`.

Enquanto `alterarSenhaObrigatorio` estiver ativo, as operações protegidas que utilizam o contexto normal do usuário são bloqueadas. A consulta de `/usuarios/me` e a troca de senha permanecem disponíveis para permitir a conclusão do primeiro acesso.

### Contas desativadas

Uma conta de secretaria desativada não pode realizar login no sistema.

O bloqueio é aplicado no Supabase Auth e também é verificado pelo backend.

Quando o ADM altera o status de uma secretaria, o serviço atualiza o bloqueio correspondente no Supabase Auth e o status do registro local.

Assim, mesmo que o usuário possua um JWT emitido anteriormente, o backend deve rejeitar as requisições quando a conta estiver inativa.

A reativação da conta também é realizada pelo ADM.

A desativação da própria conta pelo endpoint `DELETE /usuarios/me` também desativa a identidade no Supabase Auth e marca o registro local como inativo.

Alunos e responsáveis não possuem acesso autenticado ao sistema na primeira versão.

### Regras gerais de segurança

- Todos os endpoints da API exigem autenticação.
- O token deve ser enviado no cabeçalho `Authorization: Bearer <JWT>`.
- O Spring Security valida o JWT recebido.
- O `UsuarioContext` converte o `sub` do JWT em UUID.
- O UUID é utilizado para localizar o usuário local por `auth_user_id`.
- Contas inativas são bloqueadas.
- A troca obrigatória de senha restringe o acesso às operações comuns até a atualização da credencial.
- As regras de acesso são verificadas pelo backend, independentemente da proteção visual do frontend.
- O CORS atual permite origens `localhost` e `127.0.0.1` com portas variáveis, métodos `GET`, `POST`, `PUT`, `DELETE` e `OPTIONS`, e cabeçalhos `Authorization` e `Content-Type`.

---

## API REST — Endpoints implementados

**Base URL local:** `http://localhost:9000`

Todos os endpoints abaixo exigem JWT válido.

Para as rotas protegidas, envie:

```http
Authorization: Bearer SEU_TOKEN_JWT
Content-Type: application/json
```

A autenticação é realizada diretamente pelo Supabase Auth. O login não corresponde a um endpoint do backend Spring Boot.

Os endpoints e métodos desta seção representam os controllers presentes no backend documentado.

### Usuários — `/usuarios`

| Método | Endpoint | Descrição | Regra de acesso |
|---|---|---|---|
| `POST` | `/usuarios` | Cadastra uma nova secretaria. | Somente `ADM`. |
| `GET` | `/usuarios/me` | Consulta os dados do usuário autenticado. | Usuário autenticado, inclusive durante a troca obrigatória de senha. |
| `PUT` | `/usuarios/me` | Atualiza o nome do próprio usuário. | Usuário autenticado que já concluiu a troca obrigatória de senha. |
| `PUT` | `/usuarios/me/senha` | Atualiza a senha no Supabase Auth. | Usuário autenticado. |
| `DELETE` | `/usuarios/me` | Desativa a própria conta. | Usuário autenticado que já concluiu a troca obrigatória de senha. |
| `GET` | `/usuarios` | Lista os usuários cadastrados. | `ADM` e `SECRETARIA`. |
| `GET` | `/usuarios/buscar?nome={nome}` | Busca usuários por parte do nome, sem diferenciar maiúsculas/minúsculas. | `ADM` e `SECRETARIA`. |
| `PUT` | `/usuarios/{id}/nome` | Altera o nome de uma secretaria. | Somente `ADM`; não permite alterar a própria conta. |
| `PUT` | `/usuarios/{id}/status` | Ativa ou desativa uma secretaria. | Somente `ADM`; não permite alterar a própria conta. |

#### Corpos das requisições

**POST `/usuarios`**

```json
{
  "nome": "Secretaria Exemplo",
  "email": "secretaria@escola.com"
}
```

O backend define o perfil como `SECRETARIA`. O cliente não envia perfil nem senha.

**PUT `/usuarios/me` e PUT `/usuarios/{id}/nome`**

```json
{
  "nome": "Novo Nome"
}
```

**PUT `/usuarios/me/senha`**

```json
{
  "novaSenha": "UmaSenhaForte123"
}
```

A senha deve possuir entre 8 e 72 caracteres.

**PUT `/usuarios/{id}/status`**

```json
{
  "ativo": false
}
```

O endpoint `GET /usuarios/buscar` exige o parâmetro de consulta `nome`.

### Alunos — `/alunos`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/alunos` | Cadastra um aluno. |
| `GET` | `/alunos` | Lista os alunos em ordem crescente de ID. |
| `GET` | `/alunos/{id}` | Consulta um aluno pelo ID. |
| `PUT` | `/alunos/{id}` | Atualiza nome e data de nascimento. |
| `PUT` | `/alunos/{id}/status` | Ativa ou desativa um aluno. |

#### Corpos das requisições

**POST `/alunos`**

```json
{
  "nome": "Nome do Aluno",
  "dataNascimento": "2012-05-20"
}
```

**PUT `/alunos/{id}`**

```json
{
  "nome": "Nome Atualizado",
  "dataNascimento": "2012-05-20"
}
```

**PUT `/alunos/{id}/status`**

```json
{
  "ativo": true
}
```

### Turmas — `/turmas`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/turmas` | Cadastra uma turma. |
| `GET` | `/turmas` | Lista as turmas em ordem crescente de ID. |
| `GET` | `/turmas/{id}` | Consulta uma turma pelo ID. |
| `PUT` | `/turmas/{id}` | Atualiza nome e ano letivo. |
| `PUT` | `/turmas/{id}/status` | Ativa ou desativa uma turma. |

#### Corpos das requisições

**POST `/turmas`**

```json
{
  "nome": "8º Ano A",
  "anoLetivo": 2026
}
```

**PUT `/turmas/{id}`**

```json
{
  "nome": "8º Ano B",
  "anoLetivo": 2026
}
```

**PUT `/turmas/{id}/status`**

```json
{
  "ativo": true
}
```

**Regra do ano letivo:** o backend rejeita o cadastro ou a alteração de uma turma quando `anoLetivo` é anterior ao ano corrente. A regra também é aplicada na atualização quando o ano informado é diferente do ano já registrado.

### Períodos letivos — `/periodos-letivos`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/periodos-letivos` | Cadastra um período letivo. |
| `GET` | `/periodos-letivos` | Lista períodos por ano letivo e semestre, em ordem decrescente. |
| `GET` | `/periodos-letivos/{id}` | Consulta um período letivo pelo ID. |
| `PUT` | `/periodos-letivos/{id}` | Atualiza os dados de um período letivo. |
| `PUT` | `/periodos-letivos/{id}/status` | Ativa ou desativa um período letivo. |

#### Corpos das requisições

**POST `/periodos-letivos`**

```json
{
  "nome": "1º Semestre de 2026",
  "anoLetivo": 2026,
  "numeroSemestre": 1,
  "dataInicio": "2026-02-02",
  "dataFim": "2026-06-30"
}
```

**PUT `/periodos-letivos/{id}`**

```json
{
  "nome": "1º Semestre de 2026",
  "anoLetivo": 2026,
  "numeroSemestre": 1,
  "dataInicio": "2026-02-02",
  "dataFim": "2026-07-05"
}
```

**PUT `/periodos-letivos/{id}/status`**

```json
{
  "ativo": true
}
```

**Validações implementadas:**

- Nome obrigatório.
- Ano letivo positivo.
- Semestre igual a `1` ou `2`.
- Datas obrigatórias.
- Data final igual ou posterior à data inicial.

O código atual não impõe que o ano do período letivo seja o ano corrente ou futuro.

### Matrículas — `/matriculas`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/matriculas` | Cria uma matrícula para um aluno em uma turma. |
| `GET` | `/matriculas` | Lista as matrículas em ordem crescente de ID. |
| `GET` | `/matriculas/{id}` | Consulta uma matrícula pelo ID. |
| `GET` | `/matriculas/aluno/{alunoId}` | Lista o histórico de matrículas de um aluno, da mais recente para a mais antiga. |
| `GET` | `/matriculas/{id}/frequencia-acumulada` | Calcula faltas não justificadas, aulas realizadas e percentual acumulado da matrícula. |
| `PUT` | `/matriculas/{id}/encerramento` | Encerra uma matrícula ativa. |
| `POST` | `/matriculas/{id}/transferencia` | Encerra a matrícula atual e cria outra na turma de destino. |

#### Corpos das requisições

**POST `/matriculas`**

```json
{
  "alunoId": 1,
  "turmaId": 2,
  "dataInicio": "2026-02-02"
}
```

**PUT `/matriculas/{id}/encerramento`**

```json
{
  "dataFim": "2026-06-30"
}
```

**POST `/matriculas/{id}/transferencia`**

```json
{
  "turmaId": 3,
  "dataTransferencia": "2026-07-01"
}
```

**GET `/matriculas/{id}/frequencia-acumulada`**

Não recebe corpo. Retorna os totais utilizados no cálculo da frequência acumulada da matrícula.

Exemplo de resposta:

```json
{
  "matriculaId": 1,
  "alunoId": 1,
  "alunoNome": "Nome do Aluno",
  "faltasNaoJustificadas": 12,
  "aulasRealizadas": 80,
  "percentualFaltas": 15.00
}
```

O exemplo é ilustrativo. O cálculo considera somente faltas não justificadas de fechamentos `FECHADO` associados à turma da matrícula e dentro do intervalo do vínculo. As faltas justificadas não entram no numerador. As aulas realizadas são somadas a partir dos registros diários de fechamentos fechados no intervalo da matrícula. Quando não há aulas contabilizadas, o percentual retornado é zero.

#### Regras implementadas para matrículas

- Só é possível matricular alunos ativos em turmas ativas.
- Uma matrícula nova é criada com status `ATIVA` e sem data final.
- O aluno não pode possuir matrículas com períodos sobrepostos.
- A consulta do histórico de um aluno ordena as matrículas por data de início decrescente e, em caso de empate, por ID decrescente.
- Somente matrículas com status `ATIVA` podem ser encerradas ou transferidas.
- A data de encerramento não pode ser anterior à data de início.
- A data de transferência deve ser posterior à data de início da matrícula atual.
- A turma de destino deve estar ativa e não pode ser a mesma turma da matrícula atual.
- Na transferência, a matrícula anterior termina no dia anterior à transferência e recebe status `ENCERRADA`.
- Uma nova matrícula é criada na turma de destino, com início na data da transferência.
- A implementação utiliza bloqueio pessimista na busca do aluno durante operações de matrícula, para reduzir conflitos simultâneos sobre o histórico do mesmo aluno.

### Fechamentos semanais — `/fechamentos-semanais`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/fechamentos-semanais` | Cria um fechamento semanal em status `RASCUNHO`. |
| `GET` | `/fechamentos-semanais` | Lista fechamentos; aceita filtros opcionais `turmaId` e `periodoLetivoId`. |
| `GET` | `/fechamentos-semanais/{id}` | Consulta um fechamento, incluindo os dias registrados. |
| `POST` | `/fechamentos-semanais/{id}/dias` | Adiciona um dia e sua quantidade de aulas. |
| `PUT` | `/fechamentos-semanais/{id}/dias/{diaId}` | Atualiza um dia do fechamento. |
| `DELETE` | `/fechamentos-semanais/{id}/dias/{diaId}` | Remove um dia do fechamento. |
| `PUT` | `/fechamentos-semanais/{id}/fechar` | Valida os registros e altera o status para `FECHADO`. |

**POST `/fechamentos-semanais`**

```json
{
  "turmaId": 1,
  "periodoLetivoId": 1,
  "dataInicioSemana": "2026-11-16"
}
```

A data inicial deve ser uma segunda-feira. A data final é calculada pelo backend como seis dias depois. A semana precisa ter interseção com o período letivo informado, e não pode existir outro fechamento para a mesma turma, período e data inicial.

**POST `/fechamentos-semanais/{id}/dias` e PUT `/fechamentos-semanais/{id}/dias/{diaId}`**

```json
{
  "data": "2026-11-16",
  "quantidadeAulas": 0
}
```

A quantidade de aulas deve ser maior ou igual a zero. O valor zero é válido para dias sem aula. A data deve pertencer ao intervalo do fechamento e não pode ser repetida dentro da mesma semana.

### Frequências semanais — `/fechamentos-semanais/{fechamentoId}/frequencias`

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/fechamentos-semanais/{fechamentoId}/frequencias` | Registra a frequência de uma matrícula no fechamento. |
| `GET` | `/fechamentos-semanais/{fechamentoId}/frequencias` | Lista as frequências do fechamento. |
| `PUT` | `/fechamentos-semanais/{fechamentoId}/frequencias/{frequenciaId}` | Atualiza as quantidades de faltas. |
| `DELETE` | `/fechamentos-semanais/{fechamentoId}/frequencias/{frequenciaId}` | Remove a frequência enquanto o fechamento estiver em rascunho. |

**POST `/fechamentos-semanais/{fechamentoId}/frequencias`**

```json
{
  "matriculaId": 1,
  "faltas": 2,
  "faltasJustificadas": 1
}
```

**PUT `/fechamentos-semanais/{fechamentoId}/frequencias/{frequenciaId}`**

```json
{
  "faltas": 1,
  "faltasJustificadas": 2
}
```

O registro é associado à matrícula, que determina o aluno e o vínculo com a turma. Cada matrícula pode possuir apenas um registro de frequência por fechamento.

### Regras dos fechamentos e frequências implementadas

- O fechamento é criado em `RASCUNHO` e só pode ser fechado depois de possuir ao menos um dia registrado.
- A semana começa obrigatoriamente em uma segunda-feira e termina no domingo.
- A turma e o período letivo precisam estar ativos no momento da criação.
- Não pode haver dois fechamentos para a mesma turma, período letivo e semana.
- Cada data pode aparecer uma única vez no mesmo fechamento.
- A quantidade de aulas por dia aceita zero, mas não aceita valores negativos.
- Só podem ser registradas frequências de matrículas vinculadas à turma do fechamento e com vínculo vigente em algum momento daquela semana.
- Cada matrícula pode ter apenas um registro de frequência por fechamento.
- Faltas e faltas justificadas são campos separados e não podem ser negativas.
- A soma de faltas não justificadas e justificadas não pode ultrapassar o total de aulas realizadas durante o período em que a matrícula esteve vinculada à turma naquela semana.
- Ao fechar a semana, o backend exige um registro de frequência para cada matrícula da turma cujo vínculo se sobreponha ao intervalo semanal e valida novamente os totais.
- Depois de `FECHADO`, os dias e as frequências não podem ser incluídos, alterados ou removidos.
- O fechamento registra o usuário autenticado que o criou.

### Alertas — `/alertas`

| Método | Endpoint | Descrição | Regra de acesso |
|---|---|---|---|
| `GET` | `/alertas` | Lista os alertas existentes. Aceita filtros opcionais por `alunoId`, `periodoLetivoId`, `nivel` e `situacao`. | `ADM` e `SECRETARIA`. |
| `PUT` | `/alertas/{id}/resolver` | Marca um alerta ativo como resolvido manualmente. | `ADM` e `SECRETARIA`. |

Exemplos de consulta:

```http
GET /alertas
GET /alertas?alunoId=1
GET /alertas?periodoLetivoId=2
GET /alertas?alunoId=1&periodoLetivoId=2
GET /alertas?nivel=CRITICO&situacao=ATIVO
GET /alertas?periodoLetivoId=2&nivel=PREVENTIVO&situacao=RESOLVIDO
```

Os valores aceitos para `nivel` são `PREVENTIVO` e `CRITICO`. Para `situacao`, são aceitos `ATIVO` e `RESOLVIDO`.

O endpoint exige autenticação JWT e retorna os dados do alerta, incluindo aluno, período letivo, percentual, nível, situação, motivo e data da última atualização.

A resolução manual não recebe corpo JSON. O backend altera a situação para `RESOLVIDO`, marca internamente `resolvidoManualmente` como `true` e atualiza `atualizadoEm`. O DTO de resposta expõe a situação, mas não expõe o indicador `resolvidoManualmente`.

Não existem endpoints para cadastrar, editar livremente ou excluir alertas. A geração e a atualização dos dados calculados são realizadas automaticamente durante o fechamento semanal; a resolução manual é realizada pelo endpoint acima.

### Acompanhamentos — `/alertas/{alertaId}/acompanhamentos`

| Método | Endpoint | Descrição | Regra de acesso |
|---|---|---|---|
| `POST` | `/alertas/{alertaId}/acompanhamentos` | Registra uma intervenção vinculada ao alerta e ao usuário autenticado, sem alterar a situação do alerta. | `ADM` e `SECRETARIA`. |
| `GET` | `/alertas/{alertaId}/acompanhamentos` | Lista o histórico de intervenções do alerta, da mais recente para a mais antiga. | `ADM` e `SECRETARIA`. |

Corpo esperado para `POST`:

```json
{
  "tipoIntervencao": "CONTATO_RESPONSAVEL",
  "descricao": "Responsável foi contatado para conversar sobre as faltas do aluno.",
  "resultado": "Responsável informou que irá acompanhar a frequência."
}
```

Os três campos são obrigatórios. `tipoIntervencao` aceita até 50 caracteres; `descricao` e `resultado`, até 1000 caracteres cada. O backend registra automaticamente a data/hora e identifica o usuário pelo JWT, sem receber `usuarioId` no corpo da requisição.

A consulta retorna `id`, `alertaId`, `usuarioId`, `usuarioNome`, `dataHora`, `tipoIntervencao`, `descricao` e `resultado`. Se o alerta não existir, a API retorna `404`. O histórico pode conter várias intervenções para o mesmo alerta, inclusive depois de ele já estar resolvido. O cadastro de uma intervenção não altera a situação do alerta nem atualiza seus dados de resolução.

### Relatórios individuais — `/relatorios`

| Método | Endpoint | Descrição | Regra de acesso |
|---|---|---|---|
| `GET` | `/relatorios/alunos/{alunoId}` | Gera a consolidação do histórico escolar e dos registros relacionados a um aluno. | `ADM` e `SECRETARIA`. |

O endpoint recebe o identificador do aluno pela URL e não exige corpo JSON. A resposta reúne:

- Identificação resumida do aluno e data/hora de geração.
- Indicadores consolidados de matrículas, mudanças de turma, fechamentos, aulas realizadas, faltas justificadas e não justificadas e percentual de faltas não justificadas.
- Histórico de matrículas, com turma, período, status e frequência acumulada por vínculo.
- Mudanças de turma identificadas pela sequência de matrículas. O sistema informa que a mudança foi inferida pelos vínculos e não registra um motivo específico.
- Responsáveis associados ao aluno, com parentesco, indicação de responsável principal e situação.
- Alertas do aluno, incluindo período letivo, percentual, nível, situação, motivo e data de atualização.
- Histórico de notificações, acompanhamentos e encaminhamentos vinculados aos alertas.

A consolidação de frequência considera fechamentos `FECHADO` e respeita o intervalo de cada matrícula. O percentual utiliza faltas não justificadas; faltas justificadas são apresentadas separadamente.

O endpoint retorna `404` quando o aluno não existe. O usuário precisa estar autenticado e possuir perfil `ADM` ou `SECRETARIA`.

Na tela `relatorios.html`, o usuário seleciona um aluno e solicita a consolidação pela API. A opção de PDF utiliza `window.print()` e as regras CSS de impressão do navegador; não há geração de um arquivo PDF no backend. Na janela de impressão, o usuário pode escolher a opção de salvar como PDF.

### Respostas e erros da API

Os controllers retornam, em linhas gerais:

| Código HTTP | Significado |
|---|---|
| `201 Created` | Cadastro ou transferência que cria um recurso. |
| `200 OK` | Consulta ou atualização que retorna conteúdo. |
| `204 No Content` | Operação sem corpo de resposta, como troca de senha e desativação da própria conta. |
| `400 Bad Request` | Argumentos inválidos, regras de negócio rejeitadas e erros de validação dos DTOs. |
| `401 Unauthorized` | Autenticação JWT inválida ou ausente. |
| `403 Forbidden` | Operação negada por regra de acesso ou bloqueio do usuário. |
| `404 Not Found` | Recurso não encontrado quando a exceção correspondente é tratada. |

O formato utilizado pelo `GlobalExceptionHandler` para os erros tratados é:

```json
{
  "status": 400,
  "mensagem": "Descrição do erro"
}
```

A resposta de erro de autenticação produzida diretamente pelo Spring Security pode seguir o formato padrão do framework, não necessariamente o objeto `RestError`.

### Cálculo e classificação de risco dos alertas

A classificação do alerta considera a combinação **aluno + período letivo**, e não uma matrícula isolada.

| Percentual de faltas não justificadas | Resultado |
|---|---|
| Abaixo de 20% | Regular, sem alerta ativo. |
| De 20% até abaixo de 25% | `PREVENTIVO`. |
| 25% ou mais | `CRITICO`. |

O percentual é calculado por:

\[
\text{Percentual} =
\frac{\text{Faltas não justificadas}}{\text{Aulas realizadas}} \times 100
\]

Somente fechamentos `FECHADO` entram no cálculo. Faltas justificadas são excluídas, e as faltas não justificadas são acumuladas entre as matrículas do aluno no período letivo. O percentual é arredondado para duas casas decimais.

Ao fechar uma semana, o backend cria ou atualiza o alerta do aluno no período correspondente, sem duplicar a combinação aluno/período. Se o percentual cair abaixo de 20%, um alerta existente passa para `RESOLVIDO` e deixa de ser marcado como resolução manual. Se um alerta tiver sido resolvido manualmente e o percentual continuar na faixa de risco, ele permanece resolvido manualmente. Um alerta resolvido automaticamente pode voltar a `ATIVO` se o aluno retornar a uma faixa de risco em um fechamento posterior.

A consulta `/matriculas/{id}/frequencia-acumulada` possui outro recorte: calcula os totais de uma matrícula específica dentro do intervalo daquele vínculo.

---

## Tecnologias

| Área | Tecnologias |
|---|---|
| Aplicação e API | Java 21, Spring Boot 4.1.2, Spring WebMVC, Spring Data JPA, Hibernate, Spring Security, OAuth2 Resource Server, Jakarta Validation e API REST |
| Interface web | HTML5, CSS3, Bootstrap 5.3.3, Bootstrap Icons 1.11.3 e JavaScript puro |
| Dados e autenticação | PostgreSQL, Supabase, Supabase Auth, JDBC e JWT |
| Comunicação e e-mail | Fetch API, Supabase JavaScript Client v2, Gmail SMTP, Jakarta Mail e `JavaMailSender` |
| Infraestrutura | Docker, Docker Compose e Nginx |
| Desenvolvimento | Git, GitHub, Maven e Maven Wrapper |

## Arquitetura

O EduAlerta utiliza uma arquitetura cliente-servidor. O frontend consome os endpoints REST disponibilizados pelo backend, enquanto o Spring Boot concentra as regras de negócio e a comunicação com o banco de dados.

O backend utiliza arquitetura em camadas, separando as responsabilidades da aplicação.

| Camada | Responsabilidade |
|---|---|
| `controllers` | Exposição dos endpoints REST. |
| `dtos` | Transferência e validação dos dados de entrada e saída. |
| `models` | Entidades e enums do domínio. |
| `repositorys` | Persistência e consultas com Spring Data JPA. |
| `services/interfaces` | Contratos dos serviços. |
| `services/impls` | Implementação das regras de negócio. |
| `config/security` | Configuração de segurança e resolução do usuário autenticado. |
| `exceptionHandler` | Tratamento centralizado de exceções da API. |

### Comunicação entre os componentes

1. O usuário realiza login pelo Supabase Auth.
2. O Supabase retorna um JWT de acesso.
3. O frontend envia o token no cabeçalho `Authorization`.
4. O Spring Security valida o JWT como OAuth2 Resource Server.
5. O backend utiliza o `sub` do token para localizar o usuário local por `auth_user_id`.
6. O backend verifica se a conta está ativa e se a troca de senha obrigatória foi concluída, conforme a operação.
7. O controller encaminha a operação ao serviço.
8. O serviço executa as regras de negócio e utiliza os repositories para acessar o PostgreSQL.
9. A API retorna a resposta ao frontend em JSON.

O frontend não acessa diretamente o PostgreSQL. Toda operação sobre os dados da aplicação passa pelo backend.

### Containerização com Docker

O projeto utiliza Docker Compose para executar o backend e o frontend como serviços independentes.

O serviço do backend utiliza uma imagem baseada em Java 21, responsável por executar a aplicação Spring Boot. O frontend utiliza Nginx para disponibilizar os arquivos estáticos da aplicação web.

O arquivo `compose.yaml`, localizado na raiz do repositório, centraliza a configuração dos serviços, portas, volumes e dependências.

| Serviço | Tecnologia | Porta no host | Porta no container |
|---|---|---:|---:|
| `backend` | Java 21 + Spring Boot | `9000` | `9000` |
| `frontend` | Nginx | `8188` | `80` |

O arquivo `application.properties` do backend é disponibilizado ao container por meio de uma montagem de volume somente para leitura. Dessa forma, as credenciais e configurações da instalação permanecem fora da imagem construída.

O banco de dados não é executado em container: a aplicação utiliza o PostgreSQL hospedado no Supabase.

---

## Banco de dados

O banco de dados utiliza PostgreSQL hospedado pelo Supabase.

A aplicação utiliza o schema `app` para organizar as tabelas escolares do sistema.

### Entidades e tabelas atualmente implementadas

As entidades JPA presentes no backend documentado mapeiam as seguintes tabelas:

| Tabela | Entidade | Responsabilidade |
|---|---|---|
| `tb_usuario` | `Usuario` | Dados locais do usuário, UUID do Supabase Auth, perfil, status e indicador de troca obrigatória de senha. |
| `app.tb_aluno` | `Aluno` | Nome, data de nascimento, status e data de criação do aluno. |
| `app.tb_turma` | `Turma` | Nome, ano letivo e status da turma. |
| `app.tb_periodo_letivo` | `PeriodoLetivo` | Nome, ano letivo, semestre, datas inicial/final e status. |
| `app.tb_matricula` | `Matricula` | Vínculo entre aluno e turma, datas e status da matrícula. |
| `app.tb_fechamento_semanal` | `FechamentoSemanal` | Fechamento semanal de uma turma em um período letivo, com usuário responsável e status. |
| `app.tb_fechamento_dia` | `FechamentoDia` | Data e quantidade de aulas realizadas em cada dia do fechamento. |
| `app.tb_frequencia_semanal` | `FrequenciaSemanal` | Faltas não justificadas e justificadas por matrícula e fechamento semanal. |
| `app.tb_alerta` | `Alerta` | Percentual acumulado, nível, situação, indicador de resolução manual, motivo e data de atualização do alerta por aluno e período letivo. |
| `app.tb_acompanhamento` | `Acompanhamento` | Intervenção vinculada a um alerta e ao usuário que a registrou, com data/hora, tipo, descrição e resultado. |
| `app.tb_responsavel` | `Responsavel` | Dados de contato do responsável, incluindo nome, e-mail, telefone, parentesco e situação. |
| `app.tb_aluno_responsavel` | `AlunoResponsavel` | Associação entre aluno e responsável, com indicação de responsável principal. |
| `app.tb_notificacao` | `Notificacao` | Histórico do e-mail associado ao alerta e ao responsável, incluindo status, erro e datas de criação/envio. |
| `app.tb_encaminhamento` | `Encaminhamento` | Registro de serviço de destino, finalidade, observação, status e data do encaminhamento. |

**Observação sobre schemas:** a entidade `Usuario` não declara o schema diretamente em `@Table`, mas a configuração JPA define `spring.jpa.properties.hibernate.default_schema=app`; por isso, o mapeamento e o script de inicialização utilizam `app.tb_usuario`.

### Modelagem completa do projeto

O modelo entidade-relacionamento abaixo representa a estrutura funcional atualmente implementada no EduAlerta. As entidades exibidas já possuem mapeamento JPA no backend.

```mermaid
erDiagram
    PERIODO_LETIVO {
        bigint id PK
        string nome
        int ano_letivo
        int numero_semestre
        date data_inicio
        date data_fim
        boolean ativo
    }

    TURMA {
        bigint id PK
        string nome
        int ano_letivo
        boolean ativo
    }

    ALUNO {
        bigint id PK
        string nome
        date data_nascimento
        boolean ativo
        datetime criado_em
    }

    MATRICULA {
        bigint id PK
        bigint aluno_id FK
        bigint turma_id FK
        date data_inicio
        date data_fim
        string status
    }

    USUARIO {
        bigint id PK
        uuid auth_user_id UK
        string nome
        string email
        string perfil
        boolean ativo
        boolean alterar_senha_obrigatorio
    }

    FECHAMENTO_SEMANAL {
        bigint id PK
        bigint turma_id FK
        bigint periodo_letivo_id FK
        bigint usuario_id FK
        date data_inicio_semana
        date data_fim_semana
        string status
        datetime criado_em
        datetime atualizado_em
    }

    FECHAMENTO_DIA {
        bigint id PK
        bigint fechamento_semanal_id FK
        date data
        int quantidade_aulas
    }

    FREQUENCIA_SEMANAL {
        bigint id PK
        bigint fechamento_semanal_id FK
        bigint matricula_id FK
        int faltas
        int faltas_justificadas
    }

    RESPONSAVEL {
        bigint id PK
        string nome
        string email
        string telefone
        string parentesco
        boolean ativo
    }

    ALUNO_RESPONSAVEL {
        bigint id PK
        bigint aluno_id FK
        bigint responsavel_id FK
        boolean responsavel_principal
        datetime criado_em
    }

    ALERTA {
        bigint id PK
        bigint aluno_id FK
        bigint periodo_letivo_id FK
        decimal percentual_faltas
        string nivel
        string situacao
        boolean resolvido_manualmente
        string motivo
        datetime atualizado_em
    }

    ACOMPANHAMENTO {
        bigint id PK
        bigint alerta_id FK
        bigint usuario_id FK
        datetime data_hora
        string tipo_intervencao
        string descricao
        string resultado
    }

    NOTIFICACAO {
        bigint id PK
        bigint alerta_id FK
        bigint responsavel_id FK
        string email_destino
        string assunto
        string mensagem
        string status
        string erro_envio
        datetime criado_em
        datetime enviado_em
    }

    ENCAMINHAMENTO {
        bigint id PK
        bigint alerta_id FK
        string servico_destino
        string finalidade
        string observacao
        string status
        date data_encaminhamento
        datetime criado_em
    }

    PERIODO_LETIVO ||--o{ FECHAMENTO_SEMANAL : organiza
    TURMA ||--o{ FECHAMENTO_SEMANAL : possui
    USUARIO ||--o{ FECHAMENTO_SEMANAL : registra

    ALUNO ||--o{ MATRICULA : possui
    TURMA ||--o{ MATRICULA : recebe

    FECHAMENTO_SEMANAL ||--|{ FECHAMENTO_DIA : detalha
    FECHAMENTO_SEMANAL ||--o{ FREQUENCIA_SEMANAL : contem
    MATRICULA ||--o{ FREQUENCIA_SEMANAL : recebe

    ALUNO ||--o{ ALUNO_RESPONSAVEL : possui
    RESPONSAVEL ||--o{ ALUNO_RESPONSAVEL : associado

    ALUNO ||--o{ ALERTA : recebe
    PERIODO_LETIVO ||--o{ ALERTA : referencia

    ALERTA ||--o{ ACOMPANHAMENTO : possui
    USUARIO ||--o{ ACOMPANHAMENTO : registra

    ALERTA ||--o{ NOTIFICACAO : gera
    RESPONSAVEL ||--o{ NOTIFICACAO : recebe

    ALERTA ||--o{ ENCAMINHAMENTO : pode_gerar
```

### Entidades de responsáveis e operações sobre alertas

| Entidade | Responsabilidade |
|---|---|
| `RESPONSAVEL` | Armazena nome, e-mail, telefone, parentesco e situação do responsável. |
| `ALUNO_RESPONSAVEL` | Relaciona alunos e responsáveis, identificando opcionalmente o responsável principal. |
| `NOTIFICACAO` | Mantém o histórico de e-mails relacionados aos alertas, incluindo falhas e tentativas de reenvio. |
| `ENCAMINHAMENTO` | Registra o serviço de destino, finalidade, observação, data e situação do encaminhamento. |

A entidade `ACOMPANHAMENTO` mantém relacionamentos muitos-para-um com `ALERTA` e `USUARIO`. A resolução manual de um alerta continua sendo uma operação independente e não cria automaticamente um acompanhamento. O cadastro de acompanhamento não resolve nem altera automaticamente o alerta.

### Decisões importantes da modelagem

**Matrícula e histórico escolar**

A turma não é armazenada diretamente no cadastro do aluno. O relacionamento é feito por meio de `MATRICULA`, permitindo registrar mudanças de turma sem perder os vínculos anteriores.

**Frequência vinculada à matrícula**

A entidade `FREQUENCIA_SEMANAL` referencia a matrícula, e não diretamente o aluno. Isso permite preservar a relação entre o registro de frequência e o vínculo escolar correspondente.

**Fechamento semanal**

A frequência não exige o cadastro individual de cada aula. O fechamento semanal agrupa os registros diários de aulas realizadas e os registros de frequência dos alunos.

**Status em vez de exclusão**

Alunos, turmas e períodos letivos possuem indicador `ativo`. As operações disponibilizadas alteram esse status, preservando os registros.

**Identidade externa e usuário local**

O Supabase Auth gerencia a identidade e as credenciais. A tabela `tb_usuario` mantém os dados necessários à aplicação e associa o registro local ao UUID externo por `auth_user_id`.

**Alertas por período letivo**

A identificação de risco considera o aluno e o período letivo, evitando a duplicação de alertas para a mesma combinação. A entidade possui os campos `nivel` (`PREVENTIVO` ou `CRITICO`), `situacao` (`ATIVO` ou `RESOLVIDO`), `resolvido_manualmente`, `motivo`, `percentual_faltas` e `atualizado_em`. A combinação aluno/período letivo é única.

**Separação entre alerta e acompanhamento**

O alerta representa a situação identificada pelo sistema. O acompanhamento representa a intervenção realizada pela instituição.

---

## Envio de e-mails

O envio de e-mails é realizado pelo backend utilizando o Gmail SMTP, por meio do `JavaMailSender`.

O envio é utilizado em dois fluxos: encaminhar a senha temporária gerada no cadastro de uma secretaria e notificar, sob ação explícita de um usuário `ADM` ou `SECRETARIA`, os responsáveis ativos associados ao aluno de um alerta.

A configuração utiliza:

- Servidor SMTP do Gmail.
- Porta `587`.
- Autenticação SMTP.
- STARTTLS.
- Senha de aplicativo do Google.

Não é necessário possuir domínio próprio para utilizar uma conta Gmail como remetente, respeitando os limites e as políticas do provedor.

O envio depende de credenciais válidas configuradas na aplicação.

---

## Configuração do projeto

Antes de executar o EduAlerta, é necessário configurar os arquivos responsáveis pela conexão do backend e do frontend com os serviços externos.

Essas configurações são individuais para cada instalação do projeto.

### Configuração do backend

O backend utiliza o arquivo `application.properties` para configurar:

- Conexão JDBC com PostgreSQL.
- Integração com Supabase Auth.
- Validação de JWT.
- Operações administrativas no Supabase Auth.
- Alteração de senha autenticada.
- Envio de e-mails pelo Gmail SMTP.

O repositório disponibiliza o arquivo de exemplo:

`back-end/edualerta/src/main/resources/application.properties.example`

Para configurar o backend:

1. Localize o arquivo `application.properties.example`.
2. Faça uma cópia desse arquivo.
3. Renomeie a cópia para `application.properties`, removendo apenas a extensão `.example`.
4. Abra o novo arquivo em um editor de texto.
5. Preencha as propriedades com as credenciais da sua instalação.

As configurações necessárias incluem:

- URL e credenciais de conexão com PostgreSQL/Supabase.
- URL do projeto Supabase.
- Chave administrativa necessária às operações de criação, exclusão e bloqueio de usuários.
- Chave pública necessária à alteração de senha autenticada.
- Credenciais SMTP do Gmail.

Os nomes e formatos das propriedades devem seguir o modelo disponibilizado no arquivo de exemplo.

**Importante:** o backend utiliza o `application.properties` disponibilizado ao container pelo Docker Compose. Não é necessário configurar variáveis de ambiente para essa configuração atual.

O arquivo `application.properties` com credenciais reais não deve ser versionado no Git.

### Configuração do frontend

O frontend utiliza o arquivo `js/config.js` para centralizar as configurações de comunicação com os serviços externos.

Esse arquivo contém:

- URL do projeto Supabase.
- Chave pública de acesso ao Supabase.
- URL base da API do EduAlerta.
- Caminho de consulta do usuário autenticado.

Para configurar o frontend:

1. Localize o arquivo `frontend/js/config.js`.
2. Abra o arquivo em um editor de texto.
3. Preencha os dados do seu projeto Supabase.
4. Confira se a URL base da API corresponde ao endereço utilizado pelo backend.

Na execução local com Docker, a URL base da API deve apontar para:

`http://localhost:9000`

A chave utilizada no frontend deve ser a chave pública do Supabase. A chave administrativa ou `service_role` não deve ser colocada no frontend.

### Preparação do banco de dados e do usuário inicial


O primeiro usuário administrador deve possuir uma identidade no Supabase Auth e um registro local correspondente em `app.tb_usuario`. O identificador externo associado ao registro local deve corresponder ao UUID da identidade no Supabase Auth.

A criação e a preparação inicial do banco e do usuário administrador devem seguir o procedimento de provisionamento adotado para a instalação. Credenciais e dados de acesso não devem ser incluídos no repositório.

No painel do Supabase, acesse **Authentication → Users** e crie o usuário administrador com o e-mail desejado e uma senha inicial forte.

No SQL Editor, execute o comando abaixo, substituindo o e-mail e o nome pelos dados utilizados na criação da identidade:

```sql
INSERT INTO app.tb_usuario (
    auth_user_id,
    nome,
    email,
    perfil,
    ativo,
    alterar_senha_obrigatorio
)
SELECT
    id,
    'Administrador EduAlerta',
    email,
    'ADM',
    TRUE,
    FALSE
FROM auth.users
WHERE email = 'admin@edualerta.com'
ON CONFLICT (auth_user_id) DO NOTHING;
```
Confirme se o registro foi criado:

```sql
SELECT id, auth_user_id, nome, email, perfil, ativo
FROM app.tb_usuario
WHERE perfil = 'ADM';
```

O exemplo utiliza `admin@edualerta.com` apenas como endereço ilustrativo. Ele deve ser igual ao e-mail da identidade cadastrada no Supabase Auth. A senha não é armazenada em `app.tb_usuario`: a autenticação e o gerenciamento de credenciais são responsabilidade do Supabase Auth.

Após o provisionamento, o ADM poderá cadastrar as contas de `SECRETARIA` pela aplicação. Não crie o administrador diretamente apenas em `app.tb_usuario`, pois isso não cria a identidade necessária para autenticação.

**Importante:** o Docker não cria o schema, as tabelas nem o usuário administrativo. Essa preparação deve ser concluída antes de iniciar os containers.

---

## Executando o projeto com Docker

O EduAlerta utiliza Docker Compose para executar o backend e o frontend simultaneamente.

Toda a inicialização da aplicação é realizada pelo Docker Compose. Não é necessário iniciar o backend e o frontend separadamente.

### Pré-requisitos

Antes de executar o projeto, é necessário possuir:

- Git, para obter o repositório.
- Docker Engine.
- Docker Compose, por meio do comando `docker compose`.
- Projeto Supabase configurado.
- Arquivo `application.properties` devidamente preenchido.
- Arquivo `js/config.js` devidamente preenchido.

Não é necessário instalar Java, Maven ou configurar um servidor HTTP para o frontend na máquina host. O Docker utiliza as imagens e configurações do próprio projeto.

### 1. Obtenha o projeto

Clone o repositório do EduAlerta pelo GitHub ou utilize a opção de download do código-fonte disponibilizada na página do projeto.

Após obter os arquivos, abra a pasta principal do EduAlerta.

**Importante:** a pasta principal é aquela que contém o arquivo `compose.yaml`.

### 2. Configure o backend e o frontend

Antes de iniciar a aplicação, configure os arquivos descritos na seção [Configuração do projeto](#configuração-do-projeto):

- `back-end/edualerta/src/main/resources/application.properties`
- `frontend/js/config.js`

Confira também se o schema, as tabelas e o usuário ADM inicial foram preparados conforme a seção [Configuração do projeto](#configuração-do-projeto).

### 3. Construa as imagens e inicie a aplicação

Com o Docker instalado e os arquivos de configuração preenchidos, abra um terminal na pasta principal do projeto e execute:

```bash
docker compose up -d --build
```

Esse comando realiza duas operações:

- `--build`: constrói as imagens do backend e do frontend.
- `-d`: inicia os containers em segundo plano, sem manter o terminal preso ao processo.

Na primeira execução, o Docker precisará baixar as imagens-base e construir os serviços. Por isso, a inicialização pode demorar um pouco mais.

O Compose inicia os seguintes serviços:

| Serviço | Tecnologia | Porta |
|---|---|---|
| Backend | Java 21 + Spring Boot | `9000` |
| Frontend | Nginx | `8188` |

O backend utiliza o arquivo `application.properties` configurado anteriormente, disponibilizado dentro do container pelo Docker Compose.

O banco de dados não é executado em container: a aplicação utiliza o PostgreSQL hospedado no Supabase.

### 4. Verifique a execução

Para verificar se os serviços estão em execução:

```bash
docker compose ps
```

Os containers do backend e do frontend devem apresentar o estado `Up`.

Para consultar os logs de inicialização e funcionamento:

```bash
docker compose logs -f
```

Para sair da visualização dos logs, pressione `Ctrl + C`. Isso não desliga os containers.

### 5. Acesse o sistema

Com os containers em execução, abra o navegador e acesse:

**Frontend:**

`http://localhost:8188`

**Backend:**

`http://localhost:9000`

A autenticação é realizada pelo Supabase Auth. Para acessar o sistema, é necessário possuir uma conta previamente provisionada no Supabase Auth e vinculada ao registro correspondente na tabela `tb_usuario`.

### 6. Inicie novamente o projeto

Depois que as imagens já tiverem sido construídas, não é necessário executar o processo de construção novamente caso não existam alterações que exijam um novo build.

Para iniciar o projeto:

```bash
docker compose up -d
```

Esse comando reutiliza as imagens existentes e inicia os containers.

### 7. Desligue o projeto

Quando terminar de utilizar o EduAlerta, execute na pasta principal do projeto:

```bash
docker compose down
```
Esse comando interrompe e remove os containers e a rede criada pelo Compose.

As imagens construídas não são removidas, e os dados armazenados no Supabase permanecem preservados.

### Resumo dos comandos Docker

| Operação | Comando |
|---|---|
| Construir as imagens | `docker compose build` |
| Construir e iniciar | `docker compose up -d --build` |
| Iniciar novamente | `docker compose up -d` |
| Verificar containers | `docker compose ps` |
| Consultar logs | `docker compose logs -f` |
| Desligar o projeto | `docker compose down` |

**Observação:** os comandos do Docker Compose devem ser executados na pasta principal do repositório, no mesmo diretório em que está localizado o arquivo `compose.yaml`.

---

## Funcionalidades fora do escopo atual

A implementação documentada não contempla:

- Login e acesso de professores.
- Login de alunos.
- Login de responsáveis.
- Integração com WhatsApp ou envio de mensagens por esse canal.
- Aplicativo mobile nativo.

## Sobre o projeto

O EduAlerta é um projeto acadêmico desenvolvido no contexto do curso de Análise e Desenvolvimento de Sistemas, com foco na aplicação prática de conceitos de engenharia de software, desenvolvimento web, modelagem de dados, APIs REST, autenticação e persistência de dados.

O projeto busca demonstrar como sistemas de informação podem apoiar a gestão escolar, facilitar o acompanhamento da frequência e contribuir para a identificação antecipada de possíveis situações de evasão.

**Contexto:** Projeto acadêmico de desenvolvimento de uma aplicação web para apoio à gestão escolar e ao acompanhamento da frequência.
