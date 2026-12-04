package com.ximalaya.ting.android.hybridview.a.b;

import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.PresetComponent;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class e extends c<PresetComponent> {
    public e(PresetComponent presetComponent, com.ximalaya.ting.android.hybridview.a.d.a aVar, int i) {
        super(presetComponent, aVar, i);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: ajH, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        String id = ((PresetComponent) this.bNU).getID();
        Component componentKD = com.ximalaya.ting.android.hybridview.a.b.ajv().kD(id);
        if (componentKD != null && componentKD.ajS() && (componentKD.m(this.bNU) || ((PresetComponent) this.bNU).equals(componentKD))) {
            if (this.cGn != null) {
                this.cGn.a(id, true, new l(0));
            }
            return true;
        }
        if (componentKD == null && ((PresetComponent) this.bNU).ajS()) {
            boolean zD = com.ximalaya.ting.android.hybridview.a.b.ajv().d(this.bNU);
            if (this.cGn != null) {
                this.cGn.a(id, zD, new l(0));
            }
            return Boolean.valueOf(zD);
        }
        File fileA = new a(com.ximalaya.ting.android.hybridview.f.aiX(), com.ximalaya.ting.android.hybridview.a.b.ajv()).a((PresetComponent) this.bNU);
        if (fileA != null && fileA.exists()) {
            boolean zD2 = com.ximalaya.ting.android.hybridview.a.b.ajv().d(this.bNU);
            if (this.cGn != null) {
                this.cGn.a(id, zD2, new l(zD2 ? 1 : 2));
            }
            return Boolean.valueOf(zD2);
        }
        if (this.cGn != null) {
            this.cGn.a(id, false, new l(4));
        }
        return false;
    }
}
