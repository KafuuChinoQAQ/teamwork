package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;

/* JADX INFO: loaded from: classes.dex */
public class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4520a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.processor.c f161a;

    public void a(Context context) {
        this.f4520a = context;
    }

    public void a(com.xiaomi.clientreport.processor.c cVar) {
        this.f161a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        bh bhVarA;
        String str;
        String str2;
        long jCurrentTimeMillis;
        try {
            if (this.f161a != null) {
                this.f161a.a();
            }
            com.xiaomi.channel.commonutils.logger.b.c("begin read and send perf / event");
            if (this.f161a instanceof IEventProcessor) {
                bhVarA = bh.a(this.f4520a);
                str = "sp_client_report_status";
                str2 = "event_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (!(this.f161a instanceof IPerfProcessor)) {
                    return;
                }
                bhVarA = bh.a(this.f4520a);
                str = "sp_client_report_status";
                str2 = "perf_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            bhVarA.m131a(str, str2, jCurrentTimeMillis);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
