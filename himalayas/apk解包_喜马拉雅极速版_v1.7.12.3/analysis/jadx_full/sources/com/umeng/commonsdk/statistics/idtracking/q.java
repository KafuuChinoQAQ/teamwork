package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: loaded from: classes.dex */
public class q extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4202a = "uopdta";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4203b = "uop";
    private Context c;

    public q(Context context) {
        super(f4203b);
        this.c = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.c);
        return sharedPreferences != null ? sharedPreferences.getString(f4202a, "") : "";
    }
}
