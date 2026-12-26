# McHost Android

Projeto de recuperação técnica e reconstrução de uma aplicação Android para gerenciamento de servidores Minecraft.

## Estado atual

- Repositório na branch `main`.
- Pacote analisado: `McHost_v1.2.110(113).apks`.
- Análise estática documentada em [docs/ANALISE_APK.md](docs/ANALISE_APK.md).
- O conteúdo em `recovered/` é uma decompilação aproximada; não equivale ao projeto original.
- O projeto Gradle extraído está em `recovered/base/`. As dependências originais ainda precisam ser identificadas e validadas; portanto, a compilação pode apontar erros que exigem reconstrução manual.

## Workflows

### Recuperar código aproximado

O workflow **Recuperar código do APK (JADX)** extrai e decompila o pacote fornecido e grava o resultado em `recovered/`. A saída pode conter erros por causa da ofuscação e da perda de metadados do projeto original.

### Compilar APK a partir do código recuperado

O workflow **Android - compilar APK do código recuperado** usa exclusivamente os arquivos versionados em `recovered/base/`. Ele não baixa nem reutiliza o APK do MediaFire.

- Executa `assembleDebug` com Gradle e Android SDK 36.
- Tenta integrar bibliotecas nativas ARM64 que estejam presentes na saída recuperada.
- Executa os testes unitários configurados.
- Se a compilação passar, publica o APK como artefato do GitHub Actions por 14 dias.
- Se falhar, preserva o log para diagnosticar dependências ausentes, erros do JADX ou incompatibilidades.

O workflow pode ser iniciado manualmente pela aba **Actions**. A criação do workflow não significa que o APK já foi compilado.

## Análise inicial

Veja [docs/ANALISE_APK.md](docs/ANALISE_APK.md) para inventário, tecnologias indicadas, bibliotecas ARM64, hashes e limitações.

## Regras

Consulte [AGENTS.md](AGENTS.md). Em resumo: somente `main`, sem exclusões sem autorização, sem gerar APK sem pedido explícito e revisão profunda de bugs ao concluir tarefas.

## Direitos e licenças

Antes de reutilizar código, recursos ou bibliotecas, verificar a titularidade, as licenças aplicáveis e os avisos exigidos.
