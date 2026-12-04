package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4185a = "newumid";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4186b;

    public h(Context context) {
        super(f4185a);
        this.f4186b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return UMEnvelopeBuild.imprintProperty(this.f4186b, com.umeng.commonsdk.proguard.e.f, null);
    }
}
