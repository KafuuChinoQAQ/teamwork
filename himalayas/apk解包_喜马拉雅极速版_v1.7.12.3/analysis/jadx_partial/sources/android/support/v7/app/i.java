package android.support.v7.app;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.view.Window;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
class i extends AppCompatDelegateImplV9 {
    private b VA;
    private int Vx;
    private boolean Vy;
    private boolean Vz;

    @Override // android.support.v7.app.AppCompatDelegateImplV9
    View a(View view, String str, Context context, AttributeSet attributeSet) {
        return null;
    }

    i(Context context, Window window, e eVar) {
        super(context, window, eVar);
        this.Vx = -100;
        this.Vz = true;
    }

    @Override // android.support.v7.app.AppCompatDelegateImplV9, android.support.v7.app.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null || this.Vx != -100) {
            return;
        }
        this.Vx = bundle.getInt("appcompat:local_night_mode", -100);
    }

    @Override // android.support.v7.app.g
    Window.Callback a(Window.Callback callback) {
        return new a(callback);
    }

    @Override // android.support.v7.app.g
    public boolean js() {
        return this.Vz;
    }

    @Override // android.support.v7.app.g, android.support.v7.app.f
    public boolean jm() {
        int nightMode = getNightMode();
        int iCL = cL(nightMode);
        boolean zCM = iCL != -1 ? cM(iCL) : false;
        if (nightMode == 0) {
            ju();
            this.VA.setup();
        }
        this.Vy = true;
        return zCM;
    }

    @Override // android.support.v7.app.g, android.support.v7.app.f
    public void onStart() {
        super.onStart();
        jm();
    }

    @Override // android.support.v7.app.AppCompatDelegateImplV9, android.support.v7.app.g, android.support.v7.app.f
    public void onStop() {
        super.onStop();
        b bVar = this.VA;
        if (bVar != null) {
            bVar.jy();
        }
    }

    int cL(int i) {
        if (i == -100) {
            return -1;
        }
        if (i != 0) {
            return i;
        }
        ju();
        return this.VA.jw();
    }

    private int getNightMode() {
        int i = this.Vx;
        return i != -100 ? i : jn();
    }

    @Override // android.support.v7.app.g, android.support.v7.app.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int i = this.Vx;
        if (i != -100) {
            bundle.putInt("appcompat:local_night_mode", i);
        }
    }

    @Override // android.support.v7.app.AppCompatDelegateImplV9, android.support.v7.app.g, android.support.v7.app.f
    public void onDestroy() {
        super.onDestroy();
        b bVar = this.VA;
        if (bVar != null) {
            bVar.jy();
        }
    }

    private boolean cM(int i) {
        Resources resources = this.mContext.getResources();
        Configuration configuration = resources.getConfiguration();
        int i2 = configuration.uiMode & 48;
        int i3 = i == 2 ? 32 : 16;
        if (i2 == i3) {
            return false;
        }
        if (jv()) {
            ((Activity) this.mContext).recreate();
            return true;
        }
        Configuration configuration2 = new Configuration(configuration);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        resources.updateConfiguration(configuration2, displayMetrics);
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        m.b(resources);
        return true;
    }

    private void ju() {
        if (this.VA == null) {
            this.VA = new b(p.R(this.mContext));
        }
    }

    private boolean jv() {
        if (!this.Vy || !(this.mContext instanceof Activity)) {
            return false;
        }
        try {
            return (this.mContext.getPackageManager().getActivityInfo(new ComponentName(this.mContext, this.mContext.getClass()), 0).configChanges & WXMediaMessage.TITLE_LENGTH_LIMIT) == 0;
        } catch (PackageManager.NameNotFoundException e) {
            Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
            return true;
        }
    }

    class a extends g.a {
        a(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (i.this.js()) {
                return a(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        final ActionMode a(ActionMode.Callback callback) {
            android.support.v7.view.f.a aVar = new android.support.v7.view.f.a(i.this.mContext, callback);
            android.support.v7.view.b bVarD = i.this.d(aVar);
            if (bVarD != null) {
                return aVar.d(bVarD);
            }
            return null;
        }
    }

    final class b {
        private p VC;
        private boolean VD;
        private BroadcastReceiver VE;
        private IntentFilter VF;

        b(p pVar) {
            this.VC = pVar;
            this.VD = pVar.jK();
        }

        final int jw() {
            this.VD = this.VC.jK();
            return this.VD ? 2 : 1;
        }

        final void jx() {
            boolean zJK = this.VC.jK();
            if (zJK != this.VD) {
                this.VD = zJK;
                i.this.jm();
            }
        }

        final void setup() {
            jy();
            if (this.VE == null) {
                this.VE = new BroadcastReceiver() { // from class: android.support.v7.app.i.b.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        b.this.jx();
                    }
                };
            }
            if (this.VF == null) {
                this.VF = new IntentFilter();
                this.VF.addAction("android.intent.action.TIME_SET");
                this.VF.addAction("android.intent.action.TIMEZONE_CHANGED");
                this.VF.addAction("android.intent.action.TIME_TICK");
            }
            i.this.mContext.registerReceiver(this.VE, this.VF);
        }

        final void jy() {
            if (this.VE != null) {
                i.this.mContext.unregisterReceiver(this.VE);
                this.VE = null;
            }
        }
    }
}
