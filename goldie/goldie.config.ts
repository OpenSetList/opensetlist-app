import { dirname, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const appRoot = resolve(dirname(fileURLToPath(import.meta.url)), "..");

const config = {
  appRoot,
  appPath:
    process.env.OSL_IOS_APP ??
    `${process.env.HOME}/Library/Developer/Xcode/DerivedData/OpenSetList/Build/Products/Release-iphonesimulator/OpenSetList.app`,
  bundleId: "com.opensetlist.app",
  android: {
    appPath: "../androidApp/build/outputs/apk/release/opensetlist-release.apk",
    applicationId: "com.opensetlist.app",
  },
  devices: ["iphone-6.9", "android-tablet-11"],
  locales: ["pt-BR"],
  appearance: "light",
  frame: {
    variant: {
      "iphone-6.9": "17-pro-blue",
      "android-tablet-11": "android-tablet-porcelain",
    },
  },
  theme: {
    background: "linear-gradient(160deg, #101C33 0%, #1D3157 55%, #0A1122 100%)",
    headlineColor: "#FFFFFF",
    subheadColor: "#C9D6EA",
    fontFamily: '"DM Sans", system-ui, sans-serif',
    copyHeightRatio: 0.22,
    deviceWidthRatio: 0.82,
    template: ["hero", "classic", "offset", "copy-below", "minimal"],
    layout: "classic",
  },
  store: {
    name: "OpenSetlist",
    subtitle: { "pt-BR": "Cifras e setlists no bolso" },
    developer: "Ruanitto",
    category: "Music",
    rating: 4.8,
    ratingCount: "1.2K avaliações",
    ageRating: "4+",
    price: "Grátis",
    description: {
      "pt-BR":
        "OpenSetlist é um gerenciador de músicas e setlists para músicos. Organize seu repertório com cifras em ChordPro, monte roteiros de apresentação e compartilhe tudo em formato .osl.",
    },
  },
  scenes: [
    {
      kind: "screenshot",
      id: "songs",
      flow: "store-01-songs",
      headline: { "pt-BR": "Seu repertório sempre à mão" },
      subhead: { "pt-BR": "Todas as suas cifras organizadas em um só lugar." },
    },
    {
      kind: "screenshot",
      id: "chords",
      flow: "store-02-chords",
      headline: { "pt-BR": "Cifras que acompanham o show" },
      subhead: { "pt-BR": "Transponha, ajuste a letra e siga o roteiro sem parar." },
    },
    {
      kind: "screenshot",
      id: "setlists",
      flow: "store-03-setlists",
      headline: { "pt-BR": "Monte o roteiro da noite" },
      subhead: { "pt-BR": "Setlists com músicas, ordem e duração prontas para tocar." },
    },
    {
      kind: "screenshot",
      id: "setlist",
      flow: "store-04-setlist",
      headline: { "pt-BR": "Tudo em ordem no palco" },
      subhead: { "pt-BR": "Arraste, reordene e abra a próxima música em um toque." },
    },
    {
      kind: "screenshot",
      id: "search",
      flow: "store-05-search",
      headline: { "pt-BR": "Ache a música certa em segundos" },
      subhead: { "pt-BR": "Busque por título, artista ou trecho da letra." },
    },
    {
      kind: "preview",
      id: "preview",
      segments: [
        { id: "browse", flow: "store-preview-01-browse" },
        { id: "chords", flow: "store-preview-02-chords" },
        { id: "setlists", flow: "store-preview-03-setlists", holdSeconds: 2 },
      ],
    },
  ],
};

export default config;
