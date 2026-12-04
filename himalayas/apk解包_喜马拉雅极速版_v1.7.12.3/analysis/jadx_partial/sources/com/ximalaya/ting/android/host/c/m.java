package com.ximalaya.ting.android.host.c;

import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static String bTT = "home_hour_award_get_time_";
    private static SimpleDateFormat bTU = new SimpleDateFormat("yyyyMMddHH", Locale.getDefault());
    private static volatile m bTV;
    private com.ximalaya.ting.android.host.model.earn.j bTW = null;
    private String bTX = "";

    public static m Rs() {
        if (bTV == null) {
            synchronized (m.class) {
                if (bTV == null) {
                    bTV = new m();
                }
            }
        }
        return bTV;
    }

    public long Rt() {
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).getString(bTT + com.ximalaya.ting.android.host.manager.a.c.getUid());
        com.ximalaya.ting.android.host.manager.login.e.log("获取可领取时间==上次保存==" + string);
        if (TextUtils.isEmpty(string)) {
            com.ximalaya.ting.android.host.manager.login.e.log("获取可领取时间==上次没有保存==");
            return 0L;
        }
        String strAE = aE(currentTimeMillis());
        com.ximalaya.ting.android.host.manager.login.e.log("获取可领取时间==当前时间==" + strAE);
        if (!string.equals(strAE)) {
            com.ximalaya.ting.android.host.manager.login.e.log("获取可领取时间==当前和本地保存不一致==");
            return 0L;
        }
        long jRv = Rv() - currentTimeMillis();
        com.ximalaya.ting.android.host.manager.login.e.log("获取可领取时间=需要倒计时==" + jRv);
        if (jRv < 0) {
            jRv = 0;
        }
        if (jRv > 3600000) {
            return 0L;
        }
        return jRv;
    }

    public void Ru() {
        com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext());
        String strAE = aE(currentTimeMillis());
        com.ximalaya.ting.android.host.manager.login.e.log("保存奖励领取时间==" + strAE);
        if (TextUtils.isEmpty(strAE)) {
            return;
        }
        mVarFr.av(bTT + com.ximalaya.ting.android.host.manager.a.c.getUid(), strAE);
    }

    private long currentTimeMillis() {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            return System.currentTimeMillis();
        }
        return j.Re().cR(BaseApplication.getMyApplicationContext());
    }

    private long Rv() {
        Calendar calendar = Calendar.getInstance();
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=1=" + calendar.getTime());
        calendar.setTimeInMillis(currentTimeMillis());
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=2=" + calendar.getTime());
        int i = calendar.get(11);
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=hour=" + i);
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=day=" + calendar.get(6));
        if (i < 23) {
            calendar.set(11, i + 1);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=return_hour=" + calendar.getTimeInMillis());
            com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=3=" + calendar.getTime());
            return calendar.getTimeInMillis();
        }
        int i2 = calendar.get(6);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(5);
        if (i3 == 12 && i4 == 31) {
            calendar.set(1, calendar.get(1) + 1);
            calendar.set(6, 1);
        } else {
            calendar.set(6, i2 + 1);
        }
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=return_day=" + calendar.getTimeInMillis());
        com.ximalaya.ting.android.host.manager.login.e.log("getNextHourTs=4=" + calendar.getTime());
        return calendar.getTimeInMillis();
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

    public void hn(String str) {
        this.bTX = str;
    }

    public void Rw() {
        this.bTX = "";
    }

    public String Rx() {
        if (this.bTX == null) {
            this.bTX = "";
        }
        return this.bTX;
    }
}
