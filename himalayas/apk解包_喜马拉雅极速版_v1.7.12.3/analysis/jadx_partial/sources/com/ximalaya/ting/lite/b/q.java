package com.ximalaya.ting.lite.b;

import android.content.Context;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    public static BaseFragment f(long j, int i) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UE() != null) {
            return com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UE().f(j, i);
        }
        return null;
    }

    public static BaseFragment R(int i, String str) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UE() != null) {
            return com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UE().ap(String.valueOf(i), str);
        }
        return null;
    }

    public static AbstractTrackAdapter d(Context context, List<Track> list, int i) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UF() != null) {
            return com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UF().d(context, list, i);
        }
        return null;
    }

    public static HolderAdapter<Radio> a(Context context, List<Radio> list, BaseFragment baseFragment, boolean z) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UF() != null) {
            return com.ximalaya.ting.android.host.manager.bundleframework.route.a.f.UD().UF().a(context, list, baseFragment, z);
        }
        return null;
    }
}
