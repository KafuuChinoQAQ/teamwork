package com.ximalaya.ting.android.opensdk.httputil;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static Config cKo;

    public static HttpURLConnection a(String str, Config config, String str2, com.ximalaya.ting.android.routeservice.service.b.a.b bVar) throws IOException {
        return com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(config, str, str2, bVar);
    }

    public static void statDownLoadCDN(com.ximalaya.ting.android.player.a.a aVar) {
        try {
            Class clsAkS = b.akS();
            if (clsAkS == null) {
                return;
            }
            clsAkS.getDeclaredMethod("statDownLoadCDN", com.ximalaya.ting.android.player.a.a.class).invoke(clsAkS, aVar);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }
}
