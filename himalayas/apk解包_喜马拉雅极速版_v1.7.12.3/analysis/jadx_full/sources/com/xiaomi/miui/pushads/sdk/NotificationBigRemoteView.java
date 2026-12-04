package com.xiaomi.miui.pushads.sdk;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
class NotificationBigRemoteView extends NotificationBaseRemoteView {
    public NotificationBigRemoteView(Context context) {
        super(context.getPackageName(), context.getResources().getIdentifier("notification_big_picture_layout", "layout", context.getPackageName()));
        this.f4473a = context;
    }

    public void a(Bitmap bitmap) {
        setImageViewBitmap(this.f4473a.getResources().getIdentifier("big_picture", "id", this.f4473a.getPackageName()), bitmap);
    }
}
