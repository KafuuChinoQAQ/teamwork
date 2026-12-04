package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class bi implements fy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4523a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fm f165a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f168a = new SimpleDateFormat("hh:mm:ss aaa");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f164a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f4524b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fp f166a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f167a = "[Slim] ";

    class a implements fr, fz {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f169a;

        a(boolean z) {
            this.f169a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.fr
        public void a(ff ffVar) {
            StringBuilder sb;
            String string;
            if (bi.f4523a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(bi.this.f168a.format(new Date()));
                sb.append(this.f169a);
                string = ffVar.toString();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(bi.this.f168a.format(new Date()));
                sb.append(this.f169a);
                sb.append(" Blob [");
                sb.append(ffVar.m292a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(ffVar.a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(ffVar.e());
                string = "]";
            }
            sb.append(string);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.fr
        public void a(gd gdVar) {
            StringBuilder sb;
            String strMo330a;
            if (bi.f4523a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(bi.this.f168a.format(new Date()));
                sb.append(this.f169a);
                sb.append(" PKT ");
                strMo330a = gdVar.mo330a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(bi.this.f168a.format(new Date()));
                sb.append(this.f169a);
                sb.append(" PKT [");
                sb.append(gdVar.k());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(gdVar.j());
                strMo330a = "]";
            }
            sb.append(strMo330a);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.fz
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean mo134a(gd gdVar) {
            return true;
        }
    }

    static {
        f4523a = t.a() == 1;
    }

    public bi(fm fmVar) {
        this.f165a = null;
        this.f165a = fmVar;
        a();
    }

    private void a() {
        this.f164a = new a(true);
        this.f4524b = new a(false);
        fm fmVar = this.f165a;
        a aVar = this.f164a;
        fmVar.a(aVar, aVar);
        fm fmVar2 = this.f165a;
        a aVar2 = this.f4524b;
        fmVar2.b(aVar2, aVar2);
        this.f166a = new bj(this);
    }
}
