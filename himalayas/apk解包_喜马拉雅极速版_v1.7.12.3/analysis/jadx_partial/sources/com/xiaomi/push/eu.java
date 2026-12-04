package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f4640a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, hq> f345a;

    public interface a {
        void a(Context context, hk hkVar);
    }

    public static int a(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    public static int a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof hg) {
                return r1.ordinal() + CommonCode.StatusCode.API_CLIENT_EXPIRED;
            }
            if (r1 instanceof hq) {
                return r1.ordinal() + 2001;
            }
            if (r1 instanceof fa) {
                return r1.ordinal() + com.ximalaya.ting.android.hybridview.b.a.cHt;
            }
        }
        return -1;
    }

    public static Config a(Context context) {
        boolean zA = com.xiaomi.push.service.ag.a(context).a(hl.PerfUploadSwitch.a(), false);
        boolean zA2 = com.xiaomi.push.service.ag.a(context).a(hl.EventUploadSwitch.a(), false);
        return Config.getBuilder().setEventUploadSwitchOpen(zA2).setEventUploadFrequency(com.xiaomi.push.service.ag.a(context).a(hl.EventUploadFrequency.a(), 86400)).setPerfUploadSwitchOpen(zA).setPerfUploadFrequency(com.xiaomi.push.service.ag.a(context).a(hl.PerfUploadFrequency.a(), 86400)).build(context);
    }

    public static EventClientReport a(Context context, String str, String str2, int i, long j, String str3) {
        EventClientReport eventClientReportA = a(str);
        eventClientReportA.eventId = str2;
        eventClientReportA.eventType = i;
        eventClientReportA.eventTime = j;
        eventClientReportA.eventContent = str3;
        return eventClientReportA;
    }

    public static EventClientReport a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = CommonCode.StatusCode.API_CLIENT_EXPIRED;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    public static PerfClientReport a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    public static PerfClientReport a(Context context, int i, long j, long j2) {
        PerfClientReport perfClientReportA = a();
        perfClientReportA.code = i;
        perfClientReportA.perfCounts = j;
        perfClientReportA.perfLatencies = j2;
        return perfClientReportA;
    }

    public static hk a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        hk hkVar = new hk();
        hkVar.d("category_client_report_data");
        hkVar.a("push_sdk_channel");
        hkVar.a(1L);
        hkVar.b(str);
        hkVar.a(true);
        hkVar.b(System.currentTimeMillis());
        hkVar.g(context.getPackageName());
        hkVar.e("com.xiaomi.xmsf");
        hkVar.f(com.xiaomi.push.service.be.a());
        hkVar.c("quality_support");
        return hkVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static hq m281a(String str) {
        if (f345a == null) {
            synchronized (hq.class) {
                if (f345a == null) {
                    f345a = new HashMap();
                    for (hq hqVar : hq.values()) {
                        f345a.put(hqVar.f511a.toLowerCase(), hqVar);
                    }
                }
            }
        }
        hq hqVar2 = f345a.get(str.toLowerCase());
        return hqVar2 != null ? hqVar2 : hq.Invalid;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m282a(int i) {
        if (i == 1000) {
            return "E100000";
        }
        if (i == 3000) {
            return "E100002";
        }
        if (i == 2000) {
            return "E100001";
        }
        return i == 6000 ? "E100003" : "";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m283a(Context context) {
        ClientReportClient.updateConfig(context, a(context));
    }

    public static void a(Context context, Config config) {
        ClientReportClient.init(context, config, new es(context), new et(context));
    }

    private static void a(Context context, hk hkVar) {
        if (m284a(context.getApplicationContext())) {
            com.xiaomi.push.service.bf.a(context.getApplicationContext(), hkVar);
            return;
        }
        a aVar = f4640a;
        if (aVar != null) {
            aVar.a(context, hkVar);
        }
    }

    public static void a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                hk hkVarA = a(context, it.next());
                if (com.xiaomi.push.service.be.a(hkVarA, false)) {
                    com.xiaomi.channel.commonutils.logger.b.c(hkVarA.d() + "is not valid...");
                } else {
                    com.xiaomi.channel.commonutils.logger.b.c("send event/perf data item id:" + hkVarA.d());
                    a(context, hkVarA);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d(th.getMessage());
        }
    }

    public static void a(a aVar) {
        f4640a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m284a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }
}
