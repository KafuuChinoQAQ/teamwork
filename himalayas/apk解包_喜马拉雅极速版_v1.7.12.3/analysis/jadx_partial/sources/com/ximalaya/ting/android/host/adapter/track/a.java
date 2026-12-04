package com.ximalaya.ting.android.host.adapter.track;

import android.content.Context;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    @Deprecated
    public static <T extends AbstractTrackAdapter> T a(Context context, Class<T> cls, List<Track> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Track> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        try {
            return cls.getConstructor(Context.class, List.class).newInstance(context, arrayList);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            CrashReport.postCatchedException(e);
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            CrashReport.postCatchedException(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            CrashReport.postCatchedException(e3);
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            CrashReport.postCatchedException(e4);
            return null;
        }
    }
}
