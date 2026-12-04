package com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay;

import android.content.Context;
import android.media.AudioManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends AudioManager.OnAudioFocusChangeListener {
    void A(double d);

    Map<String, Object> B(double d);

    void C(double d);

    void D(double d);

    void E(double d);

    long F(double d);

    String G(double d);

    boolean H(double d);

    void O(Map map);

    void a(double d, Map<String, Object> map);

    Map<String, Long> ang();

    MixTrack aoA();

    int aoB();

    boolean aoC();

    void aox();

    void aoy();

    List<Double> aoz();

    void b(double d, float f);

    void b(double d, float f, float f2);

    void b(double d, String str);

    void bl(long j);

    void c(com.ximalaya.ting.android.opensdk.player.service.a aVar);

    void d(double d, boolean z);

    void e(double d, int i);

    void f(double d, int i);

    void ff(Context context);

    void onDestroy();

    void pause();

    void start();

    com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a z(double d);
}
