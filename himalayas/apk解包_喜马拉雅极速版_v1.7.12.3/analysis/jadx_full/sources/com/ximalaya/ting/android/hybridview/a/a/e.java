package com.ximalaya.ting.android.hybridview.a.a;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.DebugComponent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements com.ximalaya.ting.android.hybridview.a.c {
    @Override // com.ximalaya.ting.android.hybridview.a.c
    public List<Component> ajD() {
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean av(List<Component> list) {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean e(Component component) throws d {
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
        DebugComponent debugComponent = new DebugComponent(str, null);
        if (debugComponent.ajS()) {
            return debugComponent;
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public Component kJ(String str) {
        try {
            return kM(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
