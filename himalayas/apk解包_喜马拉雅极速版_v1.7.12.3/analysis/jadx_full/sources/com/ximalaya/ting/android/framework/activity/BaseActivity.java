package com.ximalaya.ting.android.framework.activity;

import android.app.Activity;
import android.os.Bundle;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c;
import com.ximalaya.ting.android.framework.g.u;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class BaseActivity extends Activity {
    private Bundle brw;

    public abstract Object[] Iv();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        u.b(this, Iv());
        super.onCreate(bundle);
        BaseApplication.setTopActivity(this);
        BaseApplication.sInstance.init();
        setContentView(c.i.framework_act_fragment);
        if (bundle == null) {
            this.brw = getIntent().getExtras();
        } else {
            this.brw = bundle;
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Bundle bundle2 = this.brw;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        BaseApplication.setTopActivity(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
    }
}
