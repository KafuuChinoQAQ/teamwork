package com.ximalaya.ting.android.host.xdcs.a;

import android.net.Uri;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.util.b.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static List<String> URL_PLAY_MATCH_LIST = new ArrayList<String>() { // from class: com.ximalaya.ting.android.host.xdcs.a.c.1
        {
            add(c.subUrlCore(e.aad().adR()));
            add(c.subUrlCore(e.aad().adS()));
            add(c.subUrlCore(e.aad().adT()));
            add(c.subUrlCore(e.aad().adU()));
            add(c.subUrlCore(e.aad().aef()));
            add(c.subUrlCore(e.aad().aeg()));
            add(c.subUrlCore(e.aad().adX()));
            add(c.subUrlCore(e.aad().adY()));
            add(c.subUrlCore(e.aad().adZ()));
            add(c.subUrlCore(e.aad().aea()));
            add(c.subUrlCore(e.aad().aeb()));
            add(c.subUrlCore(e.aad().aec()));
        }
    };
    public static List<String> URL_AD_MATCH_LIST = new ArrayList<String>() { // from class: com.ximalaya.ting.android.host.xdcs.a.c.2
        {
            add(c.subUrlCore(e.aad().acG()));
            add(c.subUrlCore(e.aad().acH()));
            add(c.subUrlCore(e.aad().acR()));
            add(c.subUrlCore(e.aad().ads()));
        }
    };
    private static List<String> pluginInterface = new ArrayList<String>() { // from class: com.ximalaya.ting.android.host.xdcs.a.c.3
        {
            add("dog-portal/checkOld2/all/");
            add("dog-portal/checkOld/plugin/");
            add("dog-portal/checkOld/pluginJar/");
            add("nuwa-portal/check/plugin/");
            add("nuwa-portal/check/pluginJar/");
            add("nuwa-portal/collect/");
        }
    };

    public static String subUrlCore(String str) {
        return str.substring(str.indexOf("/", 7), str.length());
    }

    public static int isUrlMatchType(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Iterator<String> it = URL_PLAY_MATCH_LIST.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return 1;
            }
        }
        Iterator<String> it2 = URL_AD_MATCH_LIST.iterator();
        while (it2.hasNext()) {
            if (str.contains(it2.next())) {
                return 2;
            }
        }
        Iterator<String> it3 = pluginInterface.iterator();
        while (it3.hasNext()) {
            if (str.contains(it3.next())) {
                return 7;
            }
        }
        return "xdcs-collector.ximalaya.com".equals(Uri.parse(str).getHost()) ? 3 : -1;
    }
}
