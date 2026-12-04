package com.cmcm.cmgame.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class ab implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f2613a;

    public ab(Context context) {
        this.f2613a = context.getSharedPreferences("cmgame_sdk", 0);
    }

    @Override // com.cmcm.cmgame.utils.w
    public long c(String str, long j) {
        return this.f2613a.getLong(str, j);
    }

    @Override // com.cmcm.cmgame.utils.w
    public boolean a(String str, boolean z) {
        return this.f2613a.getBoolean(str, z);
    }

    @Override // com.cmcm.cmgame.utils.w
    public int a(String str, int i) {
        return this.f2613a.getInt(str, i);
    }

    @Override // com.cmcm.cmgame.utils.w
    public String a(String str, String str2) {
        return this.f2613a.getString(str, str2);
    }

    @Override // com.cmcm.cmgame.utils.w
    public void c(String str, boolean z) {
        this.f2613a.edit().putBoolean(str, z).apply();
    }

    @Override // com.cmcm.cmgame.utils.w
    public void e(String str, long j) {
        this.f2613a.edit().putLong(str, j).apply();
    }

    @Override // com.cmcm.cmgame.utils.w
    public void j(String str, int i) {
        this.f2613a.edit().putInt(str, i).apply();
    }

    @Override // com.cmcm.cmgame.utils.w
    public void b(String str, String str2) {
        this.f2613a.edit().putString(str, str2).apply();
    }
}
