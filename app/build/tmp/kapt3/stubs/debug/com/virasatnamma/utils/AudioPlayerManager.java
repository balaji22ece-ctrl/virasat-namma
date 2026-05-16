package com.virasatnamma.utils;

/**
 * Audio Player Wrapper
 * Handles audio playback with error handling
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u000bJ$\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\u0010J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/virasatnamma/utils/AudioPlayerManager;", "", "()V", "isPlayingState", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "getCurrentPosition", "", "isCurrentlyPlaying", "pause", "", "play", "audioUrl", "", "onError", "Lkotlin/Function1;", "resume", "setVolume", "leftVolume", "", "rightVolume", "stop", "app_debug"})
public final class AudioPlayerManager {
    @org.jetbrains.annotations.Nullable()
    private android.media.MediaPlayer mediaPlayer;
    private boolean isPlayingState = false;
    
    public AudioPlayerManager() {
        super();
    }
    
    /**
     * Play audio from URL with error handling
     */
    public final void play(@org.jetbrains.annotations.NotNull()
    java.lang.String audioUrl, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onError) {
    }
    
    /**
     * Pause playback
     */
    public final void pause() {
    }
    
    /**
     * Resume playback
     */
    public final void resume() {
    }
    
    /**
     * Stop playback and release resources
     */
    public final void stop() {
    }
    
    /**
     * Check if currently playing
     */
    public final boolean isCurrentlyPlaying() {
        return false;
    }
    
    /**
     * Get current position in milliseconds
     */
    public final int getCurrentPosition() {
        return 0;
    }
    
    /**
     * Set volume level (0f to 1f)
     */
    public final void setVolume(float leftVolume, float rightVolume) {
    }
}