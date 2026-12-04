package com.huawei.hms.support.api.client;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2854b;
    private final PendingIntent c;
    public static final Status SUCCESS = new Status(0);
    public static final Status FAILURE = new Status(1);
    public static final Status MessageNotFound = new Status(TbsListener.ErrorCode.INFO_DISABLE_X5);
    public static final Status CoreException = new Status(500);

    public Status(int i) {
        this(i, null);
    }

    public Status(int i, String str) {
        this(i, str, null);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this.f2853a = i;
        this.f2854b = str;
        this.c = pendingIntent;
    }

    public boolean hasResolution() {
        return this.c != null;
    }

    public void startResolutionForResult(Activity activity, int i) throws IntentSender.SendIntentException {
        if (hasResolution()) {
            activity.startIntentSenderForResult(this.c.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    public int getStatusCode() {
        return this.f2853a;
    }

    public String getStatusMessage() {
        return this.f2854b;
    }

    public PendingIntent getResolution() {
        return this.c;
    }

    public boolean isSuccess() {
        return this.f2853a <= 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2853a), this.f2854b, this.c});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f2853a == status.f2853a && a(this.f2854b, status.f2854b) && a(this.c, status.c);
    }

    public String toString() {
        return "{statusCode: " + this.f2853a + ", statusMessage: " + this.f2854b + ", pendingIntent: " + this.c + ", }";
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
