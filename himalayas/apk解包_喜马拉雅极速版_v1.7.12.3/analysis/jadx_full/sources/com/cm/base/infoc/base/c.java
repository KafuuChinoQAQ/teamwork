package com.cm.base.infoc.base;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.cm.base.infoc.e.f;
import com.cm.base.infoc.e.h;
import com.cm.base.infoc.e.j;
import com.cm.base.infoc.e.l;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ap;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c aKN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Context f2504a;
    private final a<com.cm.base.infoc.c.e> aKO;
    private com.cm.base.infoc.e.a<String, com.cm.base.infoc.c.d> aKP;
    public InputStream aKR;
    public Handler d;
    public String e;
    public String f;
    private int q;
    private long r;
    private long s;
    private long t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2505b = true;
    public boolean c = false;
    private boolean p = false;
    public String g = com.cm.base.infoc.e.c.a();
    private boolean u = false;
    public com.cm.base.infoc.c.c aKQ = com.cm.base.infoc.c.c.OPEN;
    public BroadcastReceiver aKS = new BroadcastReceiver() { // from class: com.cm.base.infoc.base.c.5
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            h.a("广播监听：".concat(String.valueOf(action)));
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (c.this.d != null) {
                    h.a("网络状态发生变化");
                    if (c.this.p) {
                        return;
                    }
                    h.a("20秒后触发网络事件");
                    c.this.d.postDelayed(c.this.aKT, 20000L);
                    return;
                }
                return;
            }
            if (action.equals("com.cm.base.infoc.kinfoc.ActivityTimer")) {
                if (c.this.d == null || c.this.p) {
                    return;
                }
                h.a(" 60秒后执行定时触发：" + System.currentTimeMillis());
                c.this.d.postDelayed(c.this.aKT, 60000L);
                return;
            }
            if (action.equals("android.intent.action.LOCALE_CHANGED")) {
                h.a("本地环境发生变化");
                b.wZ().b();
            }
        }
    };
    private Runnable aKT = new Runnable() { // from class: com.cm.base.infoc.base.c.6
        @Override // java.lang.Runnable
        public final void run() {
            if (c.this.p) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            h.a("自动线程缓存上报检查:".concat(String.valueOf(jCurrentTimeMillis)));
            c.this.p = true;
            c.this.b(new com.cm.base.infoc.b.b() { // from class: com.cm.base.infoc.base.c.6.1
                @Override // com.cm.base.infoc.b.b
                public final void a() {
                    h.a("完成自动上报");
                    c.this.p = false;
                }
            });
            h.a("自动线程缓存上报检查所用时间:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    };
    long k = System.currentTimeMillis();
    long l = System.currentTimeMillis();

    public static c xa() {
        if (aKN == null) {
            synchronized (c.class) {
                if (aKN == null) {
                    aKN = new c();
                }
            }
        }
        return aKN;
    }

    private c() {
        a.C0084a c0084a = new a.C0084a();
        c0084a.aKI = new a.b<com.cm.base.infoc.c.e>() { // from class: com.cm.base.infoc.base.c.1
            @Override // com.cm.base.infoc.base.a.b
            public final /* bridge */ /* synthetic */ void a(com.cm.base.infoc.c.e eVar) {
                com.cm.base.infoc.c.e eVar2 = eVar;
                if (eVar2 != null) {
                    c.a(c.this, eVar2);
                }
            }
        };
        this.aKO = new a<>(c0084a, (byte) 0);
    }

    public final void a(com.cm.base.infoc.c.e eVar) {
        this.aKO.a(eVar);
    }

    private void a(final String str, final byte[] bArr) {
        if (this.aKQ == com.cm.base.infoc.c.c.CLOSED) {
            h.a("上报被关闭");
            return;
        }
        if (!j.a(this.f2504a) || this.aKQ == com.cm.base.infoc.c.c.SAVE_ONLY) {
            f.a(this.f2504a, "urgent", str, bArr);
            return;
        }
        if (bArr == null) {
            h.b(str + " 埋点序列化为空，请检查传入数据和kfmt.dat中埋点对应字段是否一致");
            return;
        }
        final com.cm.base.infoc.d.b bVarXg = com.cm.base.infoc.d.b.xg();
        final com.cm.base.infoc.b.a aVar = new com.cm.base.infoc.b.a() { // from class: com.cm.base.infoc.base.c.2
            final /* synthetic */ com.cm.base.infoc.b.a aKV = null;

            @Override // com.cm.base.infoc.b.a
            public final void a() {
                h.a("上报数据成功：" + str);
                com.cm.base.infoc.b.a aVar2 = this.aKV;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // com.cm.base.infoc.b.a
            public final void a(byte[] bArr2) {
                h.a("上报数失败：" + str);
                com.cm.base.infoc.b.a aVar2 = this.aKV;
                if (aVar2 != null) {
                    aVar2.a(bArr2);
                }
                f.a(c.this.f2504a, "urgent", str, bArr2);
            }
        };
        bVarXg.f2516a.execute(new Runnable() { // from class: com.cm.base.infoc.d.b.2

            /* JADX INFO: renamed from: a */
            final /* synthetic */ byte[] f2519a;
            final /* synthetic */ com.cm.base.infoc.b.a aKV;

            public AnonymousClass2() {
                bArr = bArr;
                aVar = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.a(b.this.c + "/c/v2/", bArr, aVar);
            }
        });
    }

    private void b(String str, byte[] bArr) {
        if (this.aKQ == com.cm.base.infoc.c.c.CLOSED) {
            h.a("上报被关闭");
            return;
        }
        f.a(this.f2504a, "batch", str, bArr);
        if (this.aKQ == com.cm.base.infoc.c.c.OPEN && this.f2505b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.q >= 50 || jCurrentTimeMillis - this.s > 600000) {
                a((com.cm.base.infoc.b.b) null);
                this.q = 0;
                this.s = jCurrentTimeMillis;
            }
            this.q++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.cm.base.infoc.b.b bVar) {
        if (j.b(this.f2504a)) {
            com.cm.base.infoc.d.b.xg().a(f.a(this.f2504a, "batch"), bVar);
        } else if (bVar != null) {
            bVar.a();
        }
    }

    public final void b(final com.cm.base.infoc.b.b bVar) {
        if (this.f2504a == null) {
            h.b("reportCacheData error , context is null ");
            bVar.a();
            return;
        }
        if (this.f2505b && this.aKQ != com.cm.base.infoc.c.c.CLOSED) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.r > 21600000) {
                long jA = l.a("sactive_report_time");
                if (jA == -1) {
                    bVar.a();
                    return;
                }
                if (jCurrentTimeMillis - jA > 21600000) {
                    l.a("sactive_report_time", jCurrentTimeMillis);
                    com.cm.base.infoc.c.e eVar = new com.cm.base.infoc.c.e();
                    eVar.f2513a = 3;
                    a(eVar);
                    h.a("产生服务活跃数据");
                }
                this.r = jCurrentTimeMillis;
            }
            if (this.aKQ == com.cm.base.infoc.c.c.OPEN && jCurrentTimeMillis - this.t > 600000 && j.a(this.f2504a)) {
                h.a("符合缓存上报条件");
                this.t = jCurrentTimeMillis;
                final com.cm.base.infoc.d.b bVarXg = com.cm.base.infoc.d.b.xg();
                bVarXg.a(f.a(this.f2504a, "urgent"), new com.cm.base.infoc.b.b() { // from class: com.cm.base.infoc.base.c.4
                    @Override // com.cm.base.infoc.b.b
                    public final void a() {
                        bVarXg.a(f.a(c.this.f2504a, "encrypt"), new com.cm.base.infoc.b.b() { // from class: com.cm.base.infoc.base.c.4.1
                            @Override // com.cm.base.infoc.b.b
                            public final void a() {
                                c.this.a(bVar);
                            }
                        });
                    }
                });
                return;
            }
            h.a("不符合缓存上报条件，网络状态不用或者距离上次检查不到10分钟");
            bVar.a();
            return;
        }
        h.a("不符合缓存上报条件，不是服务进程，或者上报开关被关闭");
        bVar.a();
    }

    public final void b() {
        if (Build.VERSION.SDK_INT >= 21) {
            JobScheduler jobScheduler = (JobScheduler) this.f2504a.getSystemService("jobscheduler");
            if (jobScheduler != null) {
                jobScheduler.cancel(345);
            }
            JobInfo.Builder builder = new JobInfo.Builder(345, new ComponentName(this.f2504a, (Class<?>) MyJobService.class));
            builder.setRequiredNetworkType(1);
            builder.setRequiresCharging(true);
            builder.setRequiresDeviceIdle(true);
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setMinimumLatency(3000000L);
                builder.setOverrideDeadline(3000000L);
            } else {
                builder.setPeriodic(3000000L);
            }
            if (jobScheduler != null) {
                jobScheduler.schedule(builder.build());
                h.a("=============执行JobScheduler==========jobId:345");
            }
        }
    }

    static /* synthetic */ void a(c cVar, com.cm.base.infoc.c.e eVar) {
        byte[] bArrDoFinal;
        byte[] iv;
        byte[] bArr = null;
        if (!cVar.u) {
            if (cVar.f2504a == null) {
                int i = 20;
                while (cVar.f2504a == null) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        h.a(e);
                        i = 0;
                    }
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            if (cVar.f2504a != null) {
                cVar.aKP = new d(cVar.f2504a, cVar.aKR).aLb;
                h.a("加载.dat文件");
                InputStream inputStream = cVar.aKR;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    cVar.aKR = null;
                }
                b bVarWZ = b.wZ();
                bVarWZ.aKL = cVar.aKP;
                bVarWZ.b();
                cVar.u = true;
            } else {
                h.d("KInfocClient loadDat error, context is null");
            }
        }
        h.a("消费了：" + eVar.c);
        final String str = eVar.c;
        ContentValues contentValues = eVar.aLj;
        if (contentValues == null) {
            contentValues = new ContentValues();
        }
        contentValues.put("sessionid", cVar.g);
        if (cVar.c) {
            contentValues.put("uptime2", Long.valueOf(System.currentTimeMillis() / 1000));
        }
        b bVarWZ2 = b.wZ();
        switch (eVar.f2513a) {
            case 0:
                h.b("数据类型错误");
                return;
            case 1:
                cVar.b(str, bVarWZ2.a(str, contentValues));
                return;
            case 2:
                if (!cVar.c) {
                    contentValues.put("uptime2", Long.valueOf(System.currentTimeMillis() / 1000));
                }
                if (!TextUtils.isEmpty(cVar.e) && cVar.aKP != null) {
                    cVar.a(cVar.e, b.wZ().a(cVar.e, contentValues));
                }
                contentValues.put("extra", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                cVar.a("84", b.wZ().a(84, contentValues));
                return;
            case 3:
                if (!cVar.c) {
                    contentValues.put("uptime2", Long.valueOf(System.currentTimeMillis() / 1000));
                }
                if (!com.cm.base.infoc.a.h()) {
                    h.a("分析功能被关闭，不自动上报服务活跃");
                    return;
                }
                if (!TextUtils.isEmpty(cVar.f) && cVar.aKP != null) {
                    cVar.a(cVar.f, b.wZ().a(cVar.f, contentValues));
                }
                contentValues.put("extra", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                cVar.a("83", b.wZ().a(83, contentValues));
                return;
            case 4:
                cVar.a(str, bVarWZ2.a(str, contentValues));
                return;
            case 5:
                byte[] bArrA = bVarWZ2.a(str, contentValues);
                if (cVar.aKQ != com.cm.base.infoc.c.c.CLOSED) {
                    try {
                        com.cm.base.infoc.a.c cVar2 = com.cm.base.infoc.a.c.a.aKA;
                        if (cVar2.aKz != null) {
                            throw cVar2.aKz;
                        }
                        com.cm.base.infoc.a.b bVarWW = cVar2.aKy.wW();
                        SecretKey secretKey = bVarWW.aKw;
                        byte[] bArr2 = bVarWW.f2499b;
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        if (Build.VERSION.SDK_INT > 20) {
                            iv = new byte[12];
                            cVar2.aKx.nextBytes(iv);
                            cipher.init(1, secretKey, new GCMParameterSpec(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, iv));
                            bArrDoFinal = cipher.doFinal(bArrA);
                        } else {
                            cipher.init(1, secretKey);
                            bArrDoFinal = cipher.doFinal(bArrA);
                            iv = cipher.getIV();
                        }
                        int length = bVarWW.f2499b.length + iv.length + bArrDoFinal.length;
                        byte[] bArr3 = new byte[length + 8];
                        bArr3[0] = 1;
                        com.cm.base.infoc.a.a.b();
                        bArr3[1] = 1;
                        bArr3[2] = (byte) (bArr2.length & 255);
                        bArr3[3] = (byte) ((bArr2.length >> 8) & 255);
                        bArr3[4] = (byte) iv.length;
                        bArr3[5] = ap.n;
                        bArr3[6] = (byte) (length & 255);
                        bArr3[7] = (byte) ((length >> 8) & 255);
                        System.arraycopy(bArr2, 0, bArr3, 8, bArr2.length);
                        System.arraycopy(iv, 0, bArr3, bArr2.length + 8, iv.length);
                        System.arraycopy(bArrDoFinal, 0, bArr3, bArr2.length + 8 + iv.length, bArrDoFinal.length);
                        bArr = bArr3;
                        if (bArr != null) {
                            if (!j.a(cVar.f2504a) || cVar.aKQ == com.cm.base.infoc.c.c.SAVE_ONLY) {
                                f.a(cVar.f2504a, "encrypt", str, bArr);
                                return;
                            } else {
                                com.cm.base.infoc.d.b.xg().a(bArr, new com.cm.base.infoc.b.a() { // from class: com.cm.base.infoc.base.c.3
                                    @Override // com.cm.base.infoc.b.a
                                    public final void a() {
                                        h.a("上报加密数据成功：" + str);
                                    }

                                    @Override // com.cm.base.infoc.b.a
                                    public final void a(byte[] bArr4) {
                                        f.a(c.this.f2504a, "encrypt", str, bArr4);
                                        h.a("上报加密数据失败：" + str);
                                    }
                                });
                                return;
                            }
                        }
                        return;
                    } catch (Exception e3) {
                        h.d("reportEncryptData:加密数据失败，tableName：" + str + "errorMsg:" + e3.getMessage());
                        h.a(e3);
                    }
                } else {
                    h.a("上报被关闭");
                    return;
                }
                break;
            case 6:
                cVar.b(str, bVarWZ2.a(85, contentValues));
                return;
            case 7:
                cVar.b(str, bVarWZ2.a(86, contentValues));
                return;
            case 8:
                cVar.a(str, bVarWZ2.a(87, contentValues));
                return;
            default:
                return;
        }
    }
}
