package com.ximalaya.ting.android.hybridview.a.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.ximalaya.ting.android.hybridview.a.c {
    private static String TAG = "comp_preset_repo";
    private String cGh = "comps/presetconfig";
    private Context context;

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean av(List<Component> list) {
        return false;
    }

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

    public g(Context context) {
        this.context = context;
    }

    public Component kM(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Component component : ajF()) {
            if (component.getID().equals(str)) {
                return component;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public Component kJ(String str) {
        return kM(str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public List<Component> ajF() throws Throwable {
        InputStream inputStreamOpen;
        Throwable th;
        ArrayList arrayList;
        Exception e;
        int size;
        Component component = null;
        try {
            inputStreamOpen = this.context.getAssets().open(this.cGh);
            try {
                try {
                    List<Component> listKN = com.ximalaya.ting.android.hybridview.a.c.a.kN(com.ximalaya.ting.android.hybridview.component.a.b.o(inputStreamOpen));
                    arrayList = new ArrayList();
                    if (listKN != null) {
                        try {
                            size = listKN.size();
                        } catch (Exception e2) {
                            e = e2;
                            Log.w(TAG, "preset config query failed!", e);
                        }
                    } else {
                        size = 0;
                    }
                    if (size >= 1) {
                        for (int i = 0; i < size; i++) {
                            if ("index".equals(listKN.get(i).getID())) {
                                component = listKN.get(i);
                                break;
                            }
                        }
                        if (component != null) {
                            arrayList.add(component);
                        }
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!"index".equals(listKN.get(i2).getID())) {
                            arrayList.add(listKN.get(i2));
                        }
                    }
                } catch (Exception e3) {
                    arrayList = null;
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
                com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
                throw th;
            }
        } catch (Exception e4) {
            arrayList = null;
            e = e4;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            inputStreamOpen = null;
            th = th3;
        }
        com.ximalaya.ting.android.hybridview.component.a.b.b(inputStreamOpen);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public List<Component> ajD() {
        return ajF();
    }
}
