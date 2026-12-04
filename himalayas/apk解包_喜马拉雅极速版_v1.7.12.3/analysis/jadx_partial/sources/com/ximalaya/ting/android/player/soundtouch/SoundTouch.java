package com.ximalaya.ting.android.player.soundtouch;

/* JADX INFO: loaded from: classes2.dex */
public final class SoundTouch {
    private static SoundTouch cUc = null;
    public static boolean cXh = true;
    private long cXg;

    private static final native long newInstance(int i, int i2);

    private final native int processBytes(long j, SoundTouchDataModel soundTouchDataModel);

    private final native void setPitchSemiTones(long j, float f);

    private final native void setRate(long j, float f);

    private final native void setTempo(long j, float f);

    private SoundTouch() {
        this.cXg = 0L;
        this.cXg = newInstance(44100, 2);
        cXh = true;
    }

    public static SoundTouch ark() {
        if (cUc == null) {
            synchronized (SoundTouch.class) {
                if (cUc == null) {
                    cUc = new SoundTouch();
                }
            }
        }
        return cUc;
    }

    public void ak(float f) {
        setTempo(this.cXg, f);
    }

    public void am(float f) {
        setPitchSemiTones(this.cXg, f);
    }

    public void an(float f) {
        setRate(this.cXg, f);
    }

    public int a(SoundTouchDataModel soundTouchDataModel) {
        return processBytes(this.cXg, soundTouchDataModel);
    }

    static {
        try {
            System.loadLibrary("soundtouch");
        } catch (Exception unused) {
            cXh = false;
        } catch (Throwable unused2) {
            cXh = false;
        }
    }
}
