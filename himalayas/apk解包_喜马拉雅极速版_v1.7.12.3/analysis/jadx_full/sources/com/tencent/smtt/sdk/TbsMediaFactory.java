package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
public class TbsMediaFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bn f3641b = null;
    private DexLoader c = null;

    public TbsMediaFactory(Context context) {
        this.f3640a = null;
        this.f3640a = context.getApplicationContext();
        a();
    }

    private void a() {
        if (this.f3640a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f3641b == null) {
            s.a(true).a(this.f3640a, false, false);
            this.f3641b = s.a(true).a();
            bn bnVar = this.f3641b;
            if (bnVar != null) {
                this.c = bnVar.b();
            }
        }
        if (this.f3641b == null || this.c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f3641b == null || (dexLoader = this.c) == null) {
            throw new RuntimeException("tbs core dex(s) did not loaded !!!");
        }
        return new TbsMediaPlayer(new bd(dexLoader, this.f3640a));
    }
}
