package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.ai;
import com.xiaomi.push.az;
import com.xiaomi.push.ba;
import com.xiaomi.push.bb;
import com.xiaomi.push.bc;
import com.xiaomi.push.be;
import com.xiaomi.push.bh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f4397a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f30a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Config f31a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IEventProcessor f32a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IPerfProcessor f33a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ExecutorService f35a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f34a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> f4398b = new HashMap<>();

    private a(Context context) {
        this.f30a = context;
    }

    public static a a(Context context) {
        if (f4397a == null) {
            synchronized (a.class) {
                if (f4397a == null) {
                    f4397a = new a(context);
                }
            }
        }
        return f4397a;
    }

    private void a(Runnable runnable, int i) {
        ai.a(this.f30a).a(runnable, i);
    }

    private void d() {
        if (a(this.f30a).a().isEventUploadSwitchOpen()) {
            ba baVar = new ba(this.f30a);
            int eventUploadFrequency = (int) a(this.f30a).a().getEventUploadFrequency();
            int i = eventUploadFrequency >= 1800 ? eventUploadFrequency : 1800;
            if (System.currentTimeMillis() - bh.a(this.f30a).a("sp_client_report_status", "event_last_upload_time", 0L) > i * 1000) {
                ai.a(this.f30a).a(new d(this, baVar), 10);
            }
            synchronized (a.class) {
                if (!ai.a(this.f30a).a((ai.a) baVar, i)) {
                    ai.a(this.f30a).m97a(100886);
                    ai.a(this.f30a).a((ai.a) baVar, i);
                }
            }
        }
    }

    private void e() {
        if (a(this.f30a).a().isPerfUploadSwitchOpen()) {
            bb bbVar = new bb(this.f30a);
            int perfUploadFrequency = (int) a(this.f30a).a().getPerfUploadFrequency();
            int i = perfUploadFrequency >= 1800 ? perfUploadFrequency : 1800;
            if (System.currentTimeMillis() - bh.a(this.f30a).a("sp_client_report_status", "perf_last_upload_time", 0L) > i * 1000) {
                ai.a(this.f30a).a(new e(this, bbVar), 15);
            }
            synchronized (a.class) {
                if (!ai.a(this.f30a).a((ai.a) bbVar, i)) {
                    ai.a(this.f30a).m97a(100887);
                    ai.a(this.f30a).a((ai.a) bbVar, i);
                }
            }
        }
    }

    public synchronized Config a() {
        if (this.f31a == null) {
            this.f31a = Config.defaultConfig(this.f30a);
        }
        return this.f31a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m21a() {
        a(this.f30a).d();
        a(this.f30a).e();
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f31a = config;
        this.f32a = iEventProcessor;
        this.f33a = iPerfProcessor;
        this.f32a.setEventMap(this.f4398b);
        this.f33a.setPerfMap(this.f34a);
    }

    public void a(EventClientReport eventClientReport) {
        if (a().isEventUploadSwitchOpen()) {
            this.f35a.execute(new az(this.f30a, eventClientReport, this.f32a));
            a(new b(this), 30);
        }
    }

    public void a(PerfClientReport perfClientReport) {
        if (a().isPerfUploadSwitchOpen()) {
            this.f35a.execute(new az(this.f30a, perfClientReport, this.f33a));
            a(new c(this), 30);
        }
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f31a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f31a.isPerfUploadSwitchOpen() && j == this.f31a.getEventUploadFrequency() && j2 == this.f31a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f31a.getEventUploadFrequency();
            long perfUploadFrequency = this.f31a.getPerfUploadFrequency();
            Config configBuild = Config.getBuilder().setAESKey(be.a(this.f30a)).setEventEncrypted(this.f31a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f30a);
            this.f31a = configBuild;
            if (!this.f31a.isEventUploadSwitchOpen()) {
                ai.a(this.f30a).m97a(100886);
            } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f30a.getPackageName() + "reset event job " + configBuild.getEventUploadFrequency());
                d();
            }
            if (!this.f31a.isPerfUploadSwitchOpen()) {
                ai.a(this.f30a).m97a(100887);
                return;
            }
            if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f30a.getPackageName() + "reset perf job " + configBuild.getPerfUploadFrequency());
                e();
            }
        }
    }

    public void b() {
        if (a().isEventUploadSwitchOpen()) {
            bc bcVar = new bc();
            bcVar.a(this.f30a);
            bcVar.a(this.f32a);
            this.f35a.execute(bcVar);
        }
    }

    public void c() {
        if (a().isPerfUploadSwitchOpen()) {
            bc bcVar = new bc();
            bcVar.a(this.f33a);
            bcVar.a(this.f30a);
            this.f35a.execute(bcVar);
        }
    }
}
