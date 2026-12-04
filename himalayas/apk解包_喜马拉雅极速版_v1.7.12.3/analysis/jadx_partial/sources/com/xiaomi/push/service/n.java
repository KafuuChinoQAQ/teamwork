package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.fx;
import com.xiaomi.push.service.XMPushService.a;
import java.io.IOException;
import java.util.Collection;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class n extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f4938a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f942a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4939b;
    private String c;

    public n(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f4938a = xMPushService;
        this.f942a = str;
        this.f943a = bArr;
        this.f4939b = str2;
        this.c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        al.b next;
        k kVarA = l.a((Context) this.f4938a);
        if (kVarA == null) {
            try {
                kVarA = l.a(this.f4938a, this.f942a, this.f4939b, this.c);
            } catch (IOException | JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        if (kVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for mipush");
            o.a(this.f4938a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        Collection<al.b> collectionM539a = al.a().m539a("5");
        if (collectionM539a.isEmpty()) {
            next = kVarA.a(this.f4938a);
            w.a(this.f4938a, next);
            al.a().a(next);
        } else {
            next = collectionM539a.iterator().next();
        }
        if (!this.f4938a.m534c()) {
            this.f4938a.a(true);
            return;
        }
        try {
            if (next.f880a == al.c.binded) {
                w.a(this.f4938a, this.f942a, this.f943a);
            } else if (next.f880a == al.c.unbind) {
                XMPushService xMPushService = this.f4938a;
                XMPushService xMPushService2 = this.f4938a;
                xMPushService2.getClass();
                xMPushService.a(xMPushService2.new a(next));
            }
        } catch (fx e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f4938a.a(10, e2);
        }
    }
}
