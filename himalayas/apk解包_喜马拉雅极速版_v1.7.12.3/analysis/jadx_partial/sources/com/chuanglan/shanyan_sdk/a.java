package com.chuanglan.shanyan_sdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.TraceLogger;
import com.chuanglan.shanyan_sdk.c.j;
import com.chuanglan.shanyan_sdk.c.r;
import com.chuanglan.shanyan_sdk.d.c;
import com.chuanglan.shanyan_sdk.d.e;
import com.chuanglan.shanyan_sdk.d.f;
import com.chuanglan.shanyan_sdk.e.o;
import com.chuanglan.shanyan_sdk.e.q;
import com.chuanglan.shanyan_sdk.e.s;
import com.chuanglan.shanyan_sdk.e.t;
import com.chuanglan.shanyan_sdk.e.u;
import com.chuanglan.shanyan_sdk.e.v;
import com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity;
import com.chuanglan.shanyan_sdk.view.g;
import com.cmic.sso.sdk.AuthRegisterViewConfig;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.utils.rglistener.CustomInterface;
import com.sdk.base.module.manager.SDKManager;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a aHv;
    private com.chuanglan.shanyan_sdk.d.b aHA;
    private ExecutorService aHB;
    private com.chuanglan.shanyan_sdk.d.a aHD;
    private AuthnHelper aHw;
    private e aHx;
    private f aHy;
    private c aHz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2412b;
    private boolean k;
    private com.chuanglan.shanyan_sdk.e.a aHC = null;
    private ArrayList<g> j = null;
    private String m = null;
    private String n = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;

    private void a() {
        q.wM().a(new q.a() { // from class: com.chuanglan.shanyan_sdk.a.8
            @Override // com.chuanglan.shanyan_sdk.e.q.a
            public void a(int i) {
                b.aHV.set(1);
            }

            @Override // com.chuanglan.shanyan_sdk.e.q.a
            public void a(int i, int i2, String str, String str2, String str3, String str4, long j, long j2) {
                int i3;
                a aVar;
                int i4;
                String str5;
                String str6;
                String str7;
                boolean z;
                boolean z2;
                boolean z3;
                o oVarWL;
                String str8;
                String str9;
                String str10;
                boolean z4;
                boolean z5;
                int i5;
                long j3;
                long j4;
                b.aHV.set(0);
                if (i2 != 11) {
                    switch (i2) {
                        case 2:
                            b.aHU.set(false);
                            a.this.a(i, i2, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, j2 + "", j, j, str3, str4, true, true);
                            if (b.aHR.getAndSet(false)) {
                                aVar = a.this;
                                i4 = 3;
                                str5 = "1";
                                str6 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                                str7 = j2 + "";
                                z = true;
                                z2 = false;
                                z3 = z2;
                                aVar.b(i, i4, str5, str6, str, str7, j, j, str3, str4, z, z3);
                            }
                            break;
                        case 3:
                            b.aHR.set(false);
                            b.aHU.set(false);
                            aVar = a.this;
                            str5 = "1";
                            str6 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                            str7 = j2 + "";
                            z = true;
                            z2 = false;
                            i4 = i2;
                            z3 = z2;
                            aVar.b(i, i4, str5, str6, str, str7, j, j, str3, str4, z, z3);
                            break;
                        default:
                            a.this.a(i, str);
                            if (b.aHR.getAndSet(false)) {
                                aVar = a.this;
                                i4 = 3;
                                str5 = "1";
                                str6 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                                str7 = j2 + "";
                                i = i;
                                str = str;
                                j = j;
                                j = j;
                                str3 = str3;
                                str4 = str4;
                                z = true;
                                z3 = false;
                                aVar.b(i, i4, str5, str6, str, str7, j, j, str3, str4, z, z3);
                            } else if (!b.aHQ.getAndSet(false)) {
                                if (b.aHS.getAndSet(false)) {
                                    a.this.e(i, str);
                                    long jUptimeMillis = SystemClock.uptimeMillis() - b.F;
                                    oVarWL = o.wL();
                                    i5 = 11;
                                    str8 = "1";
                                    str9 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                                    str10 = j2 + "";
                                    j3 = jUptimeMillis;
                                    j4 = jUptimeMillis;
                                    z4 = true;
                                    z5 = false;
                                } else {
                                    oVarWL = o.wL();
                                    str8 = "1";
                                    str9 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                                    str10 = j2 + "";
                                    z4 = true;
                                    z5 = true;
                                    i5 = i2;
                                    j3 = j;
                                    j4 = j;
                                }
                                oVarWL.a(i, i5, str8, str9, str, str10, j3, j4, str3, str4, z4, z5);
                            } else {
                                b.aHU.set(false);
                                a.this.a(i, 2, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, j2 + "", j, j, str3, str4, true, true);
                            }
                            break;
                    }
                    i3 = i;
                } else {
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - b.G;
                    a.this.e(i, str);
                    i3 = i;
                    o.wL().a(i, i2, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, j2 + "", jUptimeMillis2, jUptimeMillis2, str3, str4, true, false);
                }
                b.Q.set(false);
                j.b("ProcessLogger", "InitFailEnd===code=" + i3 + "processName==" + i2 + "result==" + str + "innerCode==" + str3 + "innerDesc==" + str4);
            }

            @Override // com.chuanglan.shanyan_sdk.e.q.a
            public void a(int i, int i2, String str, String str2, boolean z, long j, long j2) {
                AnonymousClass8 anonymousClass8;
                CtAuth ctAuth;
                Context context;
                TraceLogger traceLogger;
                o oVarWL;
                String str3;
                String str4;
                String str5;
                StringBuilder sb;
                String string;
                boolean z2;
                u uVarWQ;
                int i3;
                b.aHV.set(2);
                if (i2 != 11) {
                    switch (i2) {
                        case 2:
                            u.wQ().b(i2, null, SystemClock.uptimeMillis(), System.currentTimeMillis());
                            oVarWL = o.wL();
                            str3 = "1";
                            str4 = "1";
                            str5 = j2 + "";
                            sb = new StringBuilder();
                            sb.append(i);
                            sb.append("");
                            string = sb.toString();
                            z2 = true;
                            break;
                        case 3:
                            u.wQ().b(i2, null, SystemClock.uptimeMillis(), System.currentTimeMillis());
                            oVarWL = o.wL();
                            str3 = "1";
                            str4 = "1";
                            str5 = j2 + "";
                            sb = new StringBuilder();
                            sb.append(i);
                            sb.append("");
                            string = sb.toString();
                            z2 = true;
                            break;
                        default:
                            a.this.a(i, str);
                            if (!b.aHR.get()) {
                                if (b.aHQ.getAndSet(false)) {
                                    uVarWQ = u.wQ();
                                    i3 = 2;
                                } else if (b.aHS.getAndSet(false)) {
                                    com.chuanglan.shanyan_sdk.e.b.wK().a(a.this.aHB, a.this.m);
                                }
                                oVarWL = o.wL();
                                str3 = "1";
                                str4 = "1";
                                str5 = j2 + "";
                                string = i + "";
                                z2 = true;
                            } else {
                                uVarWQ = u.wQ();
                                i3 = 3;
                            }
                            uVarWQ.b(i3, null, SystemClock.uptimeMillis(), System.currentTimeMillis());
                            oVarWL = o.wL();
                            str3 = "1";
                            str4 = "1";
                            str5 = j2 + "";
                            string = i + "";
                            z2 = true;
                            break;
                    }
                    oVarWL.a(i, i2, str3, str4, str, str5, j, j, string, str2, z2, z);
                    anonymousClass8 = this;
                } else {
                    long jUptimeMillis = SystemClock.uptimeMillis() - b.G;
                    anonymousClass8 = this;
                    com.chuanglan.shanyan_sdk.e.b.wK().a(a.this.aHB, a.this.m);
                    o.wL().a(i, i2, "1", "1", str, j2 + "", jUptimeMillis, jUptimeMillis, i + "", str2, true, z);
                }
                b.Q.set(false);
                String str6 = (String) com.chuanglan.shanyan_sdk.c.q.b(a.this.f2412b, "ctccAppid", "");
                String str7 = (String) com.chuanglan.shanyan_sdk.c.q.b(a.this.f2412b, "ctccAppkey", "");
                if (b.h) {
                    ctAuth = CtAuth.getInstance();
                    context = a.this.f2412b;
                    traceLogger = new TraceLogger() { // from class: com.chuanglan.shanyan_sdk.a.8.1
                        @Override // cn.com.chinatelecom.account.api.TraceLogger
                        public void debug(String str8, String str9) {
                            j.b("TraceLogger", "debug===S==" + str8 + "S1==" + str9);
                        }

                        @Override // cn.com.chinatelecom.account.api.TraceLogger
                        public void info(String str8, String str9) {
                            j.b("TraceLogger", "info===S==" + str8 + "S1==" + str9);
                        }

                        @Override // cn.com.chinatelecom.account.api.TraceLogger
                        public void warn(String str8, String str9, Throwable th) {
                            j.b("TraceLogger", "warn===S==" + str8 + "S1==" + str9 + "Throwable==" + th);
                        }
                    };
                } else {
                    ctAuth = CtAuth.getInstance();
                    context = a.this.f2412b;
                    traceLogger = null;
                }
                ctAuth.init(context, str6, str7, traceLogger);
                j.b("ProcessLogger", "InitSuccessEnd===code=" + i + "processName==" + i2 + "result==" + str + "innerCode==" + i + "innerDesc=" + str2);
            }
        });
    }

    private void a(final int i) {
        Runnable runnable = new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.1
            @Override // java.lang.Runnable
            public void run() {
                q.wM().c(i, SystemClock.uptimeMillis(), System.currentTimeMillis());
            }
        };
        if (b.Q.getAndSet(true)) {
            return;
        }
        this.aHB.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final int i2, final String str, final String str2, final String str3, final String str4, final long j, final long j2, final String str5, final String str6, final boolean z, final boolean z2) {
        if (this.aHA != null) {
            r.a();
            a(new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.aHA != null) {
                        a.this.aHA.g(i, str3);
                        a.this.aHA = null;
                        o.wL().a(i, i2, str, str2, str3, str4, j, j2, str5, str6, z, z2);
                    }
                }
            });
        }
    }

    private void a(int i, final g gVar) {
        StringBuilder sb;
        String str;
        boolean z = gVar.f2494b;
        if (gVar.f2493a) {
            sb = new StringBuilder();
            sb.append("cmcc");
            sb.append(i);
            str = "umcskd_authority_finish";
        } else {
            sb = new StringBuilder();
            sb.append("umcskd");
            sb.append(i);
            str = "_authority";
        }
        sb.append(str);
        this.aHw.addAuthRegistViewConfig(sb.toString(), new AuthRegisterViewConfig.Builder().setView(gVar.aKq).setRootViewId(z ? 1 : 0).setCustomInterface(new CustomInterface() { // from class: com.chuanglan.shanyan_sdk.a.5
            @Override // com.cmic.sso.sdk.utils.rglistener.CustomInterface
            public void onClick(Context context) {
                if (gVar.aKr != null) {
                    gVar.aKr.c(context, gVar.aKq);
                }
            }
        }).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final String str) {
        if (this.aHz != null) {
            a(new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.12
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.aHz != null) {
                        a.this.aHz.h(i, str);
                        a.this.aHz = null;
                    }
                }
            });
        }
    }

    private void a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    private void b() {
        u.wQ().a(new u.a() { // from class: com.chuanglan.shanyan_sdk.a.9
            @Override // com.chuanglan.shanyan_sdk.e.u.a
            public void a() {
            }

            @Override // com.chuanglan.shanyan_sdk.e.u.a
            public void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3, boolean z) {
                a aVar;
                int i3;
                String str4;
                String str5;
                StringBuilder sb;
                b.aHT = false;
                b.aHU.set(false);
                long jUptimeMillis = SystemClock.uptimeMillis() - j2;
                long jLongValue = ((Long) com.chuanglan.shanyan_sdk.c.q.b(a.this.f2412b, "preFailFlag", 3L)).longValue();
                if (!"cache".equals(str3)) {
                    com.chuanglan.shanyan_sdk.c.q.a(a.this.f2412b, "timeend", Long.valueOf(System.currentTimeMillis() + (jLongValue * 1000)));
                }
                switch (i2) {
                    case 3:
                        b.aHR.set(false);
                        aVar = a.this;
                        i3 = 3;
                        str4 = "2";
                        str5 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        sb = new StringBuilder();
                        sb.append(j3);
                        sb.append("");
                        aVar.b(i, i3, str4, str5, str, sb.toString(), j, jUptimeMillis, str2, str3, false, z);
                        break;
                    case 4:
                        a.this.d(i, str);
                        o.wL().a(i, 4, "2", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, j3 + "", j, jUptimeMillis, str2, str3, false, z);
                        break;
                    default:
                        a.this.a(i, i2, "2", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, j3 + "", j, jUptimeMillis, str2, str3, false, z);
                        if (b.aHR.getAndSet(false)) {
                            aVar = a.this;
                            i3 = 3;
                            str4 = "2";
                            str5 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                            sb = new StringBuilder();
                            sb.append(j3);
                            sb.append("");
                            aVar.b(i, i3, str4, str5, str, sb.toString(), j, jUptimeMillis, str2, str3, false, z);
                        }
                        break;
                }
                j.b("ProcessLogger", "PreInitialFailEnd===code=" + i + "processName==" + i2 + "result==" + str + "innerCode==" + str2 + "innerDesc==" + str3);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0113, code lost:
            
                if (3 == r24) goto L9;
             */
            @Override // com.chuanglan.shanyan_sdk.e.u.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void a(int r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, long r25, long r27, long r29, boolean r31, java.lang.String r32, java.lang.String r33, java.lang.String r34) {
                /*
                    Method dump skipped, instruction units count: 474
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.chuanglan.shanyan_sdk.a.AnonymousClass9.a(int, java.lang.String, java.lang.String, java.lang.String, int, long, long, long, boolean, java.lang.String, java.lang.String, java.lang.String):void");
            }
        });
    }

    private void c() {
        com.chuanglan.shanyan_sdk.e.r.wN().a(new com.chuanglan.shanyan_sdk.e.r.a() { // from class: com.chuanglan.shanyan_sdk.a.10
            @Override // com.chuanglan.shanyan_sdk.e.r.a
            public void a() {
            }

            @Override // com.chuanglan.shanyan_sdk.e.r.a
            public void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3) {
                String str4;
                String str5;
                String str6;
                long jUptimeMillis;
                long jUptimeMillis2;
                boolean z;
                a aVar;
                int i3;
                int i4;
                boolean z2;
                long j4;
                int i5;
                int i6 = 0;
                b.aHU.set(false);
                if (i != 1031) {
                    if (b.J) {
                        long jUptimeMillis3 = SystemClock.uptimeMillis() - b.aHM;
                        if (i != 1011) {
                            if (i != 1023) {
                                i6 = 4;
                            } else {
                                j4 = jUptimeMillis3;
                                i6 = 2;
                            }
                            a.this.d(i, str);
                            i4 = i;
                            o.wL().a(i, 4, i6 + "", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, b.aHN + "", j4, SystemClock.uptimeMillis() - b.C, str2, str3, false, false);
                            i5 = 4;
                        } else {
                            jUptimeMillis3 = 0;
                        }
                        j4 = jUptimeMillis3;
                        a.this.d(i, str);
                        i4 = i;
                        o.wL().a(i, 4, i6 + "", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, b.aHN + "", j4, SystemClock.uptimeMillis() - b.C, str2, str3, false, false);
                        i5 = 4;
                    } else {
                        b.aHP.set(true);
                        int i7 = i != 1023 ? 3 : 2;
                        a aVar2 = a.this;
                        str4 = i7 + "";
                        str5 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        str6 = j3 + "";
                        jUptimeMillis = SystemClock.uptimeMillis() - j;
                        jUptimeMillis2 = SystemClock.uptimeMillis() - j2;
                        z = false;
                        aVar = aVar2;
                        i3 = 3;
                        i4 = i;
                        z2 = false;
                    }
                    j.b("ProcessLogger", "LoginFailEnd===code=" + i4 + "processName==" + i5 + "result==" + str + "innerCode==" + str2 + "innerDesc==" + str3);
                }
                a aVar3 = a.this;
                str6 = j3 + "";
                jUptimeMillis = SystemClock.uptimeMillis() - j;
                jUptimeMillis2 = SystemClock.uptimeMillis() - j2;
                aVar = aVar3;
                i3 = 3;
                str4 = "3";
                str5 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                z = false;
                i4 = i;
                z2 = false;
                aVar.b(i, i3, str4, str5, str, str6, jUptimeMillis, jUptimeMillis2, str2, str3, z, z2);
                i5 = 3;
                j.b("ProcessLogger", "LoginFailEnd===code=" + i4 + "processName==" + i5 + "result==" + str + "innerCode==" + str2 + "innerDesc==" + str3);
            }

            @Override // com.chuanglan.shanyan_sdk.e.r.a
            public void a(int i, String str, String str2, long j, long j2, long j3) {
                int i2;
                int i3;
                String str3;
                String str4;
                b.aHU.set(false);
                if (b.J) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - b.aHM;
                    if (i != 1022) {
                        a.this.d(i, str);
                        str3 = "4";
                        str4 = "一键登录成功";
                    } else {
                        str3 = "2";
                        str4 = str;
                    }
                    i2 = i;
                    o.wL().a(i, 4, str3, "1", str4, b.aHN + "", jUptimeMillis, SystemClock.uptimeMillis() - b.C, i + "", str4, false, false);
                    i3 = 4;
                } else {
                    i2 = i;
                    if (i2 == 1022) {
                        o.wL().a(i, 3, "2", "1", str, j3 + "", SystemClock.uptimeMillis() - j, SystemClock.uptimeMillis() - j2, i2 + "", str, false, false);
                    } else {
                        i2 = i2;
                        a.this.b(i, 3, Event.VALUE_TYPE_SOURCE_MODULE, "1", str, j3 + "", SystemClock.uptimeMillis() - j, SystemClock.uptimeMillis() - j2, i2 + "", str, false, false);
                    }
                    i3 = 3;
                }
                j.b("ProcessLogger", "LoginSuccessEnd===code=" + i2 + "processName==" + i3 + "result==" + str + "innerCode==");
            }
        });
    }

    private void d() {
        com.chuanglan.shanyan_sdk.e.b.wK().a(new com.chuanglan.shanyan_sdk.e.b.a() { // from class: com.chuanglan.shanyan_sdk.a.6
            @Override // com.chuanglan.shanyan_sdk.e.b.a
            public void a() {
                a.this.n = System.currentTimeMillis() + "";
            }

            @Override // com.chuanglan.shanyan_sdk.e.b.a
            public void a(int i, String str, int i2, String str2, String str3, long j) {
                j.b("ProcessLogger", "code=" + i + "result=" + str);
                a.this.n = b.F + "";
                long jUptimeMillis = SystemClock.uptimeMillis() - b.G;
                a.this.e(i, str);
                o.wL().a(i, 11, i2 + "", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, str, a.this.n, j, jUptimeMillis, i + "", str3, false, false);
            }

            @Override // com.chuanglan.shanyan_sdk.e.b.a
            public void a(int i, String str, String str2, long j) {
                j.b("ProcessLogger", "code=" + i + "result=" + str);
                a aVar = a.this;
                StringBuilder sb = new StringBuilder();
                sb.append(b.F);
                sb.append("");
                aVar.n = sb.toString();
                long jUptimeMillis = SystemClock.uptimeMillis() - b.G;
                a.this.e(i, str);
                o.wL().a(i, 11, "11", "1", "本机号校验成功", a.this.n, j, jUptimeMillis, i + "", "本机号校验成功", false, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final int i, final String str) {
        if (this.aHx != null) {
            a(new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.3
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.aHx != null) {
                        a.this.aHx.i(i, str);
                        a.this.aHx = null;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final int i, final String str) {
        if (this.aHD != null) {
            a(new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.7
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.aHD != null) {
                        a.this.aHD.f(i, str);
                        a.this.aHD = null;
                    }
                }
            });
        }
    }

    public static a vB() {
        if (aHv == null) {
            synchronized (a.class) {
                if (aHv == null) {
                    aHv = new a();
                }
            }
        }
        return aHv;
    }

    public void a(final int i, final String str, final long j, final long j2) {
        Runnable runnable = new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Integer num = (Integer) com.chuanglan.shanyan_sdk.c.q.b(a.this.f2412b, "getPhoneInfoTimeOut", 4);
                    if (num == null) {
                        num = 4;
                    }
                    r.a(num.intValue() * 1000, i, SystemClock.uptimeMillis(), j, j2);
                    switch (b.aHV.get()) {
                        case 0:
                            if (1 != ((Integer) com.chuanglan.shanyan_sdk.c.q.b(a.this.f2412b, "accOff", 0)).intValue()) {
                                b.aHQ.set(true);
                                q.wM().c(i, j, j2);
                            } else {
                                u.wQ().a(1032, "用户被禁用", i, "1032", "check_error", 0L, j, j2, true);
                            }
                            break;
                        case 1:
                            (i == 2 ? b.aHQ : b.aHR).set(true);
                            break;
                        case 2:
                            b.aHQ.set(true);
                            u.wQ().b(i, str, j, j2);
                            break;
                        default:
                            break;
                    }
                } catch (Exception e) {
                    r.a();
                    e.printStackTrace();
                    u.wQ().a(1014, "getPhoneInfoMethod()" + e.toString(), i, "1014", e.getClass().getName(), 0L, j, j2, false);
                }
            }
        };
        if (this.f2412b == null) {
            a(1014, i, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "getPhoneInfoMethod()未初始化", "", 0L, 0L, "1014", "getPhoneInfoMethod()未初始化", true, true);
        } else {
            if (b.aHU.getAndSet(true)) {
                return;
            }
            this.aHB.execute(runnable);
        }
    }

    public void a(Context context, String str, c cVar) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("set()===isAC=");
            sb.append(context instanceof Application);
            sb.append(";isML=");
            sb.append(Looper.getMainLooper() == Looper.myLooper());
            sb.append("version=");
            sb.append("2.3.0.0");
            j.b("ProcessLogger", sb.toString());
            this.f2412b = context;
            this.aHz = cVar;
            com.chuanglan.shanyan_sdk.c.q.a(context, "uuid", "");
            b.aHV.set(0);
            this.aHw = AuthnHelper.getInstance(context);
            if (this.aHB == null) {
                this.aHB = Executors.newSingleThreadExecutor();
            }
            q.wM().a(context, str);
            u.wQ().a(context, this.aHw);
            com.chuanglan.shanyan_sdk.e.r.wN().a(context, this.aHw, str);
            com.chuanglan.shanyan_sdk.e.b.wK().a(context, this.aHw, str);
            t.wP().a(context, str);
            o.wL().a(context, str);
            s.wO().a(context);
            b();
            c();
            d();
            a();
            a(1);
        } catch (Exception e) {
            e.printStackTrace();
            j.b("ExceptionTask", "init()Exception == " + e.toString());
        }
    }

    public void a(com.chuanglan.shanyan_sdk.d.b bVar) {
        this.aHA = bVar;
        a(2, null, SystemClock.uptimeMillis(), System.currentTimeMillis());
    }

    public void a(com.chuanglan.shanyan_sdk.e.a aVar) {
        this.aHC = aVar;
    }

    public void a(boolean z, f fVar, e eVar) {
        this.k = z;
        this.aHy = fVar;
        this.aHx = eVar;
        b.x = System.currentTimeMillis();
        com.chuanglan.shanyan_sdk.e.r.wN().b();
    }

    public void b(final int i, int i2, String str, String str2, final String str3, String str4, long j, long j2, String str5, String str6, boolean z, boolean z2) {
        r.a();
        b.aHU.set(false);
        if (this.aHy != null) {
            a(new Runnable() { // from class: com.chuanglan.shanyan_sdk.a.4
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.aHy != null) {
                        a.this.aHy.j(i, str3);
                        a.this.aHy = null;
                    }
                }
            });
            o.wL().a(i, i2, str, str2, str3, str4, j, j2, str5, str6, z, z2);
        }
    }

    public void setDebug(boolean z) {
        b.h = z;
        SDKManager.setDebug(z);
        AuthnHelper.setDebugMode(z);
    }

    public void vC() {
        if (this.aHC != null) {
            AuthnHelper.getInstance(this.f2412b).setAuthThemeConfig(this.aHC.wG().build());
            v.aB(this.f2412b).b(this.aHC);
            if (this.j == null) {
                this.j = new ArrayList<>();
            }
            if (this.aHC.wH() != null) {
                this.j.clear();
                this.j.addAll(this.aHC.wH());
                for (int i = 0; i < this.j.size(); i++) {
                    a(i, this.j.get(i));
                }
                this.j.clear();
            }
        } else {
            com.chuanglan.shanyan_sdk.e.a aVarWJ = new com.chuanglan.shanyan_sdk.e.a.C0082a().wJ();
            AuthnHelper.getInstance(this.f2412b).setAuthThemeConfig(aVarWJ.wG().build());
            v.aB(this.f2412b).b(aVarWJ);
        }
        com.chuanglan.shanyan_sdk.e.c.aA(this.f2412b).a();
    }

    public void vD() {
        com.chuanglan.shanyan_sdk.e.r.f2469a = false;
        AuthnHelper authnHelper = this.aHw;
        if (authnHelper != null) {
            authnHelper.quitAuthActivity();
        }
        com.chuanglan.shanyan_sdk.e.r.wN().c();
        com.chuanglan.shanyan_sdk.e.c.aA(this.f2412b).b();
        if (ShanYanOneKeyActivity.f2490a == null || ShanYanOneKeyActivity.f2490a.get() == null) {
            return;
        }
        ShanYanOneKeyActivity.f2490a.get().finish();
    }
}
