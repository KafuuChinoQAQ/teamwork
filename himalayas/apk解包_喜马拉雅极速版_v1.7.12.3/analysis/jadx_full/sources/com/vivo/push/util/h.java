package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* JADX INFO: loaded from: classes.dex */
public final class h implements BaseNotifyDataAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f4364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4365b;
    private String c;
    private String d;

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final void init(Context context) {
        this.f4365b = context.getPackageName();
        this.f4364a = context.getResources();
        this.c = j.a();
        String str = Build.VERSION.RELEASE;
        this.d = TextUtils.isEmpty(str) ? null : str.replace(".", "");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultNotifyIcon() {
        int identifier;
        String strSubstring = this.d;
        while (Build.VERSION.SDK_INT >= 26) {
            if (TextUtils.isEmpty(strSubstring)) {
                o.d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
                identifier = -1;
            } else {
                String str = "vivo_push_ard" + strSubstring + "_notifyicon";
                identifier = this.f4364a.getIdentifier(str, "drawable", this.f4365b);
                if (identifier > 0) {
                    o.d("DefaultNotifyDataAdapter", "get notify icon : " + str);
                } else {
                    o.d("DefaultNotifyDataAdapter", "get notify error icon : " + str);
                    strSubstring = strSubstring.substring(0, strSubstring.length() + (-1));
                }
            }
            if (identifier != -1) {
                return identifier;
            }
            return a(this.c);
        }
        identifier = -1;
        if (identifier != -1) {
            return identifier;
        }
        return a(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultSmallIconId() {
        int identifier;
        String strSubstring = this.d;
        while (Build.VERSION.SDK_INT >= 26) {
            if (TextUtils.isEmpty(strSubstring)) {
                o.d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
                identifier = -1;
            } else {
                String str = "vivo_push_ard" + strSubstring + "_icon";
                identifier = this.f4364a.getIdentifier(str, "drawable", this.f4365b);
                if (identifier > 0) {
                    o.d("DefaultNotifyDataAdapter", "get small icon : " + str);
                } else {
                    o.d("DefaultNotifyDataAdapter", "get small error icon : " + str);
                    strSubstring = strSubstring.substring(0, strSubstring.length() + (-1));
                }
            }
            if (identifier != -1) {
                return identifier;
            }
            return b(this.c);
        }
        identifier = -1;
        if (identifier != -1) {
            return identifier;
        }
        return b(this.c);
    }

    private int a(String str) {
        while (!TextUtils.isEmpty(str)) {
            int identifier = this.f4364a.getIdentifier("vivo_push_rom" + str + "_notifyicon", "drawable", this.f4365b);
            if (identifier > 0) {
                return identifier;
            }
            str = str.substring(0, str.length() - 1);
        }
        return this.f4364a.getIdentifier("vivo_push_notifyicon", "drawable", this.f4365b);
    }

    private int b(String str) {
        while (!TextUtils.isEmpty(str)) {
            int identifier = this.f4364a.getIdentifier("vivo_push_rom" + str + "_icon", "drawable", this.f4365b);
            if (identifier > 0) {
                return identifier;
            }
            str = str.substring(0, str.length() - 1);
        }
        return this.f4364a.getIdentifier("vivo_push_icon", "drawable", this.f4365b);
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getNotifyMode(InsideNotificationItem insideNotificationItem) {
        return Build.VERSION.SDK_INT >= 21 ? 2 : 1;
    }
}
