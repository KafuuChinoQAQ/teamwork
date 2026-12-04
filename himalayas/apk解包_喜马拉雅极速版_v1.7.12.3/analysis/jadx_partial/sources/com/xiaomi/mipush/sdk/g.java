package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g implements AbstractPushManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile g f4452a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f90a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PushConfiguration f91a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f93a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<f, AbstractPushManager> f92a = new HashMap();

    private g(Context context) {
        this.f90a = context.getApplicationContext();
    }

    public static g a(Context context) {
        if (f4452a == null) {
            synchronized (g.class) {
                if (f4452a == null) {
                    f4452a = new g(context);
                }
            }
        }
        return f4452a;
    }

    private void a() {
        AbstractPushManager abstractPushManagerA;
        AbstractPushManager abstractPushManagerA2;
        AbstractPushManager abstractPushManagerA3;
        AbstractPushManager abstractPushManagerA4;
        PushConfiguration pushConfiguration = this.f91a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f91a.getOpenHmsPush() + " HW online switch : " + j.m76a(this.f90a, f.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + ap.HUAWEI.equals(o.a(this.f90a)));
                com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
            }
            if (this.f91a.getOpenHmsPush() && j.m76a(this.f90a, f.ASSEMBLE_PUSH_HUAWEI) && ap.HUAWEI.equals(o.a(this.f90a))) {
                if (!m72a(f.ASSEMBLE_PUSH_HUAWEI)) {
                    a(f.ASSEMBLE_PUSH_HUAWEI, at.a(this.f90a, f.ASSEMBLE_PUSH_HUAWEI));
                }
                com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
            } else if (m72a(f.ASSEMBLE_PUSH_HUAWEI) && (abstractPushManagerA = a(f.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m71a(f.ASSEMBLE_PUSH_HUAWEI);
                abstractPushManagerA.unregister();
            }
            if (this.f91a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f91a.getOpenFCMPush() + " FCM online switch : " + j.m76a(this.f90a, f.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + o.m79a(this.f90a));
                com.xiaomi.channel.commonutils.logger.b.m17a(sb2.toString());
            }
            if (this.f91a.getOpenFCMPush() && j.m76a(this.f90a, f.ASSEMBLE_PUSH_FCM) && o.m79a(this.f90a)) {
                if (!m72a(f.ASSEMBLE_PUSH_FCM)) {
                    a(f.ASSEMBLE_PUSH_FCM, at.a(this.f90a, f.ASSEMBLE_PUSH_FCM));
                }
                com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
            } else if (m72a(f.ASSEMBLE_PUSH_FCM) && (abstractPushManagerA2 = a(f.ASSEMBLE_PUSH_FCM)) != null) {
                m71a(f.ASSEMBLE_PUSH_FCM);
                abstractPushManagerA2.unregister();
            }
            if (this.f91a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f91a.getOpenCOSPush() + " COS online switch : " + j.m76a(this.f90a, f.ASSEMBLE_PUSH_COS) + " COS isSupport : " + o.b(this.f90a));
                com.xiaomi.channel.commonutils.logger.b.m17a(sb3.toString());
            }
            if (this.f91a.getOpenCOSPush() && j.m76a(this.f90a, f.ASSEMBLE_PUSH_COS) && o.b(this.f90a)) {
                a(f.ASSEMBLE_PUSH_COS, at.a(this.f90a, f.ASSEMBLE_PUSH_COS));
            } else if (m72a(f.ASSEMBLE_PUSH_COS) && (abstractPushManagerA3 = a(f.ASSEMBLE_PUSH_COS)) != null) {
                m71a(f.ASSEMBLE_PUSH_COS);
                abstractPushManagerA3.unregister();
            }
            if (this.f91a.getOpenFTOSPush() && j.m76a(this.f90a, f.ASSEMBLE_PUSH_FTOS) && o.c(this.f90a)) {
                a(f.ASSEMBLE_PUSH_FTOS, at.a(this.f90a, f.ASSEMBLE_PUSH_FTOS));
            } else {
                if (!m72a(f.ASSEMBLE_PUSH_FTOS) || (abstractPushManagerA4 = a(f.ASSEMBLE_PUSH_FTOS)) == null) {
                    return;
                }
                m71a(f.ASSEMBLE_PUSH_FTOS);
                abstractPushManagerA4.unregister();
            }
        }
    }

    public AbstractPushManager a(f fVar) {
        return this.f92a.get(fVar);
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f91a = pushConfiguration;
        this.f93a = com.xiaomi.push.service.ag.a(this.f90a).a(hl.AggregatePushSwitch.a(), true);
        if (this.f91a.getOpenHmsPush() || this.f91a.getOpenFCMPush() || this.f91a.getOpenCOSPush()) {
            com.xiaomi.push.service.ag.a(this.f90a).a(new h(this, 101, "assemblePush"));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m71a(f fVar) {
        this.f92a.remove(fVar);
    }

    public void a(f fVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f92a.containsKey(fVar)) {
                this.f92a.remove(fVar);
            }
            this.f92a.put(fVar, abstractPushManager);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m72a(f fVar) {
        return this.f92a.containsKey(fVar);
    }

    public boolean b(f fVar) {
        boolean openCOSPush = false;
        switch (i.f4454a[fVar.ordinal()]) {
            case 1:
                PushConfiguration pushConfiguration = this.f91a;
                if (pushConfiguration != null) {
                    return pushConfiguration.getOpenHmsPush();
                }
                return false;
            case 2:
                PushConfiguration pushConfiguration2 = this.f91a;
                if (pushConfiguration2 != null) {
                    return pushConfiguration2.getOpenFCMPush();
                }
                return false;
            case 3:
                PushConfiguration pushConfiguration3 = this.f91a;
                if (pushConfiguration3 != null) {
                    openCOSPush = pushConfiguration3.getOpenCOSPush();
                }
                break;
            case 4:
                break;
            default:
                return false;
        }
        PushConfiguration pushConfiguration4 = this.f91a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : openCOSPush;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : assemble push register");
        if (this.f92a.size() <= 0) {
            a();
        }
        if (this.f92a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f92a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            j.m73a(this.f90a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f92a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f92a.clear();
    }
}
