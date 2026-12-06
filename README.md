# StremioSmartTubeTV

> **Projeto 1 de 2: integração Android com o SmartTube oficial.**
>
> Este repositório é exclusivamente da aplicação Android que recebe links YouTube enviados pelo Stremio e encaminha a reprodução para o SmartTube original. **Não é o add-on independente que recria a experiência SmartTube dentro do Stremio.**

## Objetivo deste repositório

Aplicação complementar para Android TV / TV Box que aproveita o reprodutor original do SmartTube.

- Regista-se como destino Android para links YouTube (`ACTION_VIEW`).
- Aceita vídeos normais, Shorts, links `youtu.be`, pesquisas e `vnd.youtube://`.
- Valida hosts e IDs. Não aceita URLs arbitrárias.
- Suporta SmartTube Beta (`org.smarttube.beta`) e Stable (`org.smarttube.stable`), com preferência configurável e fallback automático.
- Não extrai, descarrega, reempacota nem redistribui conteúdo ou APKs SmartTube.
- Não requer permissões de Internet, armazenamento, microfone ou acessibilidade.

## Limitação funcional

O Stremio precisa estar configurado para usar um leitor externo. A compatibilidade depende de o Stremio enviar o URL original do YouTube ao leitor externo. Streams `ytId` tratados pelo leitor interno podem não passar por esta aplicação. Esta versão é um encaminhador de links, não um add-on que obtém URLs privados de reprodução nem uma recriação da interface SmartTube.

## SmartTube oficial

Instale Stable ou Beta apenas através dos canais do projeto oficial: https://github.com/yuliskov/SmartTube . Evite APKs de terceiros.

## Build e testes

Requer JDK 17, Android SDK Platform 35 e Gradle 8.9. Execute:

```bash
gradle testDebugUnitTest
gradle assembleDebug
```

O APK fica em `app/build/outputs/apk/debug/app-debug.apk`.

## CI

O workflow `.github/workflows/android.yml` executa testes unitários, build debug e publica o APK como artifact.

## Separação obrigatória dos projetos

O projeto complementar, que pretende **recriar a experiência SmartTube dentro do Stremio como add-on independente**, deve viver num repositório GitHub separado, proposto como:

**`wendalllaire/StremioSmartTubeAddon`**

Não colocar nesse repositório ficheiros, workflows, issues, branches, commits ou APKs do add-on independente. Da mesma forma, o repositório do add-on não deve receber código Android encaminhador, integração `ACTION_VIEW` ou alterações destinadas a abrir a aplicação SmartTube oficial.

Ver [PROJECTS.md](PROJECTS.md) para a matriz de separação e regras de trabalho.

## Licença

Código original MIT. SmartTube é independente; este repositório não contém código nem binários SmartTube.
