# Mapa dos projetos Stremio + SmartTube

Este documento é a referência de separação dos dois projetos independentes. Consultar antes de abrir issues, criar branches, editar código, configurar CI ou gerar artefactos.

## Projeto A: StremioSmartTubeTV

- **Repositório:** https://github.com/wendalllaire/StremioSmartTubeTV
- **Tipo:** aplicação Android nativa para Android TV / TV Box.
- **Objetivo:** receber links públicos do YouTube enviados pelo Stremio e abrir esses links na aplicação SmartTube oficial.
- **Reprodução:** usa o player original do SmartTube. Não implementa um player próprio.
- **Tecnologias/artefactos:** Android, Java/Gradle, AndroidManifest, APK, testes Android e workflow Android CI.
- **Palavras-chave:** `ACTION_VIEW`, `UriRouter`, `org.smarttube.stable`, `org.smarttube.beta`, APK.

## Projeto B: StremioSmartTubeAddon

- **Repositório:** https://github.com/wendalllaire/StremioSmartTubeAddon
- **Tipo:** add-on independente do Stremio.
- **Objetivo:** recriar a experiência SmartTube dentro do Stremio, através de um add-on próprio, sem depender da aplicação Android encaminhadora do Projeto A.
- **Reprodução:** experiência integrada no Stremio, dentro dos limites suportados pelo protocolo e pelo cliente. Não deve assumir que consegue invocar o player SmartTube oficial.
- **Tecnologias/artefactos previstos:** Stremio Addon SDK, catálogo/metadados/recursos suportados pelo protocolo Stremio, serviço do add-on, testes próprios e pipeline próprio.
- **Palavras-chave:** Stremio Addon SDK, manifest, catalog, meta, stream, serviço add-on.

> **Estado da separação:** ambos os repositórios existem. O Projeto A permanece neste repositório; o Projeto B está separado em `StremioSmartTubeAddon`. Cada um tem documentação e deverá manter código, branches, issues, workflows, releases e artefactos próprios.

## Regras anti-mistura

1. Nunca implementar os dois produtos no mesmo repositório.
2. Nunca criar branches do Projeto B dentro de `StremioSmartTubeTV`.
3. Nunca adicionar o código Android encaminhador, o seu Manifest, os seus testes ou o seu APK ao repositório do add-on.
4. Nunca adicionar o serviço/add-on Stremio, o seu catálogo, manifest ou workflows do add-on ao repositório Android.
5. Cada projeto tem issues, milestones, branches, workflows, releases e artefactos próprios.
6. Antes de qualquer alteração, confirmar o nome do repositório e ler este mapa. Se a tarefa mencionar "abrir SmartTube oficial", trabalhar no Projeto A. Se mencionar "recriar SmartTube dentro do Stremio" ou "add-on independente", trabalhar exclusivamente no Projeto B.
7. Não copiar código ou configurações entre projetos sem necessidade técnica demonstrada e documentação explícita.
8. Um APK só pertence ao Projeto A. O add-on independente deve ser publicado e testado como add-on/serviço Stremio, não como APK Android, salvo se surgir um componente Android separado e aprovado.

## Nota sobre capacidades

Um add-on Stremio não deve ser descrito como se controlasse automaticamente a aplicação SmartTube. O add-on só pode oferecer os recursos suportados pelo protocolo Stremio e pelos clientes. Qualquer integração com player externo deve ser tratada como uma capacidade separada e validada em dispositivos reais.
