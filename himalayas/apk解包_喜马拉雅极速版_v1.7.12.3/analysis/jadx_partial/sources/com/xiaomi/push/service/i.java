package com.xiaomi.push.service;

import com.xiaomi.push.hf;
import com.xiaomi.push.hk;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i implements hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XMPushService f4930a;

    public i(XMPushService xMPushService) {
        this.f4930a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f4930a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.hf
    public void a(List<hk> list, String str, String str2) {
        com.xiaomi.channel.commonutils.logger.b.m17a("TinyData LongConnUploader.upload items size:" + list.size() + "  ts:" + System.currentTimeMillis());
        this.f4930a.a(new j(this, 4, str, list, str2));
    }
}
