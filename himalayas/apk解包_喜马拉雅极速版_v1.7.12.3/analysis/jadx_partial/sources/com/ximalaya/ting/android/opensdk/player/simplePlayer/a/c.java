package com.ximalaya.ting.android.opensdk.player.simplePlayer.a;

import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class c implements com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a {
    private double cPV = 0.5d;
    private MediaPlayer cPW = new b();
    private boolean cPX = false;
    private boolean cPY = false;
    private Bundle cPZ;
    private String cQa;
    private a cQb;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.InterfaceC0279a cQc;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.b cQd;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.c cQe;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.d cQf;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.e cQg;
    private com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.f cQh;

    static class b extends MediaPlayer {
        b() {
        }

        @Override // android.media.MediaPlayer
        protected void finalize() {
            super.finalize();
            Log.w("SimplePlayer", "finalize: ---- MediaPlayerProxy finalize ");
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public long aou() {
        return this.cPW.getCurrentPosition();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public String PW() {
        return this.cQa;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public long getDuration() {
        return this.cPW.getDuration();
    }

    public Bundle getExtra() {
        if (this.cPZ == null) {
            this.cPZ = new Bundle();
        }
        return this.cPZ;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public boolean isPlaying() {
        return this.cPW.isPlaying();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void prepareAsync() {
        this.cPW.prepareAsync();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void start() {
        this.cPW.start();
        this.cPX = false;
        this.cPY = false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void pause() {
        this.cPW.pause();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void release() {
        this.cPW.release();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void reset() {
        getExtra().clear();
        this.cPW.reset();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void seekTo(int i) {
        this.cPW.seekTo(i);
        if (getDuration() - ((long) i) < this.cPV) {
            this.cPX = true;
        } else {
            this.cPX = false;
        }
        if (i < this.cPV) {
            this.cPY = true;
        } else {
            this.cPY = false;
        }
        Log.w("SimplePlayer", "seekTo: " + i);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void setDataSource(String str) throws Exception {
        this.cQa = str;
        this.cPW.setAudioStreamType(3);
        this.cPW.setDataSource(str);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void setVolume(float f, float f2) {
        this.cPW.setVolume(f, f2);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void setLooping(boolean z) {
        this.cPW.setLooping(z);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void setSpeed(float f) {
        if (Build.VERSION.SDK_INT >= 23) {
            MediaPlayer mediaPlayer = this.cPW;
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f));
        }
    }

    private a aow() {
        if (this.cQb == null) {
            synchronized (this) {
                if (this.cQb == null) {
                    this.cQb = new a();
                }
            }
        }
        return this.cQb;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.InterfaceC0279a interfaceC0279a) {
        this.cQc = interfaceC0279a;
        this.cPW.setOnBufferingUpdateListener(aow());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.b bVar) {
        this.cQd = bVar;
        this.cPW.setOnCompletionListener(aow());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.c cVar) {
        this.cQe = cVar;
        this.cPW.setOnErrorListener(aow());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.d dVar) {
        this.cQf = dVar;
        this.cPW.setOnInfoListener(aow());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.e eVar) {
        this.cQg = eVar;
        this.cPW.setOnPreparedListener(aow());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a
    public void a(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a.f fVar) {
        this.cQh = fVar;
        this.cPW.setOnSeekCompleteListener(aow());
    }

    private class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener {
        private a() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            if (c.this.cQc != null) {
                c.this.cQc.a(c.this, i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (c.this.cQd != null) {
                c.this.cQd.b(c.this);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            return c.this.cQe != null && c.this.cQe.a(c.this, i, i2);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            return c.this.cQf != null && c.this.cQf.b(c.this, i, i2);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (c.this.cQg != null) {
                c.this.cQg.c(c.this);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (c.this.cQh != null) {
                c.this.cQh.d(c.this);
            }
        }
    }
}
