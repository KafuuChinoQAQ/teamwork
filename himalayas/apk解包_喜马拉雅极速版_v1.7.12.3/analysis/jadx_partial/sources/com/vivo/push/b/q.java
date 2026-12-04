package com.vivo.push.b;

import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* JADX INFO: loaded from: classes.dex */
public final class q extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InsideNotificationItem f4263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4264b;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }

    public q() {
        super(4);
    }

    public final InsideNotificationItem d() {
        return this.f4263a;
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        this.f4264b = com.vivo.push.util.p.b(this.f4263a);
        aVar.a("notification_v1", this.f4264b);
    }

    @Override // com.vivo.push.b.v, com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4264b = aVar.a("notification_v1");
        if (TextUtils.isEmpty(this.f4264b)) {
            return;
        }
        this.f4263a = com.vivo.push.util.p.a(this.f4264b);
        InsideNotificationItem insideNotificationItem = this.f4263a;
        if (insideNotificationItem != null) {
            insideNotificationItem.setMsgId(f());
        }
    }

    public final String e() {
        if (!TextUtils.isEmpty(this.f4264b)) {
            return this.f4264b;
        }
        InsideNotificationItem insideNotificationItem = this.f4263a;
        if (insideNotificationItem == null) {
            return null;
        }
        return com.vivo.push.util.p.b(insideNotificationItem);
    }
}
