package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class hb implements XMPushService.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4724a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f468a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4725b;

    public hb(Context context) {
        this.f469a = context;
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f469a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    private void a(Context context) {
        this.f4725b = com.xiaomi.push.service.ag.a(context).a(hl.TinyDataUploadSwitch.a(), true);
        this.f468a = com.xiaomi.push.service.ag.a(context).a(hl.TinyDataUploadFrequency.a(), 7200);
        this.f468a = Math.max(60, this.f468a);
    }

    public static void a(boolean z) {
        f4724a = z;
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f469a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f468a);
    }

    private boolean a(hf hfVar) {
        return (!as.b(this.f469a) || hfVar == null || TextUtils.isEmpty(a(this.f469a.getPackageName())) || !new File(this.f469a.getFilesDir(), "tiny_data.data").exists() || f4724a) ? false : true;
    }

    @Override // com.xiaomi.push.service.XMPushService.l
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo357a() {
        a(this.f469a);
        if (this.f4725b && a()) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            hf hfVarA = he.a(this.f469a).a();
            if (a(hfVarA)) {
                f4724a = true;
                hc.a(this.f469a, hfVarA);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m17a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }
}
