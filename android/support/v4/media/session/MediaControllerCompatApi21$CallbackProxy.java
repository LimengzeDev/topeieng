package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController.Callback;
import android.media.session.MediaController.PlaybackInfo;
import android.media.session.MediaSession.QueueItem;
import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;

class MediaControllerCompatApi21$CallbackProxy<T extends MediaControllerCompatApi21$Callback> extends Callback {
    protected final T mCallback;

    public void onAudioInfoChanged(PlaybackInfo playbackInfo) {
        this.mCallback.onAudioInfoChanged(playbackInfo.getPlaybackType(), MediaControllerCompatApi21$PlaybackInfo.getLegacyAudioStream(playbackInfo), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
    }

    public MediaControllerCompatApi21$CallbackProxy(T t) {
        this.mCallback = t;
    }

    public void onExtrasChanged(Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        this.mCallback.onExtrasChanged(bundle);
    }

    public void onSessionEvent(String str, Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        this.mCallback.onSessionEvent(str, bundle);
    }

    public void onMetadataChanged(MediaMetadata mediaMetadata) {
        this.mCallback.onMetadataChanged(mediaMetadata);
    }

    public void onPlaybackStateChanged(PlaybackState playbackState) {
        this.mCallback.onPlaybackStateChanged(playbackState);
    }

    public void onQueueChanged(List<QueueItem> list) {
        this.mCallback.onQueueChanged(list);
    }

    public void onQueueTitleChanged(CharSequence charSequence) {
        this.mCallback.onQueueTitleChanged(charSequence);
    }

    public void onSessionDestroyed() {
        this.mCallback.onSessionDestroyed();
    }
}