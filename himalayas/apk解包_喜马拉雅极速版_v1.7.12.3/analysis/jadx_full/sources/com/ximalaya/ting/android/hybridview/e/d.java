package com.ximalaya.ting.android.hybridview.e;

import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.model.JsCmdArgs;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.LinkedList;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends q.a {
    private WeakHashMap<l, LinkedList<a>> cHQ = new WeakHashMap<>();

    protected boolean aki() {
        return true;
    }

    public void a(l lVar, JSONObject jSONObject, a aVar, String str) {
        lVar.a(this);
        LinkedList<a> linkedList = this.cHQ.get(lVar);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.cHQ.put(lVar, linkedList);
        }
        linkedList.add(aVar);
    }

    @Deprecated
    public z b(l lVar, JsCmdArgs jsCmdArgs, String str) {
        return z.ajr();
    }

    @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void b(l lVar) {
        LinkedList<a> linkedListRemove = this.cHQ.remove(lVar);
        if (linkedListRemove == null || linkedListRemove.size() <= 0) {
            return;
        }
        for (a aVar : linkedListRemove) {
            if (aVar != null) {
                aVar.disable();
            }
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
    public void a(l lVar) {
        this.cHQ.remove(lVar);
    }

    public static abstract class a {
        private boolean enable = true;

        protected abstract void c(z zVar);

        protected boolean isEnable() {
            return this.enable;
        }

        protected void disable() {
            this.enable = false;
        }

        public final void b(z zVar) {
            if (isEnable()) {
                c(zVar);
            }
        }
    }
}
