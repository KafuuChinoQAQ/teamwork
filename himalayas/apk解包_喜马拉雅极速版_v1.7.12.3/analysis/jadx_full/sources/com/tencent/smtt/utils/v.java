package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class v {
    private static v c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f3878b = null;
    private String d = "http://log.tbs.qq.com/ajax?c=pu&v=2&k=";
    private String e = "http://log.tbs.qq.com/ajax?c=pu&tk=";
    private String f = "http://wup.imtt.qq.com:8080";
    private String g = "http://log.tbs.qq.com/ajax?c=dl&k=";
    private String h = "http://cfg.imtt.qq.com/tbs?v=2&mk=";
    private String i = "http://log.tbs.qq.com/ajax?c=ul&v=2&k=";
    private String j = "http://mqqad.html5.qq.com/adjs";
    private String k = "http://log.tbs.qq.com/ajax?c=ucfu&k=";

    @TargetApi(11)
    private v(Context context) {
        this.f3877a = null;
        TbsLog.w("TbsCommonConfig", "TbsCommonConfig constructing...");
        this.f3877a = context.getApplicationContext();
        g();
    }

    public static synchronized v a() {
        return c;
    }

    public static synchronized v a(Context context) {
        if (c == null) {
            c = new v(context);
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void g() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Throwable th2;
        try {
            File fileH = h();
            if (fileH == null) {
                TbsLog.e("TbsCommonConfig", "Config file is null, default values will be applied");
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileH));
            try {
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("pv_post_url", "");
                    if (!"".equals(property)) {
                        this.d = property;
                    }
                    String property2 = properties.getProperty("wup_proxy_domain", "");
                    if (!"".equals(property2)) {
                        this.f = property2;
                    }
                    String property3 = properties.getProperty("tbs_download_stat_post_url", "");
                    if (!"".equals(property3)) {
                        this.g = property3;
                    }
                    String property4 = properties.getProperty("tbs_downloader_post_url", "");
                    if (!"".equals(property4)) {
                        this.h = property4;
                    }
                    String property5 = properties.getProperty("tbs_log_post_url", "");
                    if (!"".equals(property5)) {
                        this.i = property5;
                    }
                    String property6 = properties.getProperty("tips_url", "");
                    if (!"".equals(property6)) {
                        this.j = property6;
                    }
                    String property7 = properties.getProperty("tbs_cmd_post_url", "");
                    if (!"".equals(property7)) {
                        this.k = property7;
                    }
                    String property8 = properties.getProperty("pv_post_url_tk", "");
                    if (!"".equals(property8)) {
                        this.e = property8;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    StringWriter stringWriter = new StringWriter();
                    th2.printStackTrace(new PrintWriter(stringWriter));
                    TbsLog.e("TbsCommonConfig", "exceptions occurred1:" + stringWriter.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            bufferedInputStream = null;
            th = th5;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            throw th;
        }
    }

    private File h() {
        File file = null;
        try {
            if (this.f3878b == null) {
                this.f3878b = new File(k.a(this.f3877a, 5));
                if (this.f3878b == null || !this.f3878b.isDirectory()) {
                    return null;
                }
            }
            File file2 = new File(this.f3878b, "tbsnet.conf");
            if (!file2.exists()) {
                TbsLog.e("TbsCommonConfig", "Get file(" + file2.getCanonicalPath() + ") failed!");
                return null;
            }
            try {
                TbsLog.w("TbsCommonConfig", "pathc:" + file2.getCanonicalPath());
                return file2;
            } catch (Throwable th) {
                th = th;
                file = file2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        TbsLog.e("TbsCommonConfig", "exceptions occurred2:" + stringWriter.toString());
        return file;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.i;
    }

    public String f() {
        return this.e;
    }
}
