# StremioSmartTubeTV

> **Projeto externo: aplicação Android que encaminha links YouTube do Stremio para o SmartTube oficial.**
>
> Este repositório não contém o add-on independente que recria a experiência SmartTube dentro do Stremio. Esse segundo projeto está em [wendalllaire/StremioSmartTubeAddon](https://github.com/wendalllaire/StremioSmartTubeAddon).

## Objetivo

Aplicação complementar para Android TV / TV Box que recebe um link público do YouTube enviado por um leitor externo e abre o vídeo na aplicação oficial SmartTube.

- Regista-se como destino Android para links YouTube através de `ACTION_VIEW`.
- Regista o tipo MIME `video/*` usado pelo Stremio Android no intent externo (`video/any`), com esquema HTTPS e sem restringir o domínio do stream. O encaminhador continua a aceitar apenas URLs YouTube validados.
- Aceita URLs de vídeos normais, Shorts, diretos curtos `youtu.be`, embeds, lives, pesquisas e o esquema `vnd.youtube://`.
- Valida o host, caminho e ID do vídeo antes de encaminhar. Não aceita URLs arbitrárias.
- Suporta SmartTube Beta (`org.smarttube.beta`) e Stable (`org.smarttube.stable`), com preferência configurável e fallback para a outra variante.
- Não extrai URLs privados de reprodução, descarrega, reempacota nem redistribui conteúdo ou APKs SmartTube.
- Não requer permissões de Internet, armazenamento, microfone ou acessibilidade.

## Como a cadeia de reprodução funciona

`Stremio → leitor externo → Stremio SmartTube TV → SmartTube oficial`

1. Stremio tem de estar configurado para utilizar um leitor externo.
2. O leitor externo tem de enviar o endereço original do YouTube por um intent Android `ACTION_VIEW`, com o esquema HTTPS e MIME `video/any`.
3. O filtro Android declara `https + video/*`, sem restrição de domínio, para que o sistema a possa listar para streams de diferentes fornecedores. A aplicação valida o URL recebido e só encaminha domínios YouTube suportados.
4. O Android encaminha o URL para esta aplicação.
5. Esta aplicação valida o URL e tenta abrir o SmartTube preferido, com fallback para a outra variante instalada.

### Limite essencial: URL externo vs. ytId

Um stream Stremio com `ytId` é reproduzido pelo leitor YouTube integrado do Stremio. Não é um URL externo e, por isso, não é encaminhado automaticamente para esta aplicação. Para esta ponte funcionar, o stream tem de chegar como um URL YouTube (por exemplo, `https://www.youtube.com/watch?v=VIDEO_ID`) e o cliente Stremio tem de o entregar ao leitor externo.

Assim, a compatibilidade não pode ser garantida apenas pela instalação da aplicação. Tem de ser confirmada com a versão concreta do Stremio, o add-on/origem do stream e o dispositivo Android.

## Diagnóstico: quando a aplicação não aparece no Stremio

A opção **External** ativa o leitor externo; não abre, por si só, a lista de aplicações. O Android mostra os destinos compatíveis quando o Stremio inicia um stream externo através de um intent `ACTION_VIEW` com MIME `video/any`.

- Um stream que contém um URL `https://...` pode ser encaminhado pelo Android para um leitor externo compatível.
- Um stream Stremio que contém apenas `ytId` é um identificador interno do leitor YouTube integrado. Não é um URL e não chega à aplicação Android como intent externo.
- Esta bridge não converte `ytId` em URL nem modifica add-ons. Apenas recebe intents externos e aceita URLs públicos do YouTube para os encaminhar ao SmartTube oficial.

Por isso, a validação da bridge deve usar um stream com URL externo. A pesquisa e os catálogos que usam `ytId` não demonstram, por si só, a compatibilidade do leitor externo.

## SmartTube oficial

Instale Stable ou Beta apenas através dos canais do projeto oficial: https://github.com/yuliskov/SmartTube. O projeto confirma os pacotes `org.smarttube.beta` e `org.smarttube.stable` e recebe intents Android de URLs YouTube.

## Build local

Requer JDK 17, Android SDK Platform 35, Build Tools 35.0.0 e Gradle 8.9.

```bash
gradle testDebugUnitTest
gradle assembleDebug
```

O APK fica em `app/build/outputs/apk/debug/app-debug.apk`.

## CI

The Android intent verification uses a real Android Emulator image. It installs the generated APK, asks the Android Package Manager to resolve the same implicit intent used by Stremio Android (`ACTION_VIEW`, HTTPS, `video/any`, DEFAULT and BROWSABLE), checks both a YouTube URL and a generic HTTPS video URL, then launches the YouTube intent and confirms that `MainActivity` is opened.

On Linux runners where KVM is unavailable, the workflow permits Android Emulator's software TCG mode through `ANDROID_I_WANT_MY_TCG=yes`. The debug APK is uploaded before emulator verification so it remains available even if emulator startup fails.

O workflow `.github/workflows/android.yml`:
- usa JDK 17 e Gradle 8.9;
- instala Android SDK Platform 35 e Build Tools 35.0.0;
- verifica automaticamente o contrato genérico `ACTION_VIEW + DEFAULT + https + video/*`, sem restrição de host;
- executa os testes unitários de encaminhamento;
- compila o APK debug;
- publica o APK como artifact durante 14 dias.

A CI não instala SmartTube nem executa o Stremio. Por isso, não pode provar sozinha a reprodução externa real.

## Protocolo de validação num dispositivo físico

1. Instale o APK `StremioSmartTubeTV-debug` produzido pela CI, por cima da versão anterior.
2. Instale SmartTube Stable ou Beta a partir do projeto oficial.
3. Abra esta aplicação uma vez e escolha qual variante SmartTube deve ser preferida.
4. No Stremio Android TV, active **Settings → Playback → External Player** (a designação pode variar conforme a versão).
5. Escolha um stream com URL externo. A aplicação só consegue encaminhar para SmartTube endereços públicos do YouTube; streams `ytId` continuam no leitor integrado do Stremio.
6. Quando o Android apresentar a escolha da aplicação, selecione **Stremio SmartTube TV**. Se o stream não for um URL YouTube público, a aplicação mostrará que o endereço não é suportado.
7. Confirme se o vídeo abre no SmartTube preferido. Repita com a variante preferida ausente para testar o fallback.

### Teste isolado da ponte

Também pode validar a aplicação sem depender do Stremio, abrindo um URL YouTube num navegador e escolhendo esta aplicação como destino:

```text
https://www.youtube.com/watch?v=aqz-KE-bpKQ
```

Este teste valida Android `ACTION_VIEW → Stremio SmartTube TV → SmartTube`, mas não prova que Stremio envia o URL nesse formato.

## Separação obrigatória dos projetos

- **Este repositório:** `wendalllaire/StremioSmartTubeTV`, aplicação Android encaminhadora e APK.
- **Outro projeto:** `wendalllaire/StremioSmartTubeAddon`, add-on independente Stremio.

Não colocar neste repositório o serviço Node.js, manifesto, catálogos ou workflows do add-on. Não colocar no outro repositório código Android, intents, Manifest Android ou APKs.

Ver [PROJECTS.md](PROJECTS.md) para a matriz de separação.

## Licença

Código original MIT. SmartTube é independente; este repositório não contém código nem binários SmartTube.
