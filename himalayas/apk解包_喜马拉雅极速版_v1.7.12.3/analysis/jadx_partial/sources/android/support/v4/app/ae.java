package android.support.v4.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ae implements Iterable<Intent> {
    private static final c GB;
    private final ArrayList<Intent> GC = new ArrayList<>();
    private final Context GD;

    public interface a {
        Intent gr();
    }

    static class c {
        c() {
        }
    }

    static class b extends c {
        b() {
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            GB = new b();
        } else {
            GB = new c();
        }
    }

    private ae(Context context) {
        this.GD = context;
    }

    public static ae L(Context context) {
        return new ae(context);
    }

    public ae e(Intent intent) {
        this.GC.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ae k(Activity activity) {
        Intent intentGr = activity instanceof a ? ((a) activity).gr() : null;
        if (intentGr == null) {
            intentGr = u.i(activity);
        }
        if (intentGr != null) {
            ComponentName component = intentGr.getComponent();
            if (component == null) {
                component = intentGr.resolveActivity(this.GD.getPackageManager());
            }
            a(component);
            e(intentGr);
        }
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public ae a(ComponentName componentName) {
        int size = this.GC.size();
        try {
            Intent intentA = u.a(this.GD, componentName);
            while (intentA != null) {
                this.GC.add(size, intentA);
                intentA = u.a(this.GD, intentA.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.GC.iterator();
    }

    public void startActivities() {
        startActivities(null);
    }

    public void startActivities(Bundle bundle) {
        if (this.GC.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.GC;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (android.support.v4.content.a.a(this.GD, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.GD.startActivity(intent);
    }
}
