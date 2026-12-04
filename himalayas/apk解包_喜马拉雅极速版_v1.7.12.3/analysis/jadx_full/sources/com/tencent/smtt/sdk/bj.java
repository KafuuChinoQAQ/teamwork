package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* JADX INFO: loaded from: classes.dex */
class bj {
    private static bj e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bm f3757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f3758b;
    com.tencent.tbs.video.interfaces.a c;
    IUserStateChangedListener d;

    private bj(Context context) {
        this.f3757a = null;
        this.f3758b = context.getApplicationContext();
        this.f3757a = new bm(this.f3758b);
    }

    public static synchronized bj a(Context context) {
        if (e == null) {
            e = new bj(context);
        }
        return e;
    }

    public void a(int i, int i2, Intent intent) {
        com.tencent.tbs.video.interfaces.a aVar = this.c;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
    }

    void a(Activity activity, int i) {
        this.f3757a.a(activity, i);
    }

    public boolean a() {
        this.f3757a.a();
        return this.f3757a.b();
    }

    public boolean a(String str, Bundle bundle, com.tencent.tbs.video.interfaces.a aVar) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (aVar != null) {
            this.f3757a.a();
            if (!this.f3757a.b()) {
                return false;
            }
            this.c = aVar;
            this.d = new bk(this);
            this.c.a(this.d);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.f3757a.a(bundle, aVar == null ? null : this);
        return true;
    }
}
