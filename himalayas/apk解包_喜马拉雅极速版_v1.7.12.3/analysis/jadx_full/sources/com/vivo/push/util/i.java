package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class i implements BaseNotifyLayoutAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f4366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4367b;

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final void init(Context context) {
        this.f4367b = context.getPackageName();
        this.f4366a = context.getResources();
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getNotificationLayout() {
        return this.f4366a.getIdentifier("push_notify", "layout", this.f4367b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getSuitIconId() {
        Resources resources;
        String str;
        if (j.g) {
            resources = this.f4366a;
            str = "notify_icon_rom30";
        } else if (j.f) {
            resources = this.f4366a;
            str = "notify_icon_rom20";
        } else {
            resources = this.f4366a;
            str = "notify_icon";
        }
        return resources.getIdentifier(str, "id", this.f4367b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getTitleColor() {
        int iIntValue;
        try {
            iIntValue = ((Integer) y.a("com.android.internal.R$color", "vivo_notification_title_text_color")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            return this.f4366a.getColor(iIntValue);
        }
        if (j.g) {
            return -1;
        }
        if (!j.f) {
            return WebView.NIGHT_MODE_COLOR;
        }
        if (j.g) {
            return Color.parseColor("#ff999999");
        }
        return -1;
    }
}
