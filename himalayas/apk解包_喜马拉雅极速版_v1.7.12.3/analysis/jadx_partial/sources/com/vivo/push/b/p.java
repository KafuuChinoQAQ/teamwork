package com.vivo.push.b;

import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* JADX INFO: loaded from: classes.dex */
public final class p extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4262b;
    private InsideNotificationItem c;

    @Override // com.vivo.push.y
    public final String toString() {
        return "OnNotificationClickCommand";
    }

    public p(String str, long j, InsideNotificationItem insideNotificationItem) {
        super(5);
        this.f4261a = str;
        this.f4262b = j;
        this.c = insideNotificationItem;
    }

    public p() {
        super(5);
    }

    public final String d() {
        return this.f4261a;
    }

    public final long e() {
        return this.f4262b;
    }

    public final InsideNotificationItem f() {
        return this.c;
    }

    @Override // com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        aVar.a("package_name", this.f4261a);
        aVar.a("notify_id", this.f4262b);
        aVar.a("notification_v1", com.vivo.push.util.p.b(this.c));
    }

    @Override // com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        this.f4261a = aVar.a("package_name");
        this.f4262b = aVar.b("notify_id", -1L);
        String strA = aVar.a("notification_v1");
        if (!TextUtils.isEmpty(strA)) {
            this.c = com.vivo.push.util.p.a(strA);
        }
        InsideNotificationItem insideNotificationItem = this.c;
        if (insideNotificationItem != null) {
            insideNotificationItem.setMsgId(this.f4262b);
        }
    }
}
