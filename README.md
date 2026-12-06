# Moonait Gaming — Build 001

Primeiro esqueleto Android nativo do frontend Moonait Gaming.

## O que já existe
- Interface escura inspirada em dashboards de console, com identidade própria.
- Navegação entre Início, Biblioteca, Coleções e Configurações.
- Varredura inicial de aplicativos com atividade de launcher.
- Identificação indicativa da categoria Android GAME.
- Abertura do aplicativo selecionado.

## Limitações desta primeira build
- A varredura lista aplicativos iniciáveis, não apenas jogos.
- A categoria GAME depende de como cada aplicativo foi publicado.
- Ports e emuladores podem precisar ser classificados manualmente.
- Ainda não há capas, metadados, favoritos persistentes, perfis ou importação de ROMs.
- QUERY_ALL_PACKAGES é uma permissão ampla; esta build é destinada a instalação própria/sideload e precisa ser revista antes de qualquer publicação em loja.

## Construção
Abra a pasta como projeto Gradle em um ambiente Android compatível com Kotlin, Android Gradle Plugin 8.7.3 e SDK 35.
