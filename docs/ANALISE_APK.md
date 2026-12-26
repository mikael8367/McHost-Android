# Relatório de análise estática — McHost 1.2.110 (113)

Data da análise: 2026-12-26  
Arquivo recebido: `McHost_v1.2.110(113).apks`

## Escopo e método

O arquivo foi tratado como arquivo ZIP e seus quatro componentes APK foram listados. Foram extraídos metadados do `manifest.json` externo, inventariados os arquivos internos, calculados hashes SHA-256 e inspecionadas strings imprimíveis dos dois DEX do APK base. Não houve instalação nem execução do aplicativo.

## Identificação fornecida pelo pacote

- Nome: McHost
- Application ID declarado no `manifest.json`: `com.fatfrog.mchost`
- Versão declarada: `1.2.110` (version code `113`)
- minSdk declarado: 26
- targetSdk declarado: 36
- Formato: Android App Bundle split APK set (`.apks`), contendo `base.apk`, split ARM64, split português e split xhdpi.

Observação: os valores acima vêm do `manifest.json` que acompanha o pacote. O manifesto binário Android ainda precisa ser decodificado para confirmação independente.

## Inventário dos componentes

| Componente | Tamanho compactado | Conteúdo observado |
|---|---:|---|
| `base.apk` | 36.551.182 bytes | Manifesto binário, recursos e 2 DEX |
| `split_config.arm64_v8a.apk` | 55.235.817 bytes | 58 bibliotecas nativas ARM64 |
| `split_config.pt.apk` | 201.113 bytes | Tabela de recursos localizada |
| `split_config.xhdpi.apk` | 57.999 bytes | Recursos gráficos xhdpi |

### DEX e ofuscação

- `classes.dex`: 10.873.964 bytes.
- `classes2.dex`: 6.333.072 bytes.
- Total: 17.207.036 bytes.
- Metadados R8 encontrados: backend DEX, modo de compilação release, `r8-mode: full`, versão R8 8.13.19.

O modo R8 full pode remover nomes, metadados e informações de depuração. O decompilador pode reconstruir Java aproximado, mas não promete Kotlin original, nomes originais, comentários, estrutura de módulos ou código fonte byte-a-byte.

## Tecnologias e funcionalidades indicadas por strings

As strings dos DEX incluem referências a Kotlin, Jetpack Compose, AndroidX, Coroutines, Room/SQLite e Firebase/Crashlytics. Também aparecem nomes e termos relacionados a:

- Servidores: Paper, Purpur, Bedrock.
- Modloaders: Forge, Fabric, Quilt, NeoForge.
- Modpacks, CurseForge e Modrinth.
- Plugins, arquivos, console, mundos e backups.
- RAM, memória, Java e seleção de runtime.
- Túneis, endereço público e FRP.
- Banco de dados e preferências.

Essas strings demonstram que há referências no bytecode; isoladamente não provam que cada fluxo esteja completo ou funcional.

## Bibliotecas nativas ARM64 observadas

O split ARM64 contém 58 arquivos `.so`. Entre os nomes identificados:

- Runtime Java: `libjvm.so`, `libjli.so`, `libjava.so`, `libawt.so`, `libnet.so`, `libnio.so`, `libjsound.so`.
- Adaptadores/runtime: `libjre8_java.so`, `libjre17_java.so`, `libjre21_java.so`, `libjre_java.so`.
- Integração e armazenamento: bibliotecas JNA, SQLite JDBC e Zstandard.
- Outros componentes: `libfrpc.so`, `libmchost_datachannel.so`, `libmcdroid_shim.so` e `libpumpkin.so`.

A presença de bibliotecas nativas não permite recuperar o código C/C++ original. Para isso seriam necessários fontes originais ou uma reimplementação baseada em interfaces e comportamento observável. Também será necessário verificar a licença de cada biblioteca antes de reutilizá-la.

## SHA-256 dos arquivos APK

- `base.apk`: `e9376733706278bf36789e49197818de57e1cae46f0a05be8fecbfbbd042eca9`
- `split_config.arm64_v8a.apk`: `846c756e24c8001b1e261196489fb733adf7dc486306ef2d964ae216f6d4f0b1`
- `split_config.pt.apk`: `3ef743815eff57c0ae760403a1fd6188eacfedd9e6be2d1824f6fe2343acd2d9`
- `split_config.xhdpi.apk`: `2712bcd5de21178ec9b1551d8a68ee95b512012196eb8e800be5c3a6b69f55e`

## Limitações e próximos passos

1. Executar JADX sobre o arquivo `.apks` completo para exportar fontes Java aproximadas e recursos.
2. Decodificar os manifestos binários e tabelas de recursos de cada split.
3. Identificar classes próprias versus bibliotecas de terceiros, separando o que pode ser reutilizado por licença.
4. Mapear JNI e símbolos exportados das bibliotecas nativas.
5. Reconstruir gradualmente um projeto Android Gradle independente e corrigir erros de compilação.
6. Validar inicialização, gerenciamento de processos, armazenamento, console e compatibilidade ARM64 em aparelho real.

## Conclusão

A análise estática inicial confirma que o pacote contém uma aplicação Android substancial, com dois DEX grandes e um conjunto amplo de bibliotecas nativas ARM64. Ainda não foi produzido um projeto Android compilável nem recuperado o código-fonte integral. O próximo passo automatizado é a exportação por JADX; o resultado deverá ser tratado como código decompilado aproximado, não como o repositório original.
