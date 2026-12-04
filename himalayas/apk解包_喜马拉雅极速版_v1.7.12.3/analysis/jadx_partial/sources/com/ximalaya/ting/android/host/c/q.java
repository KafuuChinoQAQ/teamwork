package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.statistic.UserOneDataOperatingSPContentProvider;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class q implements com.ximalaya.ting.android.opensdk.player.service.c {
    private static SimpleDateFormat bTU = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    private long bUD;
    private long bUE;
    private long bUF = 0;

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static final q bUG = new q();
    }

    public static q RH() {
        return a.bUG;
    }

    public void RI() {
        XmPlayerService.e(this);
    }

    public void e(Context context, int i, boolean z) {
        int iHo;
        String strCY = cY(context);
        if (strCY == null) {
            return;
        }
        String str = null;
        try {
            try {
                str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", "listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid(), "");
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (TextUtils.isEmpty(str) || !str.contains("@")) {
                iHo = i;
            } else {
                String[] strArrSplit = str.split("@");
                if (strArrSplit.length >= 2 && strCY.equals(strArrSplit[0])) {
                    iHo = ho(strArrSplit[1]) + i;
                } else {
                    new com.ximalaya.ting.android.xmtrace.g.j().nl(10730).mO("playLogs").bj("listenType", "dateChangeLogs").bj("firstSaveListen", "" + i).bj("isFromPlayer", String.valueOf(z)).ath();
                    iHo = i;
                }
            }
            if (iHo > 86400) {
                iHo = 0;
            }
            e.log("时长记录=日期:" + strCY + " 此次保存时长=" + i + " 当天收听时长=" + iHo);
            UserOneDataOperatingSPContentProvider.d(context, "string", "listen_task_record_local_date", strCY);
            StringBuilder sb = new StringBuilder();
            sb.append("listen_task_");
            sb.append(com.ximalaya.ting.android.host.manager.a.c.getUid());
            UserOneDataOperatingSPContentProvider.d(context, "string", sb.toString(), strCY + "@" + iHo);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int ho(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public String cY(Context context) {
        try {
            long jCZ = cZ(context);
            if (jCZ <= 0) {
                return null;
            }
            return bTU.format(Long.valueOf(jCZ));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String aE(long j) {
        if (j <= 0) {
            return null;
        }
        try {
            return bTU.format(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    long cZ(Context context) {
        try {
            long jLongValue = ((Long) UserOneDataOperatingSPContentProvider.c(context, "long", "listen_task_service_time", 0)).longValue();
            long jLongValue2 = ((Long) UserOneDataOperatingSPContentProvider.c(context, "long", "listen_task_elapsedrealtime", 0)).longValue();
            if (jLongValue != 0 && jLongValue2 != 0 && SystemClock.elapsedRealtime() >= jLongValue2) {
                return jLongValue + (SystemClock.elapsedRealtime() - jLongValue2);
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private void RJ() {
        if (this.bUF > 1000) {
            this.bUF = 0L;
        }
        if (this.bUD > 0) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.bUD) + this.bUF;
            if (jElapsedRealtime < 1000) {
                return;
            }
            this.bUF = jElapsedRealtime % 1000;
            e(MainApplication.getMyApplicationContext(), (int) (jElapsedRealtime / 1000), true);
            this.bUD = 0L;
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        this.bUD = SystemClock.elapsedRealtime();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        RJ();
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        RJ();
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        RJ();
        this.bUD = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
        RJ();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        RJ();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
        if (XmPlayerService.anZ() == null || XmPlayerService.anZ().isPlaying()) {
            return;
        }
        RJ();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        if (SystemClock.elapsedRealtime() - this.bUE > 10000) {
            this.bUE = SystemClock.elapsedRealtime();
            RK();
        }
    }

    public void RK() {
        RJ();
        if (XmPlayerService.anZ() != null && XmPlayerService.anZ().isPlaying() && this.bUD == 0) {
            this.bUD = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        RJ();
        return false;
    }
}
