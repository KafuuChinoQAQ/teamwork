package com.ximalaya.ting.android.hybridview.e.f;

import android.content.ComponentCallbacks;
import android.net.Uri;
import android.support.v4.app.Fragment;
import com.ximalaya.ting.android.hybridview.o;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static Stack<WeakReference<Fragment>> cIw = new Stack<>();
    private static Stack<String> cIx = new Stack<>();
    private static Map<String, Integer> cIy = new HashMap();

    public static int a(Fragment fragment, Uri uri, String str) {
        if (uri == null || !u(uri)) {
            clear();
            return -2;
        }
        if (cIw.size() > 0 && cIw.peek().get() == fragment) {
            return -4;
        }
        a(str, fragment);
        return 0;
    }

    private static boolean u(Uri uri) {
        return "component.xm".equals(uri.getHost()) || "http".equals(uri.getScheme()) || "https".equals(uri.getScheme());
    }

    public static void clear() {
        if (cIw.empty()) {
            return;
        }
        cIw.clear();
        cIx.clear();
        cIy.clear();
    }

    public static void M(Fragment fragment) {
        if (cIw.size() <= 0 || cIw.peek().get() != fragment) {
            return;
        }
        cIw.pop();
        String strPop = cIx.pop();
        if (cIy.containsKey(strPop)) {
            int iIntValue = cIy.get(strPop).intValue();
            if (iIntValue <= 1) {
                cIy.remove(strPop);
            } else {
                cIy.put(strPop, Integer.valueOf(iIntValue - 1));
            }
        }
    }

    private static void a(String str, Fragment fragment) {
        cIw.push(new WeakReference<>(fragment));
        cIx.push(str);
        cIy.put(str, Integer.valueOf(cIy.containsKey(str) ? 1 + cIy.get(str).intValue() : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int kS(String str) {
        if (str == null) {
            return -10;
        }
        while (kT(str)) {
            String strPeek = cIx.peek();
            int iIntValue = cIy.containsKey(strPeek) ? cIy.get(strPeek).intValue() : 0;
            if (str.equals(strPeek) && iIntValue <= 1) {
                WeakReference<Fragment> weakReferencePeek = cIw.peek();
                if (weakReferencePeek == null || weakReferencePeek.get() == null || !com.ximalaya.ting.android.hybridview.c.L(weakReferencePeek.get())) {
                    cIx.pop();
                    cIw.pop();
                    if (cIy.containsKey(strPeek)) {
                        cIy.remove(strPeek);
                    }
                    return -10;
                }
                if (cIw.size() > 0) {
                    String strPop = cIx.pop();
                    ComponentCallbacks componentCallbacks = (Fragment) cIw.pop().get();
                    if (componentCallbacks instanceof o) {
                        ((o) componentCallbacks).Pv();
                    }
                    if (cIy.containsKey(strPop)) {
                        cIy.remove(strPop);
                    }
                }
                return 0;
            }
            cIx.pop();
            Fragment fragment = cIw.pop().get();
            if (com.ximalaya.ting.android.hybridview.c.L(fragment) && (fragment instanceof o)) {
                ((o) fragment).Pv();
            }
            if (iIntValue == 1) {
                cIy.remove(strPeek);
            } else if (iIntValue > 1) {
                cIy.put(strPeek, Integer.valueOf(iIntValue - 1));
            }
        }
        return -10;
    }

    public static boolean akq() {
        return cIx.size() == 0;
    }

    private static boolean kT(String str) {
        return !cIx.empty() && cIx.search(str) >= 0;
    }
}
