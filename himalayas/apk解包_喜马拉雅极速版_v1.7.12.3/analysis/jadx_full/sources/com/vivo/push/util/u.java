package com.vivo.push.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
final class u implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ContentResolver f4378a;

    u() {
    }

    @Override // com.vivo.push.util.c
    public final boolean a(Context context) {
        if (!j.b()) {
            return false;
        }
        this.f4378a = context.getContentResolver();
        return true;
    }

    @Override // com.vivo.push.util.c
    public final String a(String str, String str2) {
        try {
            return Settings.System.getString(this.f4378a, str);
        } catch (Exception e) {
            e.printStackTrace();
            o.b("SettingsCache", "getString error by " + str);
            return str2;
        }
    }

    @Override // com.vivo.push.util.c
    public final void b(String str, String str2) {
        try {
            Settings.System.putString(this.f4378a, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            o.b("SettingsCache", "putString error by " + str);
        }
    }
}
