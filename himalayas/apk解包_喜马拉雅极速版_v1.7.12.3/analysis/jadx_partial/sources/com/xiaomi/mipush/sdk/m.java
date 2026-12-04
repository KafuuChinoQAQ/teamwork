package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hl;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<f, a> f4458a = new HashMap<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4460b;

        public a(String str, String str2) {
            this.f4459a = str;
            this.f4460b = str2;
        }
    }

    static {
        a(f.ASSEMBLE_PUSH_HUAWEI, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        a(f.ASSEMBLE_PUSH_FCM, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        a(f.ASSEMBLE_PUSH_COS, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        a(f.ASSEMBLE_PUSH_FTOS, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    public static bd a(f fVar) {
        switch (fVar) {
            case ASSEMBLE_PUSH_HUAWEI:
                return bd.UPLOAD_HUAWEI_TOKEN;
            case ASSEMBLE_PUSH_FCM:
                return bd.UPLOAD_FCM_TOKEN;
            case ASSEMBLE_PUSH_COS:
                return bd.UPLOAD_COS_TOKEN;
            case ASSEMBLE_PUSH_FTOS:
                return bd.UPLOAD_FTOS_TOKEN;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m77a(f fVar) {
        return f4458a.get(fVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static hl m78a(f fVar) {
        return hl.AggregatePushSwitch;
    }

    private static void a(f fVar, a aVar) {
        if (aVar != null) {
            f4458a.put(fVar, aVar);
        }
    }
}
