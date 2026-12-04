package com.xiaomi.push;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4571a;

    public cx(int i) {
        this.f4571a = i;
    }

    public int a() {
        return this.f4571a;
    }

    public abstract String a(Context context, String str, List<ar> list);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m187a(Context context, String str, List<ar> list) {
        return true;
    }
}
