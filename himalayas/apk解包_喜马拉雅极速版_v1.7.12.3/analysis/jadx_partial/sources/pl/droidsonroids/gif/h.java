package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class h extends Handler {
    private final WeakReference<c> dUG;

    public h(c cVar) {
        super(Looper.getMainLooper());
        this.dUG = new WeakReference<>(cVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        c cVar = this.dUG.get();
        if (cVar == null) {
            return;
        }
        if (message.what == -1) {
            cVar.invalidateSelf();
            return;
        }
        Iterator<a> it = cVar.dTG.iterator();
        while (it.hasNext()) {
            it.next().pi(message.what);
        }
    }
}
