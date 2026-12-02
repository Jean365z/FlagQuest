# FlagQuest

Aplicativo Android pessoal que uso para praticar e registrar as soluções dos desafios do **Intent Attack Surface**, um laboratório do curso de segurança Android do [Hextree.io](https://hextree.io).

> **Aviso de spoilers:** este repositório contém soluções e explicações dos desafios. Se você está fazendo o curso, evite ler o código antes de tentar resolver as flags por conta própria.

## O que é o "Intent Attack Surface"?

O **Intent Attack Surface** é um aplicativo Android intencionalmente vulnerável, disponibilizado pelo [Hextree.io](https://hextree.io) como parte do laboratório de mesmo nome:

- Laboratório: [app.hextree.io/lab/intent-attack-surface](https://app.hextree.io/lab/intent-attack-surface)
- Curso: [app.hextree.io/map/android](https://app.hextree.io/map/android)

O app alvo usa o pacote `io.hextree.attacksurface` e expõe activities, services, broadcast receivers e content providers com falhas relacionadas a Intents, deep links, PendingIntents, broadcasts, entre outras. Cada desafio esconde uma flag (`HXT{...}`) que deve ser obtida explorando uma dessas superfícies.

Este repositório **não distribui** o aplicativo alvo, o laboratório nem as flags. O app alvo é material do curso e pertence ao Hextree.io. Para reproduzir os testes, obtenha o aplicativo e o acesso ao laboratório diretamente na plataforma do curso.

## O que é o FlagQuest?

O FlagQuest é o meu app de testes. Ele tem uma tela principal com atalhos para os desafios e uma coleção de activities e helpers que montam os Intents, deep links, PendingIntents e demais payloads usados nas soluções.

A ideia é simples: o app alvo roda no mesmo dispositivo/emulador e este app faz o papel de "atacante" em cada cenário. O nome é uma brincadeira com a ideia de uma *quest* para coletar as flags.

O objetivo é **aprender**, não criar uma ferramenta de ataque pronta para uso. O código é experimental, tem partes específicas para cada flag e não segue padrões de projeto de produção.

## Desafios implementados

| Desafio | Onde está no projeto |
|---|---|
| Flags 1–3 | `SimpleAttack` — launcher genérico de activities |
| Flag 4 | `Flag4Activity` |
| Flags 5–6 | `Flags5To6Activity` + `Flag5And6Helper` |
| Flag 7 | `LifeCycleFlag7Helper` |
| Flags 8–9 | `HextreeReceivingIntentActivity` |
| Flags 10–11 | `ImplicitIntentActivity` |
| Flag 12 | `MainActivity` + `ImplicitIntentActivity` |
| Flag 13 | `DeeplinkBuilderActivity` |
| Flag 14 | `LogInHijack` |
| Flag 15 | Link `intent:` montado manualmente no Chrome (sem tela dedicada) |
| Flag 22 | `MainActivity` — envio de `PendingIntent` |
| Flag 23 | `ImplicitIntentActivity` — tratamento do intent `MUTATE_ME` |
| Experimento | `CamTestActivity` — câmera via Intent, usado para estudar resultados de activity |

Algumas soluções exigem abrir o app alvo e navegar até a tela correspondente; outras são disparadas diretamente pelo FlagQuest. Os comentários nas classes explicam o fluxo de cada uma.

## Tecnologias

- Java (sem Kotlin)
- Android SDK: `minSdk 31`, `targetSdk 37` e `compileSdk 37`
- AndroidX AppCompat, Material e ConstraintLayout
- Gradle com Kotlin DSL
- Nenhuma biblioteca de rede ou de terceiros para os desafios; a comunicação é via Intents e componentes do Android

## Como rodar

1. Clone este repositório e abra o projeto no Android Studio.
2. Instale o aplicativo alvo `io.hextree.attacksurface` no mesmo dispositivo/emulador. Ele é obtido pelo curso do Hextree.io e **não** está incluído aqui.
3. Sincronize o Gradle e rode o app.
4. Abra a tela principal do FlagQuest e escolha o desafio. Em alguns casos, será necessário abrir o app alvo e navegar até a activity da flag.
5. Para acompanhar o que chega nos Intents, use o `Utils.dumpIntent(...)` e o Logcat.

Build pela linha de comando:

```bash
./gradlew assembleDebug
```

## Estrutura

```text
app/src/main/java/com/example/flagquest/
├── MainActivity.java
├── SimpleAttack.java
├── Flag4Activity.java
├── Flags5To6Activity.java
├── Flag5And6Helper.java
├── LifeCycleFlag7Helper.java
├── HextreeReceivingIntentActivity.java
├── ImplicitIntentActivity.java
├── DeeplinkBuilderActivity.java
├── LogInHijack.java
├── CamTestActivity.java
└── Utils.java
```

## Convenções do projeto

- **Código** (classes, métodos, variáveis e constantes) em inglês, seguindo o padrão do Android/Java.
- **Comentários, mensagens de commit e documentação** em português.
- Essa mistura é intencional: é assim que me sinto confortável programando. Este é um hobby, não o meu foco profissional como desenvolvedor.

## Aviso

Este é um projeto pessoal de estudo. Use as técnicas apresentadas aqui apenas no seu próprio dispositivo/emulador e contra o app de laboratório fornecido pelo curso. Não use este material contra aplicativos de terceiros sem autorização.

O aplicativo `io.hextree.attacksurface`, o laboratório e as flags pertencem ao Hextree.io. Este repositório não é afiliado oficialmente ao curso.

## Licença

Este projeto está licenciado sob a licença MIT. Veja [LICENSE](LICENSE).

## Status

Projeto em andamento e sem compromisso de manutenção. O código é experimental, com atalhos e valores específicos de cada desafio; não é um exemplo de arquitetura limpa nem uma ferramenta de ataque pronta para uso.
