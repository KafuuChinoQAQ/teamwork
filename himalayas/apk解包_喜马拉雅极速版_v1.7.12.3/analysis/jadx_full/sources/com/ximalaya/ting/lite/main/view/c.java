package com.ximalaya.ting.lite.main.view;

import android.annotation.TargetApi;
import android.app.Activity;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.util.a.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    @TargetApi(23)
    public static boolean b(final Activity activity, IMainFunctionAction.d dVar, final Map<String, Integer> map, final IMainFunctionAction.b bVar) {
        if (activity == null || activity.isFinishing() || dVar == null || map == null || map.isEmpty()) {
            if (bVar != null) {
                bVar.v(map);
            }
            return false;
        }
        final HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        final HashMap map3 = new HashMap();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            try {
                if (android.support.v4.content.a.o(activity.getBaseContext(), key) != 0) {
                    arrayList.add(key);
                    map3.put(key, entry.getValue());
                    if (!android.support.v4.app.a.a(activity, key)) {
                        map2.put(key, entry.getValue());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (l.c(arrayList)) {
            if (bVar == null) {
                return true;
            }
            bVar.MW();
            return true;
        }
        dVar.a(new IMainFunctionAction.c() { // from class: com.ximalaya.ting.lite.main.view.c.1
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.c
            public void b(Activity activity2, int i, String[] strArr, int[] iArr) {
                if (activity2 != activity || activity2 == null || activity2.isFinishing()) {
                    IMainFunctionAction.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.v(map);
                        return;
                    }
                    return;
                }
                if (i != 123) {
                    return;
                }
                HashSet hashSet = new HashSet();
                if (iArr != null && iArr.length > 0 && strArr != null && strArr.length >= iArr.length) {
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        if (iArr[i2] != 0 && map.containsKey(strArr[i2])) {
                            hashSet.add(map.get(strArr[i2]));
                        }
                        if (iArr[i2] == 0) {
                            map2.remove(strArr[i2]);
                            map3.remove(strArr[i2]);
                        }
                    }
                }
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    hashSet.add(((Map.Entry) it.next()).getValue());
                }
                if (bVar != null) {
                    if (map3.size() > 0) {
                        bVar.v(map3);
                    } else {
                        bVar.MW();
                    }
                }
                c.a(activity2, hashSet);
            }
        });
        try {
            android.support.v4.app.a.b(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final Activity activity, Set<Integer> set) {
        if (l.c(set)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Integer num : set) {
            if (num != null && num.intValue() != 0) {
                sb.append(activity.getResources().getString(num.intValue()));
                sb.append("\r\n");
            }
        }
        if (sb.length() == 0) {
            return;
        }
        sb.append("请在【设置-应用信息页-权限】中重新授权");
        new com.ximalaya.ting.android.framework.view.dialog.a(activity).D(sb.toString()).a("去设置", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.view.c.2
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                try {
                    com.ximalaya.ting.android.host.util.a.c.el(activity);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).Ld();
    }
}
