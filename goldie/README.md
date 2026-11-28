# goldie — screenshots da App Store

Configuração para gerar os screenshots e o preview do OpenSetlist com o goldie do fork
[`ahmadasrizalmi/goldie`](https://github.com/ahmadasrizalmi/goldie), branch
`feat/svg-device-mockups` (commit `4768da3`).

## Dispositivos

- `iphone-6.9` — iPhone 17 Pro Max (App Store, 1320×2868).
- `android-tablet-11` — Android Tablet 11 em **retrato** (1731×2747), no lugar do iPad.

O fork traz o `android-tablet-11` em paisagem. O patch `android-tablet-portrait.patch`
deste diretório deixa o device, a geometria da moldura e os SVGs/PNGs em retrato.
Aplique-o no checkout do fork antes de usar o config:

```bash
git clone -b feat/svg-device-mockups https://github.com/ahmadasrizalmi/goldie.git
cd goldie
git checkout 4768da3
git apply /path/to/app-open-setlist/goldie/android-tablet-portrait.patch
bun install
bun run studio:build
```

O config fica em `goldie/goldie.config.ts`. Todos os comandos precisam de:

```bash
export GOLDIE_CONFIG=/path/to/app-open-setlist/goldie/goldie.config.ts
export GOLDIE=/path/to/goldie
```

## Neste Linux (prévia, não upload-ready)

É possível capturar apenas o Android. O iPhone exige macOS + Xcode + simulador iOS.

```bash
export GOLDIE_CONFIG=$PWD/goldie/goldie.config.ts
export GOLDIE=/tmp/opencode/goldie-branch

# AVD Pixel Tablet retrato (perfil pixel_tablet)
$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager create avd \
  -n Pixel_Tablet_11 -d pixel_tablet \
  -k 'system-images;android-37.0;google_apis_playstore;x86_64' --force
$ANDROID_HOME/emulator/emulator -avd Pixel_Tablet_11 \
  -no-snapshot-load -gpu swiftshader_indirect -no-boot-anim -grpc 8556 &

# O argent usa o bridge gRPC do emulador, que precisa escutar em IPv4.
adb shell settings put system accelerometer_rotation 0
adb shell wm user-rotation lock 1

bun "$GOLDIE/src/cli.ts" capture --device android-tablet-11 --locale pt-BR
./goldie/export.sh
bun "$GOLDIE/src/cli.ts" studio --no-open
```

`export.sh` roda `frame` → `preview` → `manifest` → `verify` com o device e o
locale corretos e usa automaticamente as escolhas salvas pelo studio em
`goldie/goldie.design.json`. Não use `goldie frame` sem `--device`: sem essa flag
o goldie tenta todos os devices do config, inclui o `iphone-6.9` e falha com
`No capture manifest at .../iphone-6.9/manifest.json` neste Linux. Para gerar os
assets do iPhone, rode o comando no macOS (com `capture` antes do `frame`).

No Linux, a gravação de tela do argent falha no último segmento do preview
(`screen-recording-stop` sem arquivo de vídeo). Se isso acontecer, as capturas
de tela já salvas em `goldie/out/raw/android-tablet-11/` podem virar clipes com
`ffmpeg` (estática com fade, 1080×1728, 30 fps, H.264), seguidos de um
`manifest.json` com `screenshots` e `preview.clips` apontando para os arquivos.
O `preview` do goldie apenas concatena os clipes e adiciona áudio AAC silencioso.

Os arquivos ficam em `goldie/out/screenshots/android-tablet-11/pt-BR/` e o studio
em `http://localhost:4321`. Eles são **pré-visualizações de design**: vêm de um
emulador Android, usam moldura e texto promocional e não devem ser enviados à
App Store.

## No macOS (assets reais para upload)

1. Abra o projeto iOS no Xcode e faça o build Release do simulador.
2. Aponte `OSL_IOS_APP` para o `.app` resultante se não estiver no caminho padrão:

   ```bash
   export OSL_IOS_APP=/path/to/Build/Products/Release-iphonesimulator/OpenSetList.app
   ```

3. Com o simulador iPhone 17 Pro Max disponível:

   ```bash
   bun "$GOLDIE/src/cli.ts" doctor
   bun "$GOLDIE/src/cli.ts" all --device iphone-6.9 --locale pt-BR
   ```

Para iPad real, troque `iphone-6.9` por `ipad-13` no `devices` do config e use uma
das variantes `ipad-pro-13-*`. O preview da App Store deve ser gerado no iOS sem
moldura e sem legendas; o preview Android serve apenas para conferir ritmo e
navegação.

## Fluxos

Os fluxos em `.argent/flows/store-*` usam rótulos visíveis da UI (`Todas as
Músicas`, `Garota de Ipanema`, `Set Lists`, `MPB Classics`). O app semeia seis
músicas de exemplo e duas setlists na primeira execução, então os fluxos não
dependem de dados importados.
