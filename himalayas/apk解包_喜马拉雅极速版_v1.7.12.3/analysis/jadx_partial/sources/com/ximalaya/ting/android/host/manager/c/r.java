package com.ximalaya.ting.android.host.manager.c;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private final Map<String, Stack<com.ximalaya.ting.android.host.model.ad.i>> bXT = new HashMap();

    private static class a {
        private static final r bXU = new r();
    }

    public static r Ti() {
        return a.bXU;
    }

    private String q(String str, int i) {
        return str + i;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(String str, int i, List<com.ximalaya.ting.android.host.model.ad.i> list) {
        if (!TextUtils.isEmpty(str) && !com.ximalaya.ting.android.host.util.a.l.c(list)) {
            Stack<com.ximalaya.ting.android.host.model.ad.i> stack = this.bXT.get(q(str, i));
            if (stack == null) {
                stack = new Stack<>();
            }
            for (com.ximalaya.ting.android.host.model.ad.i iVar : list) {
                iVar.setSaveTime(System.currentTimeMillis());
                iVar.setPositionName(str);
                iVar.setAdType(i);
                stack.push(iVar);
            }
            com.ximalaya.ting.android.xmutil.d.log("CacheAdManager : 缓存的数量是 " + stack.size());
            while (stack.size() > 3) {
                stack.pop();
            }
            this.bXT.put(str + i, stack);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized com.ximalaya.ting.android.host.model.ad.i r(String str, int i) {
        Stack<com.ximalaya.ting.android.host.model.ad.i> stack = this.bXT.get(q(str, i));
        if (stack != null && !stack.empty()) {
            com.ximalaya.ting.android.xmutil.d.log("CacheAdManager : 取缓存 ");
            com.ximalaya.ting.android.host.model.ad.i iVarPop = stack.pop();
            if (iVarPop != null && iVarPop.getThirdAd() != null) {
                if (System.currentTimeMillis() - iVarPop.getSaveTime() <= 2700000) {
                    return iVarPop;
                }
                while (!stack.isEmpty()) {
                    stack.pop();
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
