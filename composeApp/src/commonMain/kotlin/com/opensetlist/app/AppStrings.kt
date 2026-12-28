package com.opensetlist.app

import androidx.compose.runtime.mutableStateOf

object AppStrings {
    private val currentLanguage = mutableStateOf(LANGUAGE_PORTUGUESE)

    private val ptBr = mapOf(
        "appName" to "OpenSetlist",
        "splashDevelopedBy" to "Desenvolvido por Ruanitto",
        "loadingSongs" to "Carregando músicas...",
        "cancel" to "Cancelar",
        "save" to "Salvar",
        "delete" to "Excluir",
        "create" to "Criar",
        "close" to "Fechar",
        "name" to "Nome",
        "back" to "Voltar",
        "menu" to "Menu",
        "allSongsTitle" to "Todas as Músicas",
        "setlistsTitle" to "Set Lists",
        "artistsTitle" to "Artistas",
        "tagsTitle" to "Tags",
        "settingsTitle" to "Configurações",
        "aboutTitle" to "Sobre",
        "aboutDescription" to "OpenSetlist é um gerenciador de músicas e setlists para músicos. Organize seu repertório com cifras em ChordPro, monte roteiros de apresentação e compartilhe tudo em formato .osl.",
        "aboutDevelopedBy" to "Desenvolvido com amor ❤\uFE0F por Rafael Gomes",
        "editSongTitle" to "Editar Música",
        "searchSongsPlaceholder" to "Buscar músicas e setlists...",
        "searchSetlistsPlaceholder" to "Buscar setlist por nome ou local...",
        "searchArtistsPlaceholder" to "Buscar artistas...",
        "searchTagsPlaceholder" to "Buscar tags...",
        "searchSongsToAddPlaceholder" to "Buscar músicas...",
        "setlistsHeader" to "SETLISTS",
        "songsHeader" to "MÚSICAS",
        "noSetlistsYet" to "Nenhuma setlist ainda",
        "noSetlistsFound" to "Nenhuma setlist encontrada",
        "emptySetlist" to "Setlist vazia",
        "dragToReorderHint" to "Toque e arraste para reordenar as músicas.",
        "allSongsInSetlist" to "Todas as músicas já estão nesta setlist.",
        "noArtists" to "Nenhum artista cadastrado",
        "noTags" to "Nenhuma tag cadastrada",
        "noSongsOfArtist" to "Nenhuma música deste artista",
        "noSongsWithTag" to "Nenhuma música com esta tag",
        "noSongsFound" to "Nenhuma música encontrada",
        "titleLabel" to "Título",
        "artistLabel" to "Artista",
        "keyLabel" to "Tom",
        "bpmLabel" to "BPM",
        "capoLabel" to "Capo",
        "transposeLabel" to "Transpor",
        "durationLabel" to "Duração",
        "compassoLabel" to "Compasso",
        "youtubeLinkLabel" to "Link do YouTube",
        "bodyLabel" to "Letra / Cifra (ChordPro)",
        "metadataTab" to "Metadados",
        "chordProTab" to "Texto ChordPro",
        "youtubePlaceholder" to "https://youtube.com/watch?v=...",
        "locationPlaceholder" to "ex.: Bar do Zé",
        "dateLabel" to "Data",
        "locationLabel" to "Local",
        "timeLabel" to "Horário",
        "clearDate" to "Limpar data",
        "newTagPlaceholder" to "Nova tag",
        "newSong" to "Nova música",
        "newSetlist" to "Nova setlist",
        "newArtist" to "Novo artista",
        "newTag" to "Nova tag",
        "addSong" to "Adicionar música",
        "addSongs" to "Adicionar músicas",
        "editSetlist" to "Editar setlist",
        "editArtist" to "Editar artista",
        "editTag" to "Editar tag",
        "renameArtist" to "Renomear artista",
        "renameTag" to "Renomear tag",
        "deleteSetlist" to "Excluir setlist",
        "deleteSong" to "Excluir música",
        "deleteArtist" to "Excluir artista",
        "deleteTag" to "Excluir tag",
        "shareSetlist" to "Compartilhar setlist",
        "reorder" to "Reordenar",
        "removeFromSetlist" to "Remover da setlist",
        "addTag" to "Adicionar tag",
        "importPro" to "Importar .pro",
        "exportPro" to "Exportar .pro",
        "edit" to "Editar",
        "moreOptions" to "Mais opções",
        "viewOnYoutube" to "Ver no YouTube",
        "transposeMinusOne" to "Transpor -1",
        "transposePlusOne" to "Transpor +1",
        "decreaseFont" to "Diminuir letra",
        "increaseFont" to "Aumentar letra",
        "showChords" to "Mostrar acordes",
        "hideChords" to "Ocultar acordes",
        "autoScroll" to "Rolagem automática",
        "pedalBluetooth" to "Pedal Bluetooth",
        "speedLabel" to "Velocidade:",
        "decreaseSpeed" to "Diminuir velocidade",
        "increaseSpeed" to "Aumentar velocidade",
        "sortNameAsc" to "Nome (A-Z)",
        "sortNameDesc" to "Nome (Z-A)",
        "sortArtistAsc" to "Artista (A-Z)",
        "sortArtistDesc" to "Artista (Z-A)",
        "sortCreatedAsc" to "Criação (antigas)",
        "sortCreatedDesc" to "Criação (recentes)",
        "sortLocationAsc" to "Local (A-Z)",
        "sortLocationDesc" to "Local (Z-A)",
        "sortDateAsc" to "Data (crescente)",
        "sortDateDesc" to "Data (decrescente)",
        "sortSongsAsc" to "Menos músicas",
        "sortSongsDesc" to "Mais músicas",
        "restoreBackup" to "Restaurar backup",
        "restoreBackupConfirm" to "Isso substituirá todos os dados atuais pelos dados do backup. Continuar?",
        "restore" to "Restaurar",
        "backupDbTitle" to "Backup do banco de dados",
        "exportFullBackup" to "Exportar backup completo (.db)",
        "exportFullBackupSubtitle" to "Copia o banco SQLite inteiro, pronto para uso externo",
        "importBackup" to "Importar backup (.db)",
        "importBackupSubtitle" to "Restaura todos os dados a partir de um arquivo .db",
        "cloudTitle" to "Nuvem",
        "cloudSyncSubtitle" to "Escolha Google Drive ou Dropbox no seletor do sistema",
        "syncTitle" to "Sincronizar",
        "appearanceTitle" to "Aparência",
        "darkMode" to "Modo escuro",
        "keepScreenOnTitle" to "Manter tela acesa",
        "keepScreenOnViewer" to "Visualização de música",
        "keepScreenOnPlaylist" to "Playlist",
        "keepScreenOnAlways" to "O tempo todo",
        "googleDrive" to "Google Drive",
        "dropbox" to "Dropbox",
        "exportToGoogleDrive" to "Exportar para Google Drive",
        "importFromGoogleDrive" to "Importar do Google Drive",
        "exportToDropbox" to "Exportar para Dropbox",
        "importFromDropbox" to "Importar do Dropbox",
        "songsSectionTitle" to "Músicas",
        "exportAllSongs" to "Exportar todas as músicas",
        "importSongsBatch" to "Importar músicas (em lote)",
        "setlistHelperTitle" to "SetList Helper",
        "importSetlistHelper" to "Importar backup do SetList Helper",
        "importSetlistHelperSubtitle" to "Restaura músicas e setlists de um backup .db",
        "importSharedSetlist" to "Importar setlist compartilhada",
        "importSong" to "Importar música",
        "fromInternet" to "Da internet",
        "onlineSearchTitle" to "Buscar cifras na internet",
        "onlineSearchPlaceholder" to "Ex.: Artista - Música · URL",
        "onlineSearchAction" to "Buscar",
        "cifraClubSource" to "Cifra Club",
        "ultimateGuitarSource" to "Ultimate Guitar",
        "googleSource" to "Da internet",
        "searchRunning" to "Buscando...",
        "onlineSearchFailed" to "Falha ao buscar. Verifique sua conexão e tente de novo.",
        "noCifraFound" to "Nenhuma cifra encontrada",
        "openInEditor" to "Abrir no editor",
        "importChordSheet" to "Importar",
        "tuningLabel" to "Afinação",
        "justChordsTitle" to "JustChords",
        "importJustChords" to "Importar setlist JustChords (.chopro/.jcarchive)",
        "importJustChordsSubtitle" to "Importa setlist exportada do app JustChords",
        "justChordsImportFailed" to "Falha ao importar setlist JustChords",
        "restoreBackupLogTitle" to "Restauração de backup",
        "importSongsLogTitle" to "Importação de músicas",
        "importSetLogTitle" to "Importação de setlist",
        "importSetlistHelperLogTitle" to "Importação do SetList Helper",
        "importJustChordsLogTitle" to "Importação do JustChords",
        "justChordsFormat" to "JustChords (.chopro)",
        "justChordsArchiveFormat" to "JustChords (.jcarchive)",
        "opensetlistFormat" to "OpenSetList (.osl)",
        "saveBackupToFile" to "Salvar backup em arquivo",
        "shareBackup" to "Compartilhar backup",
        "importBackupFile" to "Importar backup",
        "saveSongsToFile" to "Salvar todas em .pro (um por música)",
        "shareSongs" to "Compartilhar todas (.osl)",
        "exportArtist" to "Exportar artista com suas músicas",
        "exportTag" to "Exportar tag com suas músicas",
        "importSongs" to "Importar músicas",
        "importSetlistHelperFile" to "Importar backup do SetList Helper",
        "importSetlist" to "Importar setlist",
        "fileSaved" to "Arquivo salvo",
        "fileSaveFailed" to "Falha ao salvar arquivo",
        "contentShared" to "Conteúdo compartilhado",
        "noSongsToExport" to "Nenhuma música para exportar",
        "exportProgressTitle" to "Exportar músicas",
        "proExportWaitingFolder" to "Aguardando escolha da pasta de destino...",
        "proExportCancelled" to "Exportação cancelada",
        "proExportRunning" to "Exportando...",
        "proExportFinished" to "Concluído",
        "proExportClose" to "Concluir",
        "cancelExport" to "Cancelar exportação",
        "cancelExportDialogTitle" to "Cancelar exportação?",
        "cancelExportDialogMessage" to "A exportação será interrompida. Deseja continuar?",
        "invalidBackupFile" to "Arquivo de backup inválido",
        "invalidSongsFile" to "Arquivo de músicas inválido",
        "invalidSetlistFile" to "Arquivo de setlist inválido",
        "invalidImportFile" to "Não foi possível importar este arquivo",
        "invalidDbFile" to "Arquivo .db inválido ou não é um backup deste app",
        "dbReadFailed" to "Falha ao ler o banco de dados",
        "backupRestored" to "Backup restaurado com sucesso",
        "invalidOrEmptyBackup" to "Backup inválido ou vazio",
        "slhImportFailed" to "Falha ao importar backup do SetList Helper",
        "untitledSong" to "Música sem título",
        "unknownArtist" to "Artista desconhecido",
        "newSongTitle" to "Nova música",
        "defaultArtistName" to "Artista",
        "importedSetlistName" to "Setlist importada",
        "deleteConfirmation" to "Excluir \"%s\"?",
        "deleteArtistWithSongs" to "Excluir também as %d músicas deste artista",
        "metaTom" to "Tom",
        "metaTempo" to "Tempo",
        "metaCompasso" to "Compasso",
        "metaDuracao" to "Duração",
        "metaCapo" to "Capo",
        "metaCompositor" to "Compositor",
        "metaLetra" to "Letra",
        "metaAlbum" to "Álbum",
        "metaAno" to "Ano",
        "sharedLinkImported" to "Música importada do link compartilhado",
        "sharedLinkImportFailed" to "Não foi possível importar as cifras deste link",
        "logStarting.fn" to "Iniciando {title}...",
        "logSongImported.fn" to "Importada: {title}",
        "logSetlistImported.fn" to "Setlist: {name}",
        "logRestoreSummary.fn" to "Backup com {songCount} música(s) e {setCount} setlist(s)",
        "proExportStarting.fn" to "Iniciando exportação de {count} música(s) em .pro",
        "proExportSongStarted.fn" to "Iniciada: {title}",
        "proExportSongDone.fn" to "Concluída: {title}",
        "proExportSongFailed.fn" to "Falhou: {title}",
        "proExportCompletedFailed.fn" to "Exportação concluída em {seconds} — {saved} salva(s), {failed} falha(s)",
        "proExportCompleted.fn" to "Exportação concluída em {seconds}",
        "editSongTitle.fn" to "Editar {name}",
        "songsCount.fn" to "{count} músicas",
        "setlistsCount.fn" to "{count} setlists",
        "artistsCount.fn" to "{count} artistas",
        "tagsCount.fn" to "{count} tags",
        "songsImported.fn" to "{count} músicas importadas",
        "setlistImported.fn" to "Setlist \"{name}\" importada",
        "slhImported.fn" to "Importadas {songCount} músicas e {setCount} setlists do SetList Helper",
        "justChordsImported.fn" to "Importadas {songCount} músicas e {setCount} setlist(s) do JustChords",
        "metaKeyValue.fn" to "{label}: {value}",
        "tuningNote.fn" to "(afinação: {tuning})",
        "elapsedSeconds.fn" to "{whole},{fraction} s",
        "shareAction" to "Compartilhar",
        "importAction" to "Importar",
        "exportProBatch" to "Exportar músicas (.pro)",
        "languageTitle" to "Idioma",
        "languagePortuguese" to "Português",
        "languageEnglish" to "English",
        "languageRussian" to "Русский",
    )

    private val en = mapOf(
        "appName" to "OpenSetlist",
        "splashDevelopedBy" to "Developed by Ruanitto",
        "loadingSongs" to "Loading songs...",
        "cancel" to "Cancel",
        "save" to "Save",
        "delete" to "Delete",
        "create" to "Create",
        "close" to "Close",
        "name" to "Name",
        "back" to "Back",
        "menu" to "Menu",
        "allSongsTitle" to "All Songs",
        "setlistsTitle" to "Set Lists",
        "artistsTitle" to "Artists",
        "tagsTitle" to "Tags",
        "settingsTitle" to "Settings",
        "aboutTitle" to "About",
        "aboutDescription" to "OpenSetlist is a song and setlist manager for musicians. Organize your repertoire with ChordPro chord sheets, build setlists and share everything as .osl files.",
        "aboutDevelopedBy" to "Made with love ❤️ by Rafael Gomes",
        "editSongTitle" to "Edit Song",
        "searchSongsPlaceholder" to "Search songs and setlists...",
        "searchSetlistsPlaceholder" to "Search setlists by name or location...",
        "searchArtistsPlaceholder" to "Search artists...",
        "searchTagsPlaceholder" to "Search tags...",
        "searchSongsToAddPlaceholder" to "Search songs...",
        "setlistsHeader" to "SETLISTS",
        "songsHeader" to "SONGS",
        "noSetlistsYet" to "No setlists yet",
        "noSetlistsFound" to "No setlists found",
        "emptySetlist" to "Empty setlist",
        "dragToReorderHint" to "Tap and drag to reorder songs.",
        "allSongsInSetlist" to "All songs are already in this setlist.",
        "noArtists" to "No artists yet",
        "noTags" to "No tags yet",
        "noSongsOfArtist" to "No songs by this artist",
        "noSongsWithTag" to "No songs with this tag",
        "noSongsFound" to "No songs found",
        "titleLabel" to "Title",
        "artistLabel" to "Artist",
        "keyLabel" to "Key",
        "bpmLabel" to "BPM",
        "capoLabel" to "Capo",
        "transposeLabel" to "Transpose",
        "durationLabel" to "Duration",
        "compassoLabel" to "Time signature",
        "youtubeLinkLabel" to "YouTube link",
        "bodyLabel" to "Lyrics / Chords (ChordPro)",
        "metadataTab" to "Metadata",
        "chordProTab" to "ChordPro text",
        "youtubePlaceholder" to "https://youtube.com/watch?v=...",
        "locationPlaceholder" to "e.g.: Bar do Zé",
        "dateLabel" to "Date",
        "locationLabel" to "Location",
        "timeLabel" to "Time",
        "clearDate" to "Clear date",
        "newTagPlaceholder" to "New tag",
        "newSong" to "New song",
        "newSetlist" to "New setlist",
        "newArtist" to "New artist",
        "newTag" to "New tag",
        "addSong" to "Add song",
        "addSongs" to "Add songs",
        "editSetlist" to "Edit setlist",
        "editArtist" to "Edit artist",
        "editTag" to "Edit tag",
        "renameArtist" to "Rename artist",
        "renameTag" to "Rename tag",
        "deleteSetlist" to "Delete setlist",
        "deleteSong" to "Delete song",
        "deleteArtist" to "Delete artist",
        "deleteTag" to "Delete tag",
        "shareSetlist" to "Share setlist",
        "reorder" to "Reorder",
        "removeFromSetlist" to "Remove from setlist",
        "addTag" to "Add tag",
        "importPro" to "Import .pro",
        "exportPro" to "Export .pro",
        "edit" to "Edit",
        "moreOptions" to "More options",
        "viewOnYoutube" to "View on YouTube",
        "transposeMinusOne" to "Transpose -1",
        "transposePlusOne" to "Transpose +1",
        "decreaseFont" to "Decrease text size",
        "increaseFont" to "Increase text size",
        "showChords" to "Show chords",
        "hideChords" to "Hide chords",
        "autoScroll" to "Auto scroll",
        "pedalBluetooth" to "Bluetooth pedal",
        "speedLabel" to "Speed:",
        "decreaseSpeed" to "Decrease speed",
        "increaseSpeed" to "Increase speed",
        "sortNameAsc" to "Name (A-Z)",
        "sortNameDesc" to "Name (Z-A)",
        "sortArtistAsc" to "Artist (A-Z)",
        "sortArtistDesc" to "Artist (Z-A)",
        "sortCreatedAsc" to "Creation (oldest)",
        "sortCreatedDesc" to "Creation (newest)",
        "sortLocationAsc" to "Location (A-Z)",
        "sortLocationDesc" to "Location (Z-A)",
        "sortDateAsc" to "Date (ascending)",
        "sortDateDesc" to "Date (descending)",
        "sortSongsAsc" to "Fewest songs",
        "sortSongsDesc" to "Most songs",
        "restoreBackup" to "Restore backup",
        "restoreBackupConfirm" to "This will replace all current data with the backup data. Continue?",
        "restore" to "Restore",
        "backupDbTitle" to "Database backup",
        "exportFullBackup" to "Export full backup (.db)",
        "exportFullBackupSubtitle" to "Copies the entire SQLite database, ready for external use",
        "importBackup" to "Import backup (.db)",
        "importBackupSubtitle" to "Restores all data from a .db file",
        "cloudTitle" to "Cloud",
        "cloudSyncSubtitle" to "Choose Google Drive or Dropbox in the system picker",
        "syncTitle" to "Sync",
        "appearanceTitle" to "Appearance",
        "darkMode" to "Dark mode",
        "keepScreenOnTitle" to "Keep screen on",
        "keepScreenOnViewer" to "Song viewer",
        "keepScreenOnPlaylist" to "Playlist",
        "keepScreenOnAlways" to "All the time",
        "googleDrive" to "Google Drive",
        "dropbox" to "Dropbox",
        "exportToGoogleDrive" to "Export to Google Drive",
        "importFromGoogleDrive" to "Import from Google Drive",
        "exportToDropbox" to "Export to Dropbox",
        "importFromDropbox" to "Import from Dropbox",
        "songsSectionTitle" to "Songs",
        "exportAllSongs" to "Export all songs",
        "importSongsBatch" to "Import songs (batch)",
        "setlistHelperTitle" to "SetList Helper",
        "importSetlistHelper" to "Import SetList Helper backup",
        "importSetlistHelperSubtitle" to "Restores songs and setlists from a .db backup",
        "importSharedSetlist" to "Import shared setlist",
        "languageTitle" to "Language",
        "languagePortuguese" to "Português",
        "languageEnglish" to "English",
        "importSong" to "Import song",
        "fromInternet" to "From the internet",
        "onlineSearchTitle" to "Search chords online",
        "onlineSearchPlaceholder" to "e.g.: Artist - Song · URL",
        "onlineSearchAction" to "Search",
        "cifraClubSource" to "Cifra Club",
        "ultimateGuitarSource" to "Ultimate Guitar",
        "googleSource" to "From the internet",
        "searchRunning" to "Searching...",
        "onlineSearchFailed" to "Search failed. Check your connection and try again.",
        "noCifraFound" to "No chords found",
        "openInEditor" to "Open in editor",
        "importChordSheet" to "Import",
        "tuningLabel" to "Tuning",
        "justChordsTitle" to "JustChords",
        "importJustChords" to "Import JustChords setlist (.chopro/.jcarchive)",
        "importJustChordsSubtitle" to "Imports a setlist exported by the JustChords app",
        "justChordsImportFailed" to "Failed to import JustChords setlist",
        "restoreBackupLogTitle" to "Backup restore",
        "importSongsLogTitle" to "Song import",
        "importSetLogTitle" to "Setlist import",
        "importSetlistHelperLogTitle" to "SetList Helper import",
        "importJustChordsLogTitle" to "JustChords import",
        "justChordsFormat" to "JustChords (.chopro)",
        "justChordsArchiveFormat" to "JustChords (.jcarchive)",
        "opensetlistFormat" to "OpenSetList (.osl)",
        "saveBackupToFile" to "Save backup to file",
        "shareBackup" to "Share backup",
        "importBackupFile" to "Import backup",
        "saveSongsToFile" to "Save all to .pro (one per song)",
        "shareSongs" to "Share all (.osl)",
        "exportArtist" to "Export artist with their songs",
        "exportTag" to "Export tag with their songs",
        "importSongs" to "Import songs",
        "importSetlistHelperFile" to "Import SetList Helper backup",
        "importSetlist" to "Import setlist",
        "fileSaved" to "File saved",
        "fileSaveFailed" to "Failed to save file",
        "contentShared" to "Content shared",
        "noSongsToExport" to "No songs to export",
        "exportProgressTitle" to "Export songs",
        "logStarting.fn" to "Starting {title}...",
        "logSongImported.fn" to "Imported: {title}",
        "logSetlistImported.fn" to "Setlist: {name}",
        "logRestoreSummary.fn" to "Backup with {songCount} song(s) and {setCount} setlist(s)",
        "proExportStarting.fn" to "Starting export of {count} song(s) to .pro",
        "proExportSongStarted.fn" to "Started: {title}",
        "proExportSongDone.fn" to "Done: {title}",
        "proExportSongFailed.fn" to "Failed: {title}",
        "proExportCompletedFailed.fn" to "Export finished in {seconds} — {saved} saved, {failed} failed",
        "proExportCompleted.fn" to "Export finished in {seconds}",
        "proExportWaitingFolder" to "Waiting for the destination folder...",
        "proExportCancelled" to "Export cancelled",
        "proExportRunning" to "Exporting...",
        "proExportFinished" to "Done",
        "proExportClose" to "Finish",
        "cancelExport" to "Cancel export",
        "cancelExportDialogTitle" to "Cancel export?",
        "cancelExportDialogMessage" to "The export will be interrupted. Continue?",
        "invalidBackupFile" to "Invalid backup file",
        "invalidSongsFile" to "Invalid songs file",
        "invalidSetlistFile" to "Invalid setlist file",
        "invalidImportFile" to "Could not import this file",
        "invalidDbFile" to "Invalid .db file or not a backup from this app",
        "dbReadFailed" to "Failed to read the database",
        "backupRestored" to "Backup restored successfully",
        "invalidOrEmptyBackup" to "Invalid or empty backup",
        "slhImportFailed" to "Failed to import SetList Helper backup",
        "untitledSong" to "Untitled song",
        "unknownArtist" to "Unknown artist",
        "newSongTitle" to "New song",
        "defaultArtistName" to "Artist",
        "importedSetlistName" to "Imported setlist",
        "deleteConfirmation" to "Delete \"%s\"?",
        "deleteArtistWithSongs" to "Also delete the %d songs by this artist",
        "metaTom" to "Key",
        "metaTempo" to "Tempo",
        "metaCompasso" to "Time signature",
        "metaDuracao" to "Duration",
        "metaCapo" to "Capo",
        "metaCompositor" to "Composer",
        "metaLetra" to "Lyrics",
        "metaAlbum" to "Album",
        "metaAno" to "Year",
        "editSongTitle.fn" to "Edit {name}",
        "songsCount.fn" to "{count} songs",
        "setlistsCount.fn" to "{count} setlists",
        "artistsCount.fn" to "{count} artists",
        "tagsCount.fn" to "{count} tags",
        "songsImported.fn" to "{count} songs imported",
        "setlistImported.fn" to "Setlist \"{name}\" imported",
        "slhImported.fn" to "Imported {songCount} songs and {setCount} setlists from SetList Helper",
        "justChordsImported.fn" to "Imported {songCount} songs and {setCount} setlist(s) from JustChords",
        "metaKeyValue.fn" to "{label}: {value}",
        "tuningNote.fn" to "(tuning: {tuning})",
        "elapsedSeconds.fn" to "{whole}.{fraction} s",
        "shareAction" to "Share",
        "importAction" to "Import",
        "exportProBatch" to "Export songs (.pro)",
        "sharedLinkImported" to "Song imported from shared link",
        "sharedLinkImportFailed" to "Could not import the chords from this link",
        "languageRussian" to "Русский",
    )

    private val ru = mapOf(
        "appName" to "OpenSetlist",
        "splashDevelopedBy" to "Разработчик: Ruanitto",
        "loadingSongs" to "Загрузка песен...",
        "cancel" to "Отмена",
        "save" to "Сохранить",
        "delete" to "Удалить",
        "create" to "Создать",
        "close" to "Закрыть",
        "name" to "Название",
        "back" to "Назад",
        "menu" to "Меню",
        "allSongsTitle" to "Все песни",
        "setlistsTitle" to "Сет-листы",
        "artistsTitle" to "Исполнители",
        "tagsTitle" to "Теги",
        "settingsTitle" to "Настройки",
        "aboutTitle" to "О приложении",
        "aboutDescription" to "OpenSetlist — менеджер песен и сет-листов для музыкантов. Организуйте репертуар с аккордами в формате ChordPro, составляйте сет-листы для выступлений и делитесь всем в формате .osl.",
        "aboutDevelopedBy" to "Сделано с любовью ❤️ — Rafael Gomes",
        "editSongTitle" to "Редактировать песню",
        "searchSongsPlaceholder" to "Поиск песен и сет-листов...",
        "searchSetlistsPlaceholder" to "Поиск сет-листа по названию или месту...",
        "searchArtistsPlaceholder" to "Поиск исполнителей...",
        "searchTagsPlaceholder" to "Поиск тегов...",
        "searchSongsToAddPlaceholder" to "Поиск песен...",
        "setlistsHeader" to "СЕТ-ЛИСТЫ",
        "songsHeader" to "ПЕСНИ",
        "noSetlistsYet" to "Пока нет сет-листов",
        "noSetlistsFound" to "Сет-листы не найдены",
        "emptySetlist" to "Пустой сет-лист",
        "dragToReorderHint" to "Нажмите и перетащите, чтобы изменить порядок песен.",
        "allSongsInSetlist" to "Все песни уже в этом сет-листе.",
        "noArtists" to "Пока нет исполнителей",
        "noTags" to "Пока нет тегов",
        "noSongsOfArtist" to "Нет песен этого исполнителя",
        "noSongsWithTag" to "Нет песен с этим тегом",
        "noSongsFound" to "Песни не найдены",
        "titleLabel" to "Название",
        "artistLabel" to "Исполнитель",
        "keyLabel" to "Тональность",
        "bpmLabel" to "BPM",
        "capoLabel" to "Каподастр",
        "transposeLabel" to "Транспонирование",
        "durationLabel" to "Длительность",
        "compassoLabel" to "Размер",
        "youtubeLinkLabel" to "Ссылка на YouTube",
        "bodyLabel" to "Текст / Аккорды (ChordPro)",
        "metadataTab" to "Метаданные",
        "chordProTab" to "Текст ChordPro",
        "youtubePlaceholder" to "https://youtube.com/watch?v=...",
        "locationPlaceholder" to "Например: Бар у Жени",
        "dateLabel" to "Дата",
        "locationLabel" to "Место",
        "timeLabel" to "Время",
        "clearDate" to "Очистить дату",
        "newTagPlaceholder" to "Новый тег",
        "newSong" to "Новая песня",
        "newSetlist" to "Новый сет-лист",
        "newArtist" to "Новый исполнитель",
        "newTag" to "Новый тег",
        "addSong" to "Добавить песню",
        "addSongs" to "Добавить песни",
        "editSetlist" to "Редактировать сет-лист",
        "editArtist" to "Редактировать исполнителя",
        "editTag" to "Редактировать тег",
        "renameArtist" to "Переименовать исполнителя",
        "renameTag" to "Переименовать тег",
        "deleteSetlist" to "Удалить сет-лист",
        "deleteSong" to "Удалить песню",
        "deleteArtist" to "Удалить исполнителя",
        "deleteTag" to "Удалить тег",
        "shareSetlist" to "Поделиться сет-листом",
        "reorder" to "Изменить порядок",
        "removeFromSetlist" to "Убрать из сет-листа",
        "addTag" to "Добавить тег",
        "importPro" to "Импорт .pro",
        "exportPro" to "Экспорт .pro",
        "edit" to "Редактировать",
        "moreOptions" to "Ещё",
        "viewOnYoutube" to "Смотреть на YouTube",
        "transposeMinusOne" to "Транспонировать -1",
        "transposePlusOne" to "Транспонировать +1",
        "decreaseFont" to "Уменьшить размер текста",
        "increaseFont" to "Увеличить размер текста",
        "showChords" to "Показать аккорды",
        "hideChords" to "Скрыть аккорды",
        "autoScroll" to "Автопрокрутка",
        "pedalBluetooth" to "Bluetooth-педаль",
        "speedLabel" to "Скорость:",
        "decreaseSpeed" to "Уменьшить скорость",
        "increaseSpeed" to "Увеличить скорость",
        "sortNameAsc" to "Название (А-Я)",
        "sortNameDesc" to "Название (Я-А)",
        "sortArtistAsc" to "Исполнитель (А-Я)",
        "sortArtistDesc" to "Исполнитель (Я-А)",
        "sortCreatedAsc" to "Дата создания (сначала старые)",
        "sortCreatedDesc" to "Дата создания (сначала новые)",
        "sortLocationAsc" to "Место (А-Я)",
        "sortLocationDesc" to "Место (Я-А)",
        "sortDateAsc" to "Дата (по возрастанию)",
        "sortDateDesc" to "Дата (по убыванию)",
        "sortSongsAsc" to "Меньше песен",
        "sortSongsDesc" to "Больше песен",
        "restoreBackup" to "Восстановить резервную копию",
        "restoreBackupConfirm" to "Это заменит все текущие данные данными из резервной копии. Продолжить?",
        "restore" to "Восстановить",
        "backupDbTitle" to "Резервная копия базы данных",
        "exportFullBackup" to "Экспорт полной резервной копии (.db)",
        "exportFullBackupSubtitle" to "Копирует всю базу SQLite, готовую для внешнего использования",
        "importBackup" to "Импорт резервной копии (.db)",
        "importBackupSubtitle" to "Восстанавливает все данные из файла .db",
        "cloudTitle" to "Облако",
        "cloudSyncSubtitle" to "Выберите Google Drive или Dropbox в системном диалоге",
        "syncTitle" to "Импорт и экспорт",
        "appearanceTitle" to "Оформление",
        "darkMode" to "Тёмная тема",
        "keepScreenOnTitle" to "Держать экран включённым",
        "keepScreenOnViewer" to "Просмотр песни",
        "keepScreenOnPlaylist" to "Сет-лист",
        "keepScreenOnAlways" to "Постоянно",
        "googleDrive" to "Google Drive",
        "dropbox" to "Dropbox",
        "exportToGoogleDrive" to "Экспорт в Google Drive",
        "importFromGoogleDrive" to "Импорт из Google Drive",
        "exportToDropbox" to "Экспорт в Dropbox",
        "importFromDropbox" to "Импорт из Dropbox",
        "songsSectionTitle" to "Песни",
        "exportAllSongs" to "Экспорт всех песен",
        "importSongsBatch" to "Пакетный импорт песен",
        "setlistHelperTitle" to "SetList Helper",
        "importSetlistHelper" to "Импорт резервной копии SetList Helper",
        "importSetlistHelperSubtitle" to "Восстанавливает песни и сет-листы из резервной копии .db",
        "importSharedSetlist" to "Импорт сет-листа из файла",
        "importSong" to "Импорт песни",
        "fromInternet" to "Из интернета",
        "onlineSearchTitle" to "Поиск аккордов в интернете",
        "onlineSearchPlaceholder" to "напр.: Исполнитель - Песня · URL",
        "onlineSearchAction" to "Поиск",
        "cifraClubSource" to "Cifra Club",
        "ultimateGuitarSource" to "Ultimate Guitar",
        "googleSource" to "Поиск в Google",
        "searchRunning" to "Поиск...",
        "onlineSearchFailed" to "Не удалось выполнить поиск. Проверьте соединение и попробуйте снова.",
        "noCifraFound" to "Аккорды не найдены",
        "openInEditor" to "Открыть в редакторе",
        "importChordSheet" to "Импорт",
        "tuningLabel" to "Строй",
        "justChordsTitle" to "JustChords",
        "importJustChords" to "Импорт сет-листа JustChords (.chopro/.jcarchive)",
        "importJustChordsSubtitle" to "Импортирует сет-лист, экспортированный из приложения JustChords",
        "justChordsImportFailed" to "Не удалось импортировать сет-лист JustChords",
        "restoreBackupLogTitle" to "Восстановление резервной копии",
        "importSongsLogTitle" to "Импорт песен",
        "importSetLogTitle" to "Импорт сет-листа",
        "importSetlistHelperLogTitle" to "Импорт SetList Helper",
        "importJustChordsLogTitle" to "Импорт JustChords",
        "justChordsFormat" to "JustChords (.chopro)",
        "justChordsArchiveFormat" to "JustChords (.jcarchive)",
        "opensetlistFormat" to "OpenSetList (.osl)",
        "saveBackupToFile" to "Сохранить резервную копию в файл",
        "shareBackup" to "Поделиться резервной копией",
        "importBackupFile" to "Импорт резервной копии",
        "saveSongsToFile" to "Сохранить все песни в .pro (отдельный файл для каждой песни)",
        "shareSongs" to "Поделиться всеми песнями (.osl)",
        "exportArtist" to "Экспортировать исполнителя вместе с его песнями",
        "exportTag" to "Экспортировать песни с этим тегом",
        "importSongs" to "Импорт песен",
        "importSetlistHelperFile" to "Импорт резервной копии SetList Helper",
        "importSetlist" to "Импорт сет-листа",
        "fileSaved" to "Файл сохранён",
        "fileSaveFailed" to "Не удалось сохранить файл",
        "contentShared" to "Контент отправлен",
        "noSongsToExport" to "Нет песен для экспорта",
        "exportProgressTitle" to "Экспорт песен",
        "proExportWaitingFolder" to "Ожидание выбора папки назначения...",
        "proExportCancelled" to "Экспорт отменён",
        "proExportRunning" to "Экспорт...",
        "proExportFinished" to "Готово",
        "proExportClose" to "Завершить",
        "cancelExport" to "Отменить экспорт",
        "cancelExportDialogTitle" to "Отменить экспорт?",
        "cancelExportDialogMessage" to "Экспорт будет прерван. Продолжить?",
        "invalidBackupFile" to "Недопустимый файл резервной копии",
        "invalidSongsFile" to "Недопустимый файл песен",
        "invalidSetlistFile" to "Недопустимый файл сет-листа",
        "invalidImportFile" to "Не удалось импортировать этот файл",
        "invalidDbFile" to "Недопустимый файл .db или это не резервная копия этого приложения",
        "dbReadFailed" to "Не удалось прочитать базу данных",
        "backupRestored" to "Резервная копия успешно восстановлена",
        "invalidOrEmptyBackup" to "Недопустимая или пустая резервная копия",
        "slhImportFailed" to "Не удалось импортировать резервную копию SetList Helper",
        "untitledSong" to "Песня без названия",
        "unknownArtist" to "Неизвестный исполнитель",
        "newSongTitle" to "Новая песня",
        "defaultArtistName" to "Исполнитель",
        "importedSetlistName" to "Импортированный сет-лист",
        "deleteConfirmation" to "Удалить \"%s\"?",
        "deleteArtistWithSongs" to "Также удалить %d песен(и) этого исполнителя",
        "metaTom" to "Тональность",
        "metaTempo" to "Темп",
        "metaCompasso" to "Размер",
        "metaDuracao" to "Длительность",
        "metaCapo" to "Каподастр",
        "metaCompositor" to "Композитор",
        "metaLetra" to "Текст",
        "metaAlbum" to "Альбом",
        "metaAno" to "Год",
        "sharedLinkImported" to "Песня импортирована по ссылке",
        "sharedLinkImportFailed" to "Не удалось импортировать аккорды из этой ссылки",
        "logStarting.fn" to "Запуск {title}...",
        "logSongImported.fn" to "Импортирована: {title}",
        "logSetlistImported.fn" to "Сет-лист: {name}",
        "logRestoreSummary.fn" to "Резервная копия с {songCount} песен(ей) и {setCount} сет-лист(ов)",
        "proExportStarting.fn" to "Запуск экспорта {count} песен(и) в .pro",
        "proExportSongStarted.fn" to "Начата: {title}",
        "proExportSongDone.fn" to "Завершена: {title}",
        "proExportSongFailed.fn" to "Ошибка: {title}",
        "proExportCompletedFailed.fn" to "Экспорт завершён за {seconds} — сохранено {saved}, ошибок {failed}",
        "proExportCompleted.fn" to "Экспорт завершён за {seconds}",
        "editSongTitle.fn" to "Редактировать {name}",
        "songsCount.fn" to "{count} песен(и)",
        "setlistsCount.fn" to "{count} сет-листов",
        "artistsCount.fn" to "{count} исполнителей",
        "tagsCount.fn" to "{count} тегов",
        "songsImported.fn" to "Импортировано {count} песен(и)",
        "setlistImported.fn" to "Сет-лист \"{name}\" импортирован",
        "slhImported.fn" to "Импортировано {songCount} песен(и) и {setCount} сет-листов из SetList Helper",
        "justChordsImported.fn" to "Импортировано {songCount} песен(и) и {setCount} сет-листов из JustChords",
        "metaKeyValue.fn" to "{label}: {value}",
        "tuningNote.fn" to "(строй: {tuning})",
        "elapsedSeconds.fn" to "{whole}.{fraction} с",
        "shareAction" to "Поделиться",
        "importAction" to "Импорт",
        "exportProBatch" to "Экспорт песен (.pro)",
        "languageTitle" to "Язык",
        "languagePortuguese" to "Português",
        "languageEnglish" to "English",
        "languageRussian" to "Русский",
    )

    private fun text(key: String, vararg params: Pair<String, Any?>): String {
        val template = (if (currentLanguage.value == LANGUAGE_ENGLISH) en else if (currentLanguage.value == LANGUAGE_PORTUGUESE) ptBr else ru)[key]
            ?: ptBr[key]
            ?: key
        return params.fold(template) { result, (name, value) ->
            result.replace("{$name}", value.toString())
        }
    }

    fun setLanguage(code: String) {
        currentLanguage.value = if (code == LANGUAGE_ENGLISH) LANGUAGE_ENGLISH else if (code == LANGUAGE_PORTUGUESE) LANGUAGE_PORTUGUESE else LANGUAGE_RUSSIAN
    }


    val appName get() = text("appName")
    val splashDevelopedBy get() = text("splashDevelopedBy")
    val loadingSongs get() = text("loadingSongs")

    val cancel get() = text("cancel")
    val save get() = text("save")
    val delete get() = text("delete")
    val create get() = text("create")
    val close get() = text("close")
    val name get() = text("name")
    val back get() = text("back")
    val menu get() = text("menu")

    val allSongsTitle get() = text("allSongsTitle")
    val setlistsTitle get() = text("setlistsTitle")
    val artistsTitle get() = text("artistsTitle")
    val tagsTitle get() = text("tagsTitle")
    val settingsTitle get() = text("settingsTitle")
    val aboutTitle get() = text("aboutTitle")
    val aboutDescription get() = text("aboutDescription")
    val aboutDevelopedBy get() = text("aboutDevelopedBy")
    val editSongTitle get() = text("editSongTitle")

    val searchSongsPlaceholder get() = text("searchSongsPlaceholder")
    val searchSetlistsPlaceholder get() = text("searchSetlistsPlaceholder")
    val searchArtistsPlaceholder get() = text("searchArtistsPlaceholder")
    val searchTagsPlaceholder get() = text("searchTagsPlaceholder")
    val searchSongsToAddPlaceholder get() = text("searchSongsToAddPlaceholder")
    val setlistsHeader get() = text("setlistsHeader")
    val songsHeader get() = text("songsHeader")

    val noSetlistsYet get() = text("noSetlistsYet")
    val noSetlistsFound get() = text("noSetlistsFound")
    val emptySetlist get() = text("emptySetlist")
    val dragToReorderHint get() = text("dragToReorderHint")
    val allSongsInSetlist get() = text("allSongsInSetlist")
    val noArtists get() = text("noArtists")
    val noTags get() = text("noTags")
    val noSongsOfArtist get() = text("noSongsOfArtist")
    val noSongsWithTag get() = text("noSongsWithTag")
    val noSongsFound get() = text("noSongsFound")

    val titleLabel get() = text("titleLabel")
    val artistLabel get() = text("artistLabel")
    val keyLabel get() = text("keyLabel")
    val bpmLabel get() = text("bpmLabel")
    val capoLabel get() = text("capoLabel")
    val transposeLabel get() = text("transposeLabel")
    val durationLabel get() = text("durationLabel")
    val compassoLabel get() = text("compassoLabel")
    val youtubeLinkLabel get() = text("youtubeLinkLabel")
    val bodyLabel get() = text("bodyLabel")
    val metadataTab get() = text("metadataTab")
    val chordProTab get() = text("chordProTab")

    val youtubePlaceholder get() = text("youtubePlaceholder")
    val locationPlaceholder get() = text("locationPlaceholder")
    val dateLabel get() = text("dateLabel")
    val locationLabel get() = text("locationLabel")
    val timeLabel get() = text("timeLabel")
    val clearDate get() = text("clearDate")
    val newTagPlaceholder get() = text("newTagPlaceholder")

    val newSong get() = text("newSong")
    val newSetlist get() = text("newSetlist")
    val newArtist get() = text("newArtist")
    val newTag get() = text("newTag")
    val addSong get() = text("addSong")
    val addSongs get() = text("addSongs")
    val editSetlist get() = text("editSetlist")
    val editArtist get() = text("editArtist")
    val editTag get() = text("editTag")
    val renameArtist get() = text("renameArtist")
    val renameTag get() = text("renameTag")
    val deleteSetlist get() = text("deleteSetlist")
    val deleteSong get() = text("deleteSong")
    val deleteArtist get() = text("deleteArtist")
    val deleteTag get() = text("deleteTag")
    val shareSetlist get() = text("shareSetlist")
    val reorder get() = text("reorder")
    val removeFromSetlist get() = text("removeFromSetlist")
    val addTag get() = text("addTag")
    val importPro get() = text("importPro")
    val exportPro get() = text("exportPro")
    val edit get() = text("edit")
    val moreOptions get() = text("moreOptions")
    val viewOnYoutube get() = text("viewOnYoutube")
    val transposeMinusOne get() = text("transposeMinusOne")
    val transposePlusOne get() = text("transposePlusOne")
    val decreaseFont get() = text("decreaseFont")
    val increaseFont get() = text("increaseFont")
    val showChords get() = text("showChords")
    val hideChords get() = text("hideChords")
    val autoScroll get() = text("autoScroll")
    val pedalBluetooth get() = text("pedalBluetooth")
    val speedLabel get() = text("speedLabel")
    val decreaseSpeed get() = text("decreaseSpeed")
    val increaseSpeed get() = text("increaseSpeed")

    val sortNameAsc get() = text("sortNameAsc")
    val sortNameDesc get() = text("sortNameDesc")
    val sortArtistAsc get() = text("sortArtistAsc")
    val sortArtistDesc get() = text("sortArtistDesc")
    val sortCreatedAsc get() = text("sortCreatedAsc")
    val sortCreatedDesc get() = text("sortCreatedDesc")
    val sortLocationAsc get() = text("sortLocationAsc")
    val sortLocationDesc get() = text("sortLocationDesc")
    val sortDateAsc get() = text("sortDateAsc")
    val sortDateDesc get() = text("sortDateDesc")
    val sortSongsAsc get() = text("sortSongsAsc")
    val sortSongsDesc get() = text("sortSongsDesc")

    val restoreBackup get() = text("restoreBackup")
    val restoreBackupConfirm get() = text("restoreBackupConfirm")
    val restore get() = text("restore")

    val backupDbTitle get() = text("backupDbTitle")
    val exportFullBackup get() = text("exportFullBackup")
    val exportFullBackupSubtitle get() = text("exportFullBackupSubtitle")
    val importBackup get() = text("importBackup")
    val importBackupSubtitle get() = text("importBackupSubtitle")
    val cloudTitle get() = text("cloudTitle")
    val cloudSyncSubtitle get() = text("cloudSyncSubtitle")
    val syncTitle get() = text("syncTitle")
    val appearanceTitle get() = text("appearanceTitle")
    val darkMode get() = text("darkMode")
    val keepScreenOnTitle get() = text("keepScreenOnTitle")
    val keepScreenOnViewer get() = text("keepScreenOnViewer")
    val keepScreenOnPlaylist get() = text("keepScreenOnPlaylist")
    val keepScreenOnAlways get() = text("keepScreenOnAlways")
    val googleDrive get() = text("googleDrive")
    val dropbox get() = text("dropbox")
    val exportToGoogleDrive get() = text("exportToGoogleDrive")
    val importFromGoogleDrive get() = text("importFromGoogleDrive")
    val exportToDropbox get() = text("exportToDropbox")
    val importFromDropbox get() = text("importFromDropbox")
    val songsSectionTitle get() = text("songsSectionTitle")
    val exportAllSongs get() = text("exportAllSongs")
    val importSongsBatch get() = text("importSongsBatch")
    val setlistHelperTitle get() = text("setlistHelperTitle")
    val importSetlistHelper get() = text("importSetlistHelper")
    val importSetlistHelperSubtitle get() = text("importSetlistHelperSubtitle")
    val importSharedSetlist get() = text("importSharedSetlist")

    val importSong get() = text("importSong")
    val fromInternet get() = text("fromInternet")
    val onlineSearchTitle get() = text("onlineSearchTitle")
    val onlineSearchPlaceholder get() = text("onlineSearchPlaceholder")
    val onlineSearchAction get() = text("onlineSearchAction")
    val cifraClubSource get() = text("cifraClubSource")
    val ultimateGuitarSource get() = text("ultimateGuitarSource")
    val googleSource get() = text("googleSource")
    val searchRunning get() = text("searchRunning")
    val onlineSearchFailed get() = text("onlineSearchFailed")
    val noCifraFound get() = text("noCifraFound")
    val openInEditor get() = text("openInEditor")
    val importChordSheet get() = text("importChordSheet")
    val tuningLabel get() = text("tuningLabel")

    val justChordsTitle get() = text("justChordsTitle")
    val importJustChords get() = text("importJustChords")
    val importJustChordsSubtitle get() = text("importJustChordsSubtitle")
    val justChordsImportFailed get() = text("justChordsImportFailed")
    val restoreBackupLogTitle get() = text("restoreBackupLogTitle")
    val importSongsLogTitle get() = text("importSongsLogTitle")
    val importSetLogTitle get() = text("importSetLogTitle")
    val importSetlistHelperLogTitle get() = text("importSetlistHelperLogTitle")
    val importJustChordsLogTitle get() = text("importJustChordsLogTitle")
    val justChordsFormat get() = text("justChordsFormat")
    val justChordsArchiveFormat get() = text("justChordsArchiveFormat")
    val opensetlistFormat get() = text("opensetlistFormat")

    val saveBackupToFile get() = text("saveBackupToFile")
    val shareBackup get() = text("shareBackup")
    val importBackupFile get() = text("importBackupFile")
    val saveSongsToFile get() = text("saveSongsToFile")
    val shareSongs get() = text("shareSongs")
    val exportArtist get() = text("exportArtist")
    val exportTag get() = text("exportTag")
    val importSongs get() = text("importSongs")
    val importSetlistHelperFile get() = text("importSetlistHelperFile")
    val importSetlist get() = text("importSetlist")

    val fileSaved get() = text("fileSaved")
    val fileSaveFailed get() = text("fileSaveFailed")
    val contentShared get() = text("contentShared")
    val noSongsToExport get() = text("noSongsToExport")
    val exportProgressTitle get() = text("exportProgressTitle")
    val proExportWaitingFolder get() = text("proExportWaitingFolder")
    val proExportCancelled get() = text("proExportCancelled")
    val proExportRunning get() = text("proExportRunning")
    val proExportFinished get() = text("proExportFinished")
    val proExportClose get() = text("proExportClose")
    val cancelExport get() = text("cancelExport")
    val cancelExportDialogTitle get() = text("cancelExportDialogTitle")
    val cancelExportDialogMessage get() = text("cancelExportDialogMessage")
    val invalidBackupFile get() = text("invalidBackupFile")
    val invalidSongsFile get() = text("invalidSongsFile")
    val invalidSetlistFile get() = text("invalidSetlistFile")
    val invalidImportFile get() = text("invalidImportFile")
    val invalidDbFile get() = text("invalidDbFile")
    val dbReadFailed get() = text("dbReadFailed")
    val backupRestored get() = text("backupRestored")
    val invalidOrEmptyBackup get() = text("invalidOrEmptyBackup")
    val slhImportFailed get() = text("slhImportFailed")

    val untitledSong get() = text("untitledSong")
    val unknownArtist get() = text("unknownArtist")
    val newSongTitle get() = text("newSongTitle")
    val defaultArtistName get() = text("defaultArtistName")
    val importedSetlistName get() = text("importedSetlistName")

    val deleteConfirmation get() = text("deleteConfirmation")
    val deleteArtistWithSongs get() = text("deleteArtistWithSongs")


    val metaTom get() = text("metaTom")
    val metaTempo get() = text("metaTempo")
    val metaCompasso get() = text("metaCompasso")
    val metaDuracao get() = text("metaDuracao")
    val metaCapo get() = text("metaCapo")
    val metaCompositor get() = text("metaCompositor")
    val metaLetra get() = text("metaLetra")
    val metaAlbum get() = text("metaAlbum")
    val metaAno get() = text("metaAno")


    val sharedLinkImported get() = text("sharedLinkImported")
    val sharedLinkImportFailed get() = text("sharedLinkImportFailed")

    val languageTitle get() = text("languageTitle")
    val languagePortuguese get() = text("languagePortuguese")
    val languageEnglish get() = text("languageEnglish")
    val languageRussian get() = text("languageRussian")
    val shareAction get() = text("shareAction")
    val importAction get() = text("importAction")
    val exportProBatch get() = text("exportProBatch")

    fun logStarting(title: String) = text("logStarting.fn", "title" to title)
    fun logSongImported(title: String) = text("logSongImported.fn", "title" to title)
    fun logSetlistImported(name: String) = text("logSetlistImported.fn", "name" to name)
    fun logRestoreSummary(songCount: Int, setCount: Int) =
        text("logRestoreSummary.fn", "songCount" to songCount, "setCount" to setCount)
    fun proExportStarting(count: Int) = text("proExportStarting.fn", "count" to count)
    fun proExportSongStarted(title: String) = text("proExportSongStarted.fn", "title" to title)
    fun proExportSongDone(title: String) = text("proExportSongDone.fn", "title" to title)
    fun proExportSongFailed(title: String) = text("proExportSongFailed.fn", "title" to title)
    fun proExportCompleted(seconds: String, saved: Int, failed: Int) =
        if (failed > 0) {
            text(
                "proExportCompletedFailed.fn",
                "seconds" to seconds,
                "saved" to saved,
                "failed" to failed
            )
        } else {
            text("proExportCompleted.fn", "seconds" to seconds)
        }
    fun editSongTitle(name: String) = text("editSongTitle.fn", "name" to name)
    fun songsCount(count: Int) = text("songsCount.fn", "count" to count)
    fun setlistsCount(count: Int) = text("setlistsCount.fn", "count" to count)
    fun artistsCount(count: Int) = text("artistsCount.fn", "count" to count)
    fun tagsCount(count: Int) = text("tagsCount.fn", "count" to count)
    fun songsImported(count: Int) = text("songsImported.fn", "count" to count)
    fun setlistImported(name: String) = text("setlistImported.fn", "name" to name)
    fun slhImported(songCount: Int, setCount: Int) =
        text("slhImported.fn", "songCount" to songCount, "setCount" to setCount)
    fun justChordsImported(songCount: Int, setCount: Int) =
        text("justChordsImported.fn", "songCount" to songCount, "setCount" to setCount)
    fun metaKeyValue(label: String, value: String) =
        text("metaKeyValue.fn", "label" to label, "value" to value)
    fun tuningNote(tuning: String) = text("tuningNote.fn", "tuning" to tuning)
    fun elapsedSeconds(whole: Long, fraction: Long) =
        text("elapsedSeconds.fn", "whole" to whole, "fraction" to fraction)
}

const val LANGUAGE_PORTUGUESE = "pt-BR"
const val LANGUAGE_ENGLISH = "en"
const val LANGUAGE_RUSSIAN = "ru"
