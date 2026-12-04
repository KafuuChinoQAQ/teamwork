package com.ximalaya.ting.android.hybridview.a.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class h implements com.ximalaya.ting.android.hybridview.a.c {
    private List<Component> cGi;

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean e(Component component) {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean f(Component component) {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean kE(String str) {
        return false;
    }

    public Component kM(String str) throws b {
        List<Component> listAjF;
        if (TextUtils.isEmpty(str) || (listAjF = ajF()) == null) {
            return null;
        }
        for (Component component : listAjF) {
            if (str.equals(component.getID())) {
                return component;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public Component kJ(String str) {
        try {
            return kM(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Component> ajF() throws b {
        return this.cGi;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public List<Component> ajD() {
        try {
            return ajF();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean av(List<Component> list) {
        this.cGi = list;
        return true;
    }
}
