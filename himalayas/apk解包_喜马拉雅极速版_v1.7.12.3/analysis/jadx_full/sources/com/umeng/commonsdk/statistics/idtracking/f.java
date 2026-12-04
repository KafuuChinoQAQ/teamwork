package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4181a = "imei";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4182b;

    public f(Context context) {
        super(f4181a);
        this.f4182b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getImeiNew(this.f4182b);
    }
}
