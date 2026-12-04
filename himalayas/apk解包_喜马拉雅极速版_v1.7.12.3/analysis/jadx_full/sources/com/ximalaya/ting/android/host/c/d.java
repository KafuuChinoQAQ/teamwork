package com.ximalaya.ting.android.host.c;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static volatile d bTl;
    private int bTm = 0;
    private int bTn = 0;
    private int bTo = 0;

    public static d QV() {
        if (bTl == null) {
            synchronized (d.class) {
                if (bTl == null) {
                    bTl = new d();
                }
            }
        }
        return bTl;
    }

    public void c(String str, String str2, long j, String str3) {
        long j2;
        if (this.bTm > 3) {
            return;
        }
        try {
            j2 = Long.parseLong(str3);
        } catch (Exception unused) {
            j2 = 0;
        }
        if (j2 == 0) {
            return;
        }
        this.bTm++;
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10730).mO("playLogs").bj("listenType", "dateError").bj("localListen", str).bj("serveListen", str2 + "").bj("localTimeTs", j + "").bj("serveTimeTs", j2 + "").bj("tsDiff", (j2 - j) + "").ath();
    }

    public void a(String str, String str2, long j, String str3, boolean z) {
        long j2;
        int i;
        int i2;
        try {
            j2 = Long.parseLong(str3);
        } catch (Exception unused) {
            j2 = 0;
        }
        if (j2 == 0) {
            return;
        }
        if (z && (i2 = this.bTo) <= 5) {
            this.bTo = i2 + 1;
            new com.ximalaya.ting.android.xmtrace.g.j().nl(10730).mO("playLogs").bj("listenType", "syncLimitMaxLogs").bj("localListen", str).bj("serveListen", str2 + "").bj("localTimeTs", j + "").bj("serveTimeTs", j2 + "").bj("tsDiff", (j2 - j) + "").bj("isMaxLimitTime", String.valueOf(true)).ath();
            return;
        }
        if (z || (i = this.bTn) > 5) {
            return;
        }
        this.bTn = i + 1;
        new com.ximalaya.ting.android.xmtrace.g.j().nl(10730).mO("playLogs").bj("listenType", "syncTimeLogs").bj("localListen", str).bj("serveListen", str2 + "").bj("localTimeTs", j + "").bj("serveTimeTs", j2 + "").bj("tsDiff", (j2 - j) + "").bj("isMaxLimitTime", String.valueOf(false)).ath();
    }
}
