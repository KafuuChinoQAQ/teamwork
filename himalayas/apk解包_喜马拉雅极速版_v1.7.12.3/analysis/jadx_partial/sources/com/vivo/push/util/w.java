package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class w implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f4380a = "SpCache";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4381b = "com.vivo.push.cache";
    private SharedPreferences c;

    @Override // com.vivo.push.util.c
    public final boolean a(Context context) {
        if (this.c != null) {
            return true;
        }
        this.c = context.getSharedPreferences(f4381b, 0);
        return true;
    }

    @Override // com.vivo.push.util.c
    public final String a(String str, String str2) {
        String string = this.c.getString(str, str2);
        o.d(f4380a, "getString " + str + " is " + string);
        return string;
    }

    @Override // com.vivo.push.util.c
    public final void b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.c.edit();
        if (editorEdit != null) {
            editorEdit.putString(str, str2).apply();
            o.d(f4380a, "putString by " + str);
            return;
        }
        o.b(f4380a, "putString error by " + str);
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = this.c.edit();
        if (editorEdit != null) {
            editorEdit.clear().apply();
        }
        o.d(f4380a, "system cache is cleared");
    }
}
