package com.xiaomi.miui.pushads.sdk;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
class NotificationBaseRemoteView extends RemoteViews {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f4473a;

    public NotificationBaseRemoteView(Context context) {
        super(context.getPackageName(), context.getResources().getIdentifier("notification_base_layout", "layout", context.getPackageName()));
        this.f4473a = context;
    }

    public NotificationBaseRemoteView(String str, int i) {
        super(str, i);
    }

    public void a(int i) {
        setImageViewResource(R.id.icon, i);
    }

    public void a(String str, PendingIntent pendingIntent) {
        int i;
        if (str != null) {
            str = str.trim();
        }
        int identifier = this.f4473a.getResources().getIdentifier("action_button", "id", this.f4473a.getPackageName());
        if (TextUtils.isEmpty(str)) {
            i = 8;
        } else {
            setTextViewText(identifier, str);
            if (pendingIntent != null) {
                setOnClickPendingIntent(identifier, pendingIntent);
            }
            i = 0;
        }
        setViewVisibility(identifier, i);
    }

    public void a(String str, String str2) {
        String str3;
        if (str != null) {
            str = str.trim();
        }
        if (str2 != null) {
            str2 = str2.trim();
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str3 = "";
        } else {
            String str4 = str2;
            str2 = str;
            str3 = str4;
        }
        if (!TextUtils.isEmpty(str3)) {
            int identifier = this.f4473a.getResources().getIdentifier("sub_title", "id", this.f4473a.getPackageName());
            setTextViewText(identifier, str3);
            setViewVisibility(identifier, 0);
        }
        setTextViewText(this.f4473a.getResources().getIdentifier(Message.TITLE, "id", this.f4473a.getPackageName()), str2);
    }
}
