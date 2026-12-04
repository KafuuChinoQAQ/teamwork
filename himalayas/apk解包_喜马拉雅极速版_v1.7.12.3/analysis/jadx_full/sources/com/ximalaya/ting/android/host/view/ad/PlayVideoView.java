package com.ximalaya.ting.android.host.view.ad;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class PlayVideoView extends TextureView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener {
    private Uri Ki;
    private MediaPlayer bKk;
    private AudioManager bMN;
    private boolean csN;
    private float csO;
    private com.ximalaya.ting.android.framework.a.a csP;
    private AudioManager.OnAudioFocusChangeListener csQ;
    private boolean csR;
    private com.ximalaya.ting.android.framework.a.a csS;
    private String csT;
    private float csU;
    private a csV;
    private boolean csW;

    public interface a {
        void a(MediaPlayer mediaPlayer, int i, int i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setPlayStartCallBack(com.ximalaya.ting.android.framework.a.a aVar) {
        this.csP = aVar;
    }

    public PlayVideoView(Context context) {
        super(context);
        this.csN = false;
        this.csO = 0.0f;
        this.csQ = new AudioManager.OnAudioFocusChangeListener() { // from class: com.ximalaya.ting.android.host.view.ad.PlayVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
            }
        };
        this.csR = false;
        this.csW = false;
        init();
    }

    public PlayVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.csN = false;
        this.csO = 0.0f;
        this.csQ = new AudioManager.OnAudioFocusChangeListener() { // from class: com.ximalaya.ting.android.host.view.ad.PlayVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
            }
        };
        this.csR = false;
        this.csW = false;
        init();
    }

    public PlayVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.csN = false;
        this.csO = 0.0f;
        this.csQ = new AudioManager.OnAudioFocusChangeListener() { // from class: com.ximalaya.ting.android.host.view.ad.PlayVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
            }
        };
        this.csR = false;
        this.csW = false;
        init();
    }

    public void setPlayLooper(boolean z) {
        this.csN = z;
    }

    private void init() {
        setSurfaceTextureListener(this);
    }

    public void setDataSource(String str, float f) {
        this.csT = str;
        this.csU = f;
        MediaPlayer mediaPlayer = this.bKk;
        try {
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.reset();
                    this.bKk.setDataSource(str);
                    this.csT = null;
                    this.bKk.prepareAsync();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                float f2 = 1.0f;
                if (Float.compare(f, 1.0f) != 1) {
                    f2 = f;
                }
                this.bKk.setVolume(f2, f2);
                this.csO = f2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setDataSource(Uri uri, float f) {
        this.Ki = uri;
        this.csU = f;
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            try {
                try {
                    mediaPlayer.reset();
                    this.bKk.setDataSource(getContext(), uri);
                    this.Ki = null;
                    this.bKk.prepareAsync();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                float f2 = 1.0f;
                if (Float.compare(f, 1.0f) != 1) {
                    f2 = f;
                }
                this.bKk.setVolume(f2, f2);
                this.csO = f2;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.bKk == null) {
            this.bKk = new MediaPlayer();
            this.bKk.setOnCompletionListener(this);
            this.bKk.setOnPreparedListener(this);
            this.bKk.setOnVideoSizeChangedListener(this);
        }
        this.bKk.setSurface(new Surface(surfaceTexture));
        if (!TextUtils.isEmpty(this.csT)) {
            setDataSource(this.csT, this.csU);
            return;
        }
        Uri uri = this.Ki;
        if (uri != null) {
            setDataSource(uri, this.csU);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        com.ximalaya.ting.android.framework.a.a aVar = this.csS;
        if (aVar != null) {
            aVar.onReady();
        }
        if (!this.csN || (mediaPlayer2 = this.bKk) == null) {
            return;
        }
        mediaPlayer2.start();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2 = this.bKk;
        if (mediaPlayer2 != null) {
            mediaPlayer2.start();
            com.ximalaya.ting.android.framework.a.a aVar = this.csP;
            if (aVar != null) {
                aVar.onReady();
            }
            if (this.csO > 0.0f) {
                this.csR = com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).isPlaying();
                try {
                    this.bMN = (AudioManager) getContext().getSystemService("audio");
                    if (this.bMN != null) {
                        this.bMN.requestAudioFocus(this.csQ, 3, 1);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void release() {
        AudioManager audioManager;
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.bKk.stop();
            }
            this.bKk.setOnCompletionListener(null);
            this.bKk.setOnPreparedListener(null);
            this.bKk.release();
            this.bKk = null;
            if (this.csO <= 0.0f || (audioManager = this.bMN) == null) {
                return;
            }
            audioManager.abandonAudioFocus(this.csQ);
            this.bMN = null;
            if (this.csR) {
                com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).play();
            }
        }
    }

    public void setOnCompletionListener(com.ximalaya.ting.android.framework.a.a aVar) {
        this.csS = aVar;
    }

    public boolean agG() {
        return (this.bKk == null && this.csT == null && this.Ki == null) ? false : true;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        a aVar = this.csV;
        if (aVar != null) {
            aVar.a(mediaPlayer, i, i2);
        }
    }

    public void setVideoSizeChange(a aVar) {
        this.csV = aVar;
    }
}
