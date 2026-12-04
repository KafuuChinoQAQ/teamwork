package com.ximalaya.ting.android.opensdk.b;

import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.h;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static void akO() {
        com.ximalaya.ting.android.xmutil.d.log("encryptStr 1");
        try {
            h.a(com.ximalaya.ting.android.opensdk.httputil.b.akS(), "getLocalUserInfo", null, null);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public static void updateTrackForPlay(Map<String, String> map, c<String> cVar, Track track) {
        com.ximalaya.ting.android.xmutil.d.log("encryptStr 0");
        if (a(map, cVar, track, "updateTrackForPlay")) {
            return;
        }
        cVar.onError(603, "call updateTrackForPlay is not in mainapp or class.forName CommonRequestM error");
    }

    public static <T> boolean a(Map<String, String> map, c<T> cVar, String str) {
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        if (clsAkS == null) {
            return false;
        }
        try {
            h.a(clsAkS, str, new Object[]{map, cVar}, new Class[]{Map.class, c.class});
            com.ximalaya.ting.android.xmutil.d.log("encryptStr 1");
        } catch (Exception e) {
            cVar.onError(603, "func " + str + " invoke fail");
            StringBuilder sb = new StringBuilder();
            sb.append("encryptStr 2");
            sb.append(e);
            com.ximalaya.ting.android.xmutil.d.log(sb.toString());
        }
        return true;
    }

    public static <T> boolean a(Map<String, String> map, c<T> cVar, Track track, String str) {
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        if (clsAkS == null) {
            return false;
        }
        try {
            h.a(clsAkS, str, new Object[]{map, cVar, track}, new Class[]{Map.class, c.class, Track.class});
            com.ximalaya.ting.android.xmutil.d.log("encryptStr 1");
        } catch (Exception e) {
            cVar.onError(603, "func " + str + " invoke fail");
            StringBuilder sb = new StringBuilder();
            sb.append("encryptStr 2");
            sb.append(e);
            com.ximalaya.ting.android.xmutil.d.log(sb.toString());
        }
        return true;
    }

    public static String z(Track track) {
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        Object objA = null;
        if (clsAkS == null) {
            return null;
        }
        try {
            objA = h.a(clsAkS, "getChargeDownloadUrl", new Object[]{new HashMap(), track, true}, new Class[]{Map.class, Track.class, Boolean.TYPE});
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        return (String) objA;
    }

    public static String akP() {
        Object objA;
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        Object objB = null;
        if (clsAkS == null) {
            return null;
        }
        try {
            objA = h.a(clsAkS, "getInstanse", null, null);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            objA = null;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            objA = null;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            objA = null;
        }
        if (objA == null) {
            return null;
        }
        try {
            objB = h.b(objA, "getUserAgent", null, null);
        } catch (IllegalAccessException e4) {
            e4.printStackTrace();
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
        }
        return (String) objB;
    }

    public static Track bb(final long j) {
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        Object objA = null;
        if (clsAkS == null) {
            return null;
        }
        try {
            objA = h.a(clsAkS, "getTrackInfoDetailSync", new Object[]{new HashMap<String, String>() { // from class: com.ximalaya.ting.android.opensdk.b.b.1
                {
                    put("device", "android");
                    put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
                }
            }}, new Class[]{Map.class});
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        return (Track) objA;
    }
}
