package com.ximalaya.ting.android.host.manager.statistic;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.t;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.player.n;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class j implements com.ximalaya.ting.android.opensdk.player.e.e {
    public static long cjb;
    private long bUE;
    private long cjc;
    private long cjd;
    private long cje;
    private Context mContext;
    private static SimpleDateFormat bTU = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    public static boolean isDebug = false;

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void gv(String str);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
        void af(float f);
    }

    public static float ae(float f) {
        return f / 60.0f;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        private static final j cjh = new j();
    }

    public static j Yp() {
        return a.cjh;
    }

    public void init(Context context) {
        List<d> list;
        this.mContext = context.getApplicationContext();
        String str = (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, com.ximalaya.ting.android.host.a.a.bGi, "");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            list = (List) new Gson().fromJson(str, new com.google.gson.c.a<List<d>>() { // from class: com.ximalaya.ting.android.host.manager.statistic.j.1
            }.getType());
        } catch (t e) {
            e.printStackTrace();
            list = null;
        }
        if (l.c(list)) {
            return;
        }
        for (d dVar : list) {
            if (cY(this.mContext).equals(dVar.date)) {
                a(this.mContext, dVar.userId, (long) dVar.cji, false);
            }
        }
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, com.ximalaya.ting.android.host.a.a.bGi);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void Yq() throws Throwable {
        long jYr = Yr() / 1000;
        if (isDebug) {
            logToSd("onSoundSwitch == " + com.ximalaya.ting.android.host.manager.a.c.getUid() + "    " + jYr);
        }
        a(this.mContext, com.ximalaya.ting.android.host.manager.a.c.getUid(), jYr, false);
        this.cjd = 0L;
        this.cje = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void w(int i, boolean z) throws Throwable {
        if (z) {
            this.cjc = System.currentTimeMillis();
        } else {
            this.cjc = i;
        }
        if (isDebug) {
            logToSd("onPlayStart == " + this.cjc);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void Kj() throws Throwable {
        long jYr = Yr() / 1000;
        if (isDebug) {
            logToSd("onPlayStop == " + com.ximalaya.ting.android.host.manager.a.c.getUid() + "    " + jYr);
        }
        a(this.mContext, com.ximalaya.ting.android.host.manager.a.c.getUid(), jYr, false);
        this.cjd = 0L;
        this.cje = 0L;
    }

    public long Yr() {
        long j = this.cjd;
        long j2 = j - this.cje;
        this.cje = j;
        if (j2 > 0) {
            return j2;
        }
        return 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void kE(int i) {
        this.cjc = i;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void f(int i, int i2, boolean z) throws Throwable {
        if (!z) {
            long j = i;
            long j2 = this.cjc;
            long j3 = j - j2;
            if (j3 > 0 && j3 <= 3000) {
                this.cjd = (this.cjd + j) - j2;
            }
            this.cjc = j;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.cjc;
            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 3000) {
                this.cjd += jCurrentTimeMillis;
            }
            this.cjc = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.bUE <= 10000) {
            if (System.currentTimeMillis() < this.bUE) {
                this.bUE = System.currentTimeMillis();
                return;
            }
            return;
        }
        long jYr = Yr() / 1000;
        if (isDebug) {
            logToSd("onPlayProgress == " + com.ximalaya.ting.android.host.manager.a.c.getUid() + "    " + jYr);
        }
        a(this.mContext, com.ximalaya.ting.android.host.manager.a.c.getUid(), jYr, false);
        this.bUE = System.currentTimeMillis();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.e
    public void release() {
        this.cjc = 0L;
        this.cjd = 0L;
        this.cje = 0L;
    }

    public static String cY(Context context) {
        String str;
        try {
            str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", com.ximalaya.ting.android.host.a.a.bGl, "");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        return TextUtils.isEmpty(str) ? bTU.format(new Date()) : str;
    }

    public static void a(Context context, long j, c cVar) throws Throwable {
        if (cVar != null) {
            try {
                String str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", j + "", "");
                String strCY = cY(context);
                if (isDebug) {
                    logToSd("getPlayDuration == " + j + "    " + str);
                }
                if (!TextUtils.isEmpty(str) && str.contains("@")) {
                    String[] strArrSplit = str.split("@");
                    if (strArrSplit.length >= 2 && strCY.equals(strArrSplit[0])) {
                        cVar.af(ae(jq(strArrSplit[1])));
                        return;
                    }
                }
                cVar.af(ae(0.0f));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    public static void a(Context context, long j, long j2, boolean z) throws Throwable {
        String str;
        long jJq;
        try {
            str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", j + "", "");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        String strCY = cY(context);
        if (TextUtils.isEmpty(str) || !str.contains("@")) {
            jJq = j2;
        } else {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length < 2 || !strCY.equals(strArrSplit[0]) || z) {
                jJq = j2;
            } else {
                jJq = jq(strArrSplit[1]) + j2;
            }
        }
        if (isDebug) {
            logToSd("saveDuration ==     " + jJq);
        }
        try {
            UserOneDataOperatingSPContentProvider.d(context, "string", j + "", strCY + "@" + jJq);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (z) {
            return;
        }
        b(context, j, j2);
    }

    private static void b(Context context, long j, long j2) throws Throwable {
        String str;
        try {
            str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", j + "-all", "");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            j2 += jq(str);
        }
        if (isDebug) {
            logToSd("saveDuration ==     " + j2);
        }
        try {
            UserOneDataOperatingSPContentProvider.d(context, "string", j + "-all", j2 + "");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static long jq(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static void i(Context context, long j) {
        try {
            String str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", j + "", "");
            String strCY = cY(context);
            String str2 = (String) UserOneDataOperatingSPContentProvider.c(context, "string", cjb + "", "");
            long jJq = 0;
            if (!TextUtils.isEmpty(str2) && str2.contains("@")) {
                String[] strArrSplit = str2.split("@");
                if (strArrSplit.length >= 2 && strCY.equals(strArrSplit[0])) {
                    jJq = jq(strArrSplit[1]);
                }
                UserOneDataOperatingSPContentProvider.d(context, "string", cjb + "", "");
            }
            if (!TextUtils.isEmpty(str) && str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length >= 2 && strCY.equals(strArrSplit2[0])) {
                    jJq += jq(strArrSplit2[1]);
                }
            }
            UserOneDataOperatingSPContentProvider.d(context, "string", j + "", strCY + "@" + jJq);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(final Context context, final b bVar) throws Throwable {
        a(context, com.ximalaya.ting.android.host.manager.a.c.getUid(), new c() { // from class: com.ximalaya.ting.android.host.manager.statistic.j.2
            @Override // com.ximalaya.ting.android.host.manager.statistic.j.c
            public void af(float f) {
                j.a((int) f, context, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(int i, Context context, b bVar) {
        StringBuilder sb = new StringBuilder();
        String strJr = n.jr("date=" + cY(context) + "&listenTime=" + i + "&secret=xmly@20180223!");
        sb.append("{");
        sb.append("\"date\"");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(cY(context));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("\"listenTime\"");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("\"checkData\"");
        sb.append(":\"");
        sb.append(strJr);
        sb.append("\"");
        sb.append("}");
        if (bVar != null) {
            bVar.gv(sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class d {
        private float cji;
        private String date;
        private long userId;
    }

    public static void logToSd(String str) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        System.out.println("UserOneDate = " + str);
        com.ximalaya.ting.android.xmutil.d.logToSd(jCurrentTimeMillis + " - " + str, getLogFilePath());
    }

    public static File getLogFilePath() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return null;
            }
            File file = new File(Environment.getExternalStorageDirectory() + "/ting/errorLog/userInfo.log");
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return file;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }
}
