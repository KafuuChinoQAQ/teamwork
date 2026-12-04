package com.ximalaya.ting.android.framework.adapter;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.j;
import android.support.v4.app.n;
import android.view.ViewGroup;
import com.tencent.bugly.crashreport.CrashReport;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends n {
    protected List<a> brF;
    private List<Class> brG;
    private List<SoftReference<Fragment>> brH;

    public c(j jVar, List<a> list) {
        super(jVar);
        this.brF = new ArrayList();
        this.brF = list;
    }

    @Override // android.support.v4.app.n
    public Fragment bi(int i) {
        a aVar = this.brF.get(i);
        if (aVar.brI != null) {
            try {
                Fragment fragmentNewInstance = aVar.brI.newInstance();
                if (aVar.Es != null) {
                    fragmentNewInstance.setArguments(aVar.Es);
                }
                aVar.brJ = new SoftReference<>(fragmentNewInstance);
                return fragmentNewInstance;
            } catch (Exception unused) {
            }
        }
        return new Fragment();
    }

    @Override // android.support.v4.view.o
    public int getCount() {
        return this.brF.size();
    }

    @Override // android.support.v4.view.o
    public CharSequence bT(int i) {
        a aVar = this.brF.get(i);
        return aVar.title != null ? aVar.title : "";
    }

    public Fragment jl(int i) {
        a aVar = this.brF.size() > i ? this.brF.get(i) : null;
        if (aVar == null || aVar.brJ == null) {
            return null;
        }
        return aVar.brJ.get();
    }

    public Fragment v(Class<? extends Fragment> cls) {
        if (this.brF.isEmpty()) {
            return null;
        }
        for (a aVar : this.brF) {
            if (aVar.brI.getName().equals(cls.getName()) && aVar.brJ != null) {
                return aVar.brJ.get();
            }
        }
        return null;
    }

    public static class a {
        public Bundle Es;
        public Class<? extends Fragment> brI;
        public SoftReference<Fragment> brJ;
        public boolean brK = false;
        public String title;

        public a(Class<? extends Fragment> cls, String str, Bundle bundle) {
            this.brI = cls;
            this.title = str;
            this.Es = bundle;
        }
    }

    @Override // android.support.v4.app.n, android.support.v4.view.o
    public void l(ViewGroup viewGroup) throws Exception {
        try {
            super.l(viewGroup);
        } catch (Exception e) {
            e.printStackTrace();
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw e;
            }
            CrashReport.postCatchedException(e);
        }
    }

    @Override // android.support.v4.view.o
    public int at(Object obj) {
        List<SoftReference<Fragment>> list;
        List<Class> list2;
        if (obj != null && (list2 = this.brG) != null && list2.contains(obj.getClass())) {
            this.brG.remove(obj.getClass());
            return -2;
        }
        if (obj != null && (list = this.brH) != null && (obj instanceof Fragment)) {
            Iterator<SoftReference<Fragment>> it = list.iterator();
            while (it.hasNext()) {
                SoftReference<Fragment> next = it.next();
                if (next != null && next.get() != null && next.get() == obj) {
                    it.remove();
                    return -2;
                }
            }
        }
        return super.at(obj);
    }
}
