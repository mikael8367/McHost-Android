# McHost Android

Projeto de recuperação técnica e reconstrução de uma aplicação Android para gerenciamento de servidores Minecraft.

## Estado atual

- Repositório na branch `main`.
- Pacote original recebido: `McHost_v1.2.110(113).apks`.
- Análise estática inicial documentada em [docs/ANALISE_APK.md](docs/ANALISE_APK.md).
- Nenhum código-fonte original integral foi recuperado até agora.
- Nenhum projeto Android Gradle compilável foi confirmado ainda.

## Workflows

### Recuperar código aproximado

O workflow **Recuperar código do APK (JADX)** recebe uma URL pública direta de um arquivo `.apks` ou `.apk`, executa JADX e disponibiliza fontes/recursos decompilados como artefato por 14 dias. O resultado é aproximado e pode conter erros.

Não coloque APK proprietário, tokens ou credenciais no repositório. Use somente um arquivo que você tem direito de analisar e mantenha a URL de entrada sob seu controle.

### Compilar APK

O workflow **Android - compilar APK** compila `assembleDebug` e executa testes unitários quando existir um projeto Gradle com `gradlew`. Neste momento ele ainda não poderá gerar APK porque o repositório não contém esse projeto. Isso é intencional: não vamos fingir que fontes decompiladas já formam um aplicativo recompilável.

## Análise inicial verificada

Veja [docs/ANALISE_APK.md](docs/ANALISE_APK.md) para inventário, tecnologias indicadas, bibliotecas ARM64, hashes e limitações.

## Regras

Consulte [AGENTS.md](AGENTS.md). Em resumo: somente `main`, sem exclusões sem autorização, sem APK gerado sem pedido explícito e revisão profunda de bugs antes de concluir tarefas.

## Direitos e licenças

A decompilação não substitui o código-fonte original e não concede direitos sobre bibliotecas ou recursos de terceiros. Verifique licenças e autorizações antes de reutilizar ou redistribuir qualquer componente. Não publique binários proprietários, credenciais ou dados privados.
