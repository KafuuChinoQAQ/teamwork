package android.support.v4.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class y {
    private static Field Gn;
    private static boolean Go;
    private static final Object Gm = new Object();
    private static final Object Gp = new Object();

    public static SparseArray<Bundle> i(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle b(Notification notification) {
        synchronized (Gm) {
            if (Go) {
                return null;
            }
            try {
                if (Gn == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        Go = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    Gn = declaredField;
                }
                Bundle bundle = (Bundle) Gn.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    Gn.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e("NotificationCompat", "Unable to access notification extras", e);
                Go = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e("NotificationCompat", "Unable to access notification extras", e2);
                Go = true;
                return null;
            }
        }
    }

    public static Bundle a(Notification.Builder builder, w.a aVar) {
        builder.addAction(aVar.getIcon(), aVar.getTitle(), aVar.getActionIntent());
        Bundle bundle = new Bundle(aVar.getExtras());
        if (aVar.gm() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", a(aVar.gm()));
        }
        if (aVar.gn() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", a(aVar.gn()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.getAllowGeneratedReplies());
        return bundle;
    }

    private static Bundle a(ab abVar) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", abVar.getResultKey());
        bundle.putCharSequence("label", abVar.getLabel());
        bundle.putCharSequenceArray("choices", abVar.getChoices());
        bundle.putBoolean("allowFreeFormInput", abVar.getAllowFreeFormInput());
        bundle.putBundle("extras", abVar.getExtras());
        Set<String> allowedDataTypes = abVar.getAllowedDataTypes();
        if (allowedDataTypes != null && !allowedDataTypes.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(allowedDataTypes.size());
            Iterator<String> it = allowedDataTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] a(ab[] abVarArr) {
        if (abVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[abVarArr.length];
        for (int i = 0; i < abVarArr.length; i++) {
            bundleArr[i] = a(abVarArr[i]);
        }
        return bundleArr;
    }
}
