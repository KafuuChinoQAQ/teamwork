package android.support.v4.app;

import android.app.Service;
import android.content.ComponentName;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class JobIntentService extends Service {
    final ArrayList<Object> EV;
    static final Object vE = new Object();
    static final HashMap<ComponentName, Object> EW = new HashMap<>();
    boolean EU = false;
    boolean mStopped = false;
    boolean vO = false;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.EV = null;
        } else {
            this.EV = new ArrayList<>();
        }
    }
}
