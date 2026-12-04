package com.ximalaya.ting.android.host.util.c;

import android.net.Uri;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.opensdk.httputil.g;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.text.DecimalFormat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static int cpc = 0;
    private static long cpd = 0;
    private static double cpe = 0.0d;
    private static boolean cpf = false;
    private static double cpg = 0.0d;
    private static long cph = 0;
    private static long cpi = 0;
    private static long cpj = 0;
    private static long cpk = 0;
    private static long cpl = 0;
    private static boolean cpm = true;
    private static long cpn;
    private static long cpo;
    private static long cpp;
    private static long startTime;

    public static void b(PlayableModel playableModel) {
        if (d.j(playableModel) > 0) {
            afR();
        }
    }

    public static void c(PlayableModel playableModel) {
        if (d.j(playableModel) > 0) {
            afS();
        }
    }

    public static void d(PlayableModel playableModel) {
        long jL = d.l(playableModel);
        if (jL > 0) {
            aW(jL);
            return;
        }
        long j = d.j(playableModel);
        if (j > 0) {
            aV(j);
            afV();
        }
    }

    public static void e(PlayableModel playableModel) {
        long jL = d.l(playableModel);
        if (jL > 0) {
            aX(jL);
            return;
        }
        long j = d.j(playableModel);
        if (j > 0) {
            a(j, playableModel);
            afT();
            f(playableModel);
            afU();
        }
    }

    private static void aV(long j) {
        cpp = System.currentTimeMillis();
        String str = e.aad().adg() + "/livePersonal/web/" + j + "/played";
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, j + "");
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(com.ximalaya.ting.android.opensdk.httputil.a.m(str, map).aDB(), (g) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void aW(long j) {
        startTime = System.currentTimeMillis();
        String str = e.aad().adg() + "/liveActivity/web/" + j + "/played";
        HashMap map = new HashMap();
        map.put("activityId", j + "");
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(com.ximalaya.ting.android.opensdk.httputil.a.m(str, map).aDB(), (g) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void afR() {
        if (!cpm) {
            cpf = true;
            cpc++;
            cph = System.currentTimeMillis();
            if (cpc == 1) {
                cpd = cph;
                return;
            }
            return;
        }
        cpn = System.currentTimeMillis();
    }

    private static void afS() {
        if (cpf) {
            cpi = System.currentTimeMillis();
            long j = cph;
            if (j != 0) {
                cpe = cpi - j;
                cpg += cpe;
                cpf = false;
            }
        }
        if (cpm) {
            cpo = System.currentTimeMillis();
            cpm = false;
        }
    }

    private static void aX(long j) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = e.aad().adg() + "/liveActivity/web/" + j + "/play";
        HashMap map = new HashMap();
        map.put("activityId", j + "");
        map.put("duration", ((jCurrentTimeMillis - startTime) / 1000) + "");
        map.put("played_secs", jCurrentTimeMillis + "");
        map.put("started_at", startTime + "");
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            str = com.ximalaya.ting.android.host.manager.a.c.getUid() + "";
        } else {
            str = "";
        }
        map.put(Oauth2AccessToken.KEY_UID, str);
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(com.ximalaya.ting.android.opensdk.httputil.a.m(str2, map).aDB(), (g) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        startTime = 0L;
    }

    private static void a(long j, PlayableModel playableModel) {
        String str;
        int playSource = ((Track) playableModel).getPlaySource();
        String str2 = e.aad().adg() + "/livePersonal/web/" + j + "/play";
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, j + "");
        map.put("duration", ((System.currentTimeMillis() - cpp) / 1000) + "");
        map.put("started_at", cpp + "");
        if (playSource == 0) {
            str = "7";
        } else {
            str = "" + playSource;
        }
        map.put("paly_source", str);
        try {
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(com.ximalaya.ting.android.opensdk.httputil.a.m(str2, map).aDB(), (g) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        cpp = 0L;
    }

    private static void afT() {
        cpk = System.currentTimeMillis();
        cpl = (cpk - cpj) / 1000;
    }

    private static void afU() {
        cpc = 0;
        cpd = 0L;
        cpe = 0.0d;
        cpf = false;
        cpg = 0.0d;
        cph = 0L;
        cpi = 0L;
        cpj = 0L;
        cpk = 0L;
        cpl = 0L;
        cpm = true;
        cpn = 0L;
        cpo = 0L;
    }

    private static void f(PlayableModel playableModel) {
        if (cpc == 0 || playableModel == null || !(playableModel instanceof Track)) {
            return;
        }
        Track track = (Track) playableModel;
        com.ximalaya.ting.android.host.xdcs.e eVar = new com.ximalaya.ting.android.host.xdcs.e();
        eVar.setAudio_url(track.getPlayUrl32());
        eVar.setCdnDomain(TextUtils.isEmpty(track.getPlayUrl32()) ? "" : Uri.parse(track.getPlayUrl32()).getHost());
        eVar.setPlay_duration(cpl + "");
        eVar.setPlay_type("live");
        eVar.setRes_id("" + track.getDataId());
        eVar.setBlock_times("" + cpc);
        eVar.setFirst_block_time("" + cpd);
        eVar.setBlock_last(o(cpg / 1000.0d));
        long j = cpn;
        if (j - cpj < 100 && cpo - j > 0) {
            eVar.setBlocked_begin("true");
            eVar.setBlockedtime_begin(o((cpo - cpn) / 1000));
        } else {
            eVar.setBlocked_begin(Bugly.SDK_IS_DEV);
        }
        CommonRequestM.getInstanse().statCollectKdCDN(eVar);
    }

    private static void afV() {
        cpj = System.currentTimeMillis();
        cpm = true;
    }

    private static String o(double d) {
        return d != 0.0d ? new DecimalFormat("0.##").format(d) : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    }
}
