package com.ximalaya.ting.android.hybridview.component;

import com.ximalaya.ting.android.hybridview.a.b;
import com.ximalaya.ting.android.hybridview.f;

/* JADX INFO: loaded from: classes2.dex */
public class DebugComponent extends Component {
    @Override // com.ximalaya.ting.android.hybridview.component.Component
    public boolean equals(Object obj) {
        return false;
    }

    public DebugComponent(String str, String str2) {
        super(str, str2, null, "debug", 0);
    }

    @Override // com.ximalaya.ting.android.hybridview.component.Component
    protected String ajx() {
        if (f.isDebug()) {
            return b.ajv().ajy();
        }
        return null;
    }
}
