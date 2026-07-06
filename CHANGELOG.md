# Changelog - Power Fit API

Todas as alterações significativas neste projeto serão documentadas aqui.

## [Não publicado] - 2026-06-18

### Adicionado

- **Interface Web para Treinadores (`TreinadoresControllerUI.java`)**
  - Convertido de `@RestController` para `@Controller` com Thymeleaf
  - Rota alterada de `/tr/ui` para `/treinadores`
  - Adicionada funcionalidade de cadastro via formulário (`POST /treinadores/criar`)
  - Mensagens flash de sucesso/erro com `RedirectAttributes`

- **Interface Web para Treinos (`TreinosControllerUI.java`)**
  - Novo controller Thymeleaf em `src/main/java/PowerFit/API/TREINOS/TreinosControllerUI.java`
  - Rota mapeada para `/treinos`
  - Listagem de treinos e formulário de criação

- **Páginas Thymeleaf**
  - `src/main/resources/templates/TREINADORES.html` - Página de gerenciamento de treinadores
  - `src/main/resources/templates/TREINOS.html` - Página de gerenciamento de treinos
  - `src/main/resources/templates/aluno-form.html` - Formulário de edição de aluno

- **CSS externo modernizado**
  - `src/main/resources/static/css/style.css` - Novo arquivo CSS com design responsivo, tema escuro com gradiente laranja, navbar, cards e tabelas estilizadas

### Modificado

- **`Alunos.html`** - Reformulação completa da interface:
  - Layout com navbar de navegação entre Alunos/Treinadores/Treinos
  - Estilo dark moderno com gradiente laranja
  - Ícones do Font Awesome
  - a11y: atributos `aria-label`, `role`, `scope`, `lang="pt-BR"`
  - CSS movido para arquivo externo (`/css/style.css`)
  - Confirmação ao excluir (`onclick="return confirm(...)"`)

- **`AlunosDTO.java`** - Limpeza de código:
  - Removidos imports não utilizados (`jakarta.persistence.*`)
  - Removidos getters/setters manuais (uso exclusivo do Lombok `@Data`)

- **`TreinadoresDTO.java`** - Limpeza de código:
  - Removido `@Component` (não é um bean do Spring)
  - Removidos imports não utilizados
  - Adicionado construtor público `TreinadoresDTO() {}`

- **`TreinadoresMapper.java`** - Limpeza de código:
  - Removido import incorreto de `TreinosModel`
  - Removido método `map(TreinosModel)` que retornava `null`

- **`TreinosDTO.java`** - Renomeação de campo:
  - Campo `Nome` renomeado para `nome` (padronização)
  - Removidos imports não utilizados
  - Adicionado construtor público `TreinosDTO() {}`

- **`AlunoControllerUI.java`** - Limpeza de código:
  - Removido import não utilizado (`org.apache.coyote.http11.Constants.a`)

- **`.gitignore`** - Ajuste na posição da regra `h2DATABASET/`

### Correções

- `TreinadoresMapper.java` não deve importar `TreinosModel` nem expor método `map` para `TreinosModel`
- `TreinadoresDTO.java` não deve ser anotado com `@Component` (não é um bean gerenciado pelo Spring)
- `AlunosDTO.java` não deve misturar Lombok com getters/setters manuais
- Padronização do campo `nome` em `TreinosDTO` (estava `Nome`)

### Melhorias

- Navegação entre módulos via navbar fixa
- Design responsivo (breakpoints 1024px e 600px)
- Mensagens flash para feedback de operações
- Confirmação antes de excluir registros
- Atributos de acessibilidade (ARIA)
