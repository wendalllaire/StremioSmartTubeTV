# StremioSmartTubeTV

Aplicação complementar Android TV que recebe links públicos do YouTube encaminhados pelo Stremio e abre-os no SmartTube oficial. Suporta SmartTube Beta (`org.smarttube.beta`) e Stable (`org.smarttube.stable`), com preferência configurável e fallback automático.

## O que faz
- Regista-se como destino Android para links YouTube (`ACTION_VIEW`).
- Aceita vídeos normais, Shorts, links `youtu.be`, pesquisas e `vnd.youtube://`.
- Valida hosts e IDs. Não aceita URLs arbitrárias.
- Não extrai, descarrega, reempacota nem redistribui conteúdo ou APKs SmartTube.
- Não requer permissões de Internet, armazenamento, microfone ou acessibilidade.

## Limitação
O Stremio precisa estar configurado para usar um leitor externo. A compatibilidade depende de o Stremio enviar o URL original do YouTube ao leitor externo. Streams `ytId` tratados pelo leitor interno podem não passar por esta aplicação. Esta versão é um encaminhador de links, não um add-on que obtém URLs privados de reprodução.

## SmartTube
Instale Stable ou Beta apenas através dos canais do projeto oficial: https://github.com/yuliskov/SmartTube . Evite APKs de terceiros.

## Build e testes
Requer JDK 17, Android SDK Platform 35 e Gradle 8.9. Execute `gradle testDebugUnitTest` e `gradle assembleDebug`. O APK fica em `app/build/outputs/apk/debug/app-debug.apk`.

## CI
O workflow `.github/workflows/android.yml` executa testes unitários, build debug e publica o APK como artifact.

## Licença
Código original MIT. SmartTube é independente; este repositório não contém código nem binários SmartTube.
