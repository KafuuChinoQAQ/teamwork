package com.ximalaya.ting.android.opensdk.player.simplePlayer.b;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends b {
    com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aoV();

    void aoW();

    int aoX();

    long aou();

    void b(b bVar);

    boolean b(com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a aVar, int i, int i2);

    void c(b bVar);

    boolean isLooping();

    boolean isPlaying();

    void mD(int i);

    void pause();

    void reset();

    void seekTo(int i);

    void setDataSource(String str);

    void setLooping(boolean z);

    void setSpeed(float f);

    void setStartPosition(int i);

    void setVolume(float f, float f2);

    void start();

    void stop();
}
