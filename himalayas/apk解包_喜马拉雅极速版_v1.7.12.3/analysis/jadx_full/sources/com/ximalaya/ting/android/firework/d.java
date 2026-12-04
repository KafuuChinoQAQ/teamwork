package com.ximalaya.ting.android.firework;

import android.app.Dialog;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.a.e;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static boolean isParentFraVisible(Fragment fragment) {
        for (Fragment fragmentFc = fragment.fc(); fragmentFc != null; fragmentFc = fragmentFc.fc()) {
            if (fragmentFc.isHidden() || !fragmentFc.getUserVisibleHint()) {
                return false;
            }
        }
        return true;
    }

    public static String bc(Object obj) {
        View view;
        if (!(obj instanceof Fragment) || (view = ((Fragment) obj).getView()) == null) {
            return null;
        }
        return (String) view.getTag(c.a.firework_page_logic_name);
    }

    public static String bd(Object obj) {
        if (obj == null) {
            return null;
        }
        String strBc = bc(obj);
        if (!TextUtils.isEmpty(strBc)) {
            return obj.getClass().getCanonicalName() + Constants.COLON_SEPARATOR + strBc;
        }
        return obj.getClass().getCanonicalName();
    }

    public static boolean bM(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void a(String str, String str2, Dialog dialog) {
        Window window;
        View decorView;
        if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || str == null || str2 == null) {
            return;
        }
        decorView.setTag(c.a.firework_dialog_in_page_id, str);
        decorView.setTag(c.a.firework_dialog_title, str2);
    }

    public static String eI(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        } catch (NullPointerException e2) {
            e = e2;
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            e.printStackTrace();
            return null;
        }
    }

    public static void b(String str, String str2, long j) {
        if (str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("nativeId", eI(str2));
        map.put("location", str);
        map.put("dialogTitle", str2);
        map.put("closeAt", j + "");
        b.HU().s(map);
    }

    public static int cU(View view) {
        Object tag = view.getTag(e.a.common_key_mark_inflate_layout_name);
        if (tag != null && (tag instanceof Integer)) {
            return ((Integer) tag).intValue();
        }
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        a(linkedList, (ViewGroup) view);
        while (true) {
            View view2 = (View) linkedList.poll();
            if (view2 == null) {
                return 0;
            }
            Object tag2 = view2.getTag(e.a.common_key_mark_inflate_layout_name);
            if (tag2 != null && (tag2 instanceof Integer)) {
                linkedList.clear();
                return ((Integer) tag2).intValue();
            }
            a(linkedList, view2);
        }
    }

    private static void a(Queue<View> queue, View view) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            queue.offer(viewGroup.getChildAt(i));
            i++;
        }
    }
}
