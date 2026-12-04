package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    private static class a {
        private static final c bTk = new c();
    }

    private c() {
    }

    public static c QT() {
        return a.bTk;
    }

    public String cM(Context context) {
        int iCO = cO(context);
        if (iCO < 3600) {
            return (iCO / 60) + "分钟";
        }
        int i = iCO / 3600;
        int i2 = (iCO % 3600) / 60;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("小时");
        if (i2 > 0) {
            sb.append(i2);
            sb.append("分钟");
        }
        return sb.toString();
    }

    public int cN(Context context) {
        return cO(context) / 60;
    }

    public int cO(Context context) {
        return f(context, com.ximalaya.ting.android.host.manager.a.c.getUid());
    }

    private int f(Context context, long j) {
        String strCS = j.Re().cS(context);
        if (TextUtils.isEmpty(strCS)) {
            return 0;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("cm_game_play_time_" + j);
        if (TextUtils.isEmpty(string) || !string.contains("@")) {
            return 0;
        }
        String[] strArrSplit = string.split("@");
        if (strArrSplit.length < 2) {
            return 0;
        }
        if (strCS.equals(strArrSplit[0])) {
            b.log("获取游戏时长:" + strCS + " 获取游戏时长=" + hm(strArrSplit[1]));
            return hm(strArrSplit[1]);
        }
        b.log("日期不一致--清除本地数据");
        com.ximalaya.ting.android.opensdk.util.m.fr(context).jW("cm_game_play_time_" + j);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    public void G(Context context, int i) {
        int iHm;
        String strCS = j.Re().cS(context);
        if (TextUtils.isEmpty(strCS)) {
            return;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("cm_game_play_time_" + com.ximalaya.ting.android.host.manager.a.c.getUid());
        if (TextUtils.isEmpty(string) || !string.contains("@")) {
            iHm = i;
        } else {
            String[] strArrSplit = string.split("@");
            if (strArrSplit.length < 2 || !strCS.equals(strArrSplit[0])) {
                iHm = i;
            } else {
                iHm = hm(strArrSplit[1]) + i;
            }
        }
        b.log("保存时长=日期:" + strCS + " 此次游戏时长=" + i + " 当天游戏时长=" + iHm);
        com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
        StringBuilder sb = new StringBuilder();
        sb.append("cm_game_play_time_");
        sb.append(com.ximalaya.ting.android.host.manager.a.c.getUid());
        mVarFr.av(sb.toString(), strCS + "@" + iHm);
    }

    public void cP(Context context) {
        if (TextUtils.isEmpty(j.Re().cS(context))) {
            return;
        }
        int iF = f(context, 0L);
        b.log("登录合并操作");
        b.log("未登录游戏时长：" + iF);
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            b.log("已登录游戏时长：" + cO(context));
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.opensdk.util.m.fr(context).jW("cm_game_play_time_0");
            G(context, iF);
        }
    }

    private int hm(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
