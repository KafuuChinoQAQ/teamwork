package com.ximalaya.ting.android.opensdk.player.a;

import android.media.AudioManager;
import android.media.MediaPlayer;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private MediaPlayer bKk;
    private MediaPlayer.OnCompletionListener cLr;
    private a cLs;
    private AudioManager cLu;
    private Advertis mAdvertis;
    private int cLn = 3;
    private float cLo = 1.0f;
    private float cLp = 1.0f;
    private boolean cLq = false;
    private int cLt = -1;

    public interface a {
        boolean b(Exception exc, int i, int i2);

        void onComplete();

        void onPause();

        void onStart();

        void onStop();
    }

    public c() {
        alZ();
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.cLr = onCompletionListener;
    }

    public int alX() {
        switch (this.cLt) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                MediaPlayer mediaPlayer = this.bKk;
                if (mediaPlayer != null) {
                    return mediaPlayer.getCurrentPosition();
                }
                return 0;
            default:
                return 0;
        }
    }

    public boolean alY() {
        int i = this.cLt;
        return i == 2 || i == 3 || i == 5;
    }

    public void setVolume(float f, float f2) {
        this.cLo = f;
        this.cLp = f2;
        if (this.cLt != -1) {
            this.bKk.setVolume(this.cLo, this.cLp);
        }
    }

    public int getDuration() {
        switch (this.cLt) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return this.bKk.getDuration();
            default:
                return 0;
        }
    }

    public void alZ() {
        try {
            if (this.bKk == null) {
                this.bKk = new MediaPlayer();
                this.cLt = 0;
                this.bKk.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.ximalaya.ting.android.opensdk.player.a.c.1
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                        c.this.cLt = -1;
                        if (c.this.cLs == null) {
                            return true;
                        }
                        c.this.cLs.b(null, i, i2);
                        return true;
                    }
                });
                this.bKk.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.opensdk.player.a.c.2
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        c.this.cLt = 5;
                        if (c.this.cLr != null) {
                            c.this.cLr.onCompletion(mediaPlayer);
                        }
                        if (c.this.cLs != null) {
                            c.this.cLs.onComplete();
                        }
                    }
                });
            }
            if (this.cLt == 2) {
                this.bKk.stop();
                this.cLt = 4;
                if (this.cLs != null) {
                    this.cLs.onStop();
                }
            }
            this.bKk.reset();
            this.bKk.setLooping(this.cLq);
            this.bKk.setVolume(this.cLo, this.cLp);
            this.cLt = 0;
        } catch (Exception e) {
            e.printStackTrace();
            this.cLt = -1;
            a aVar = this.cLs;
            if (aVar != null) {
                aVar.b(e, 0, 0);
            }
        }
    }

    public int getStatus() {
        return this.cLt;
    }

    public boolean isPlaying() {
        return this.cLt == 2;
    }

    public void a(String str, Advertis advertis) throws Exception {
        alZ();
        this.bKk.setDataSource(str);
        this.bKk.prepare();
        this.cLt = 1;
        this.mAdvertis = advertis;
        if (XmPlayerService.anZ() != null) {
            try {
                this.cLu = (AudioManager) XmPlayerService.anZ().getSystemService("audio");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ama() throws Throwable {
        float volume;
        try {
            float streamVolume = this.cLu != null ? this.cLu.getStreamVolume(3) / this.cLu.getStreamMaxVolume(3) : -1.0f;
            if (streamVolume == -1.0f) {
                streamVolume = 1.0f;
            }
            if (this.mAdvertis == null || this.mAdvertis.getVolume() == 0) {
                volume = -1.0f;
            } else {
                volume = (this.mAdvertis.getVolume() / 100.0f) * streamVolume;
                com.ximalaya.ting.android.xmutil.d.d("MiniPlayer", "设置的声音的大小是" + streamVolume + "     " + volume);
                setVolume(volume, volume);
            }
            if (volume == -1.0f) {
                setVolume(streamVolume, streamVolume);
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("playAd 1:" + System.currentTimeMillis());
            if (this.cLt != 1 && this.cLt != 3 && this.cLt != 5) {
                if (this.cLt == 4) {
                    com.ximalaya.ting.android.xmutil.d.logToSd("playAd 3:" + System.currentTimeMillis());
                    this.bKk.prepare();
                    this.bKk.start();
                    this.cLt = 2;
                    if (this.cLs != null) {
                        this.cLs.onStart();
                        return;
                    }
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("playAd 2:" + System.currentTimeMillis());
            this.bKk.start();
            this.cLt = 2;
            if (this.cLs != null) {
                this.cLs.onStart();
            }
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.logToSd("playAd 4:" + System.currentTimeMillis());
            e.printStackTrace();
            this.cLt = -1;
            a aVar = this.cLs;
            if (aVar != null) {
                aVar.b(e, 0, 0);
            }
        }
    }

    public void amb() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("Ad pausePlay 0:" + System.currentTimeMillis());
        try {
            if (this.cLt == 2) {
                this.bKk.pause();
                this.cLt = 3;
                if (this.cLs != null) {
                    this.cLs.onPause();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.cLt = -1;
            a aVar = this.cLs;
            if (aVar != null) {
                aVar.b(e, 0, 0);
            }
        }
    }

    public void amc() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("AD stopPlay 0:" + System.currentTimeMillis());
        try {
            this.bKk.reset();
            if (this.cLt == 2) {
                this.bKk.stop();
                this.cLt = 4;
                if (this.cLs != null) {
                    this.cLs.onStop();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.cLt = -1;
            a aVar = this.cLs;
            if (aVar != null) {
                aVar.b(e, 0, 0);
            }
        }
        this.mAdvertis = null;
    }

    public Advertis getAdvertis() {
        return this.mAdvertis;
    }

    public void a(a aVar) {
        this.cLs = aVar;
    }
}
