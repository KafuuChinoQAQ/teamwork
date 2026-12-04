package com.ximalaya.ting.android.opensdk.player.simplePlayer.a;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.player.simplePlayer.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0279a {
        void a(a aVar, int i);
    }

    public interface b {
        void b(a aVar);
    }

    public interface c {
        boolean a(a aVar, int i, int i2);
    }

    public interface d {
        boolean b(a aVar, int i, int i2);
    }

    public interface e {
        void c(a aVar);
    }

    public interface f {
        void d(a aVar);
    }

    String PW();

    void a(InterfaceC0279a interfaceC0279a);

    void a(b bVar);

    void a(c cVar);

    void a(d dVar);

    void a(e eVar);

    void a(f fVar);

    long aou();

    long getDuration();

    boolean isPlaying();

    void pause();

    void prepareAsync();

    void release();

    void reset();

    void seekTo(int i);

    void setDataSource(String str) throws Exception;

    void setLooping(boolean z);

    void setSpeed(float f2);

    void setVolume(float f2, float f3);

    void start();
}
