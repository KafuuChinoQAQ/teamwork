package com.ximalaya.ting.android.host.manager.d;

import android.app.Activity;
import android.support.v4.app.Fragment;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.ManageFragment;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.play.PlayBarFragment;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b extends CrashReport.CrashHandleCallback {
    @Override // com.tencent.bugly.BuglyStrategy.a
    public synchronized Map<String, String> onCrashHandleStart(int i, String str, String str2, String str3) {
        Map<String, String> mapTW = null;
        try {
            mapTW = TW();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (mapTW != null) {
            return mapTW;
        }
        return super.onCrashHandleStart(i, str, str2, str3);
    }

    private Map<String, String> TW() {
        HashMap map = new HashMap();
        Activity topActivity = BaseApplication.getTopActivity();
        Fragment fragment = null;
        if (topActivity == null) {
            return null;
        }
        map.put("TopActivity", topActivity.getClass().getSimpleName());
        if (!(topActivity instanceof MainActivity)) {
            return map;
        }
        MainActivity mainActivity = (MainActivity) topActivity;
        if (mainActivity.getSupportFragmentManager() == null) {
            return map;
        }
        ManageFragment manageFragmentMo = mainActivity.Mo();
        int i = 0;
        if (manageFragmentMo != null && manageFragmentMo.bsD != null && manageFragmentMo.bsD.size() > 0) {
            if (manageFragmentMo.Je() != null) {
                map.put("TopFragment", manageFragmentMo.Je().getClass().getSimpleName());
            }
            for (ManageFragment.b bVar : manageFragmentMo.bsD) {
                if (bVar != null && bVar.get() != null) {
                    map.put("Fragment__" + i, bVar.get().getClass().getSimpleName());
                    i++;
                }
            }
            return map;
        }
        List<Fragment> fragments = mainActivity.getSupportFragmentManager().getFragments();
        if (fragments == null || fragments.size() == 0) {
            return map;
        }
        for (Fragment fragment2 : fragments) {
            if (!fragment2.isHidden() && !(fragment2 instanceof ManageFragment) && !(fragment2 instanceof PlayBarFragment)) {
                fragment = fragment2;
                break;
            }
        }
        if (fragment == null || fragment.fa() == null) {
            return map;
        }
        map.put("TopFragment", fragment.getClass().getSimpleName());
        for (Fragment fragment3 : fragment.fa().getFragments()) {
            if (!fragment3.isHidden() && fragment3.getUserVisibleHint()) {
                map.put("TopFragment__" + i, fragment3.getClass().getSimpleName());
                i++;
            } else {
                map.put("ChildFragment", fragment3.getClass().getSimpleName());
            }
        }
        return map;
    }
}
