package net.dom53.inkita.ui.reader

/**
 * Bridges hardware volume key events (handled in MainActivity, outside Compose) to the
 * currently visible reader screen's page-turn actions. Null when no reader screen with the
 * "volume buttons scroll" preference enabled is on screen, in which case volume keys fall
 * through to their normal system behavior.
 */
object ReaderVolumeKeyController {
    @Volatile
    var onVolumeUp: (() -> Unit)? = null

    @Volatile
    var onVolumeDown: (() -> Unit)? = null
}
