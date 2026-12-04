package com.ximalaya.ting.android.host.manager.t;

import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.lang.ref.SoftReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private int Cn;
    private SoftReference<BaseFragment> cfA;
    private Map<Integer, com.ximalaya.ting.android.host.manager.t.a> cfB;
    private SoftReference<BaseFragment> cfv;
    private int cfw;
    private SoftReference<MainActivity> cfx;
    private int cfy;
    private boolean cfz;

    private f() {
        this.cfy = -1;
        this.cfz = false;
        this.cfB = new android.support.v4.f.a();
    }

    public static void release() {
        if (a.cfC != null) {
            a.cfC.cfv = null;
            a.cfC.cfw = -1;
            a.cfC.cfA = null;
            a.cfC.em(false);
            if (a.cfC.cfB != null) {
                a.cfC.cfB.clear();
            }
        }
    }

    private static class a {
        private static final f cfC = new f();
    }

    public static f XM() {
        return a.cfC;
    }

    public static int h(FragmentActivity fragmentActivity) {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(fragmentActivity).alh();
        if (playableModelAlh == null) {
            return 3;
        }
        if (playableModelAlh.isWeikeTrack) {
            return playableModelAlh.isWeikeSimplePlay ? 10 : 8;
        }
        if ((playableModelAlh instanceof Track) && ((Track) playableModelAlh).getType() == 4) {
            return 9;
        }
        boolean z = PlayableModel.KIND_RADIO.equals(playableModelAlh.getKind()) && (playableModelAlh instanceof Radio) && ((Radio) playableModelAlh).isActivityLive();
        boolean zEquals = PlayableModel.KIND_LIVE_FLV.equals(playableModelAlh.getKind());
        if (z || zEquals) {
            return 0;
        }
        if (PlayableModel.KIND_SCHEDULE.equals(playableModelAlh.getKind()) || PlayableModel.KIND_RADIO.equals(playableModelAlh.getKind())) {
            return 1;
        }
        return PlayableModel.KIND_KSONG_FLV.equals(playableModelAlh.getKind()) ? 11 : 2;
    }

    public void a(MainActivity mainActivity, int i) {
        this.cfx = new SoftReference<>(mainActivity);
        this.Cn = i;
        this.cfv = null;
        this.cfw = -1;
        this.cfA = null;
        this.cfz = false;
        a(2, new c());
        a(6, new b());
    }

    public void a(int i, com.ximalaya.ting.android.host.manager.t.a aVar) {
        this.cfB.put(Integer.valueOf(i), aVar);
    }

    public void kA(int i) {
        this.cfy = i;
    }

    public void a(boolean z, int i, Bundle bundle) {
        com.ximalaya.ting.android.host.manager.t.a aVar;
        SoftReference<MainActivity> softReference = this.cfx;
        if (softReference == null || softReference.get() == null) {
            return;
        }
        MainActivity mainActivity = this.cfx.get();
        if (h(mainActivity) != 6 && i == 6 && (aVar = this.cfB.get(Integer.valueOf(i))) != null) {
            mainActivity.F(aVar.a(null, bundle));
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity);
        if (aVarES == null) {
            return;
        }
        em(true);
        PlayableModel playableModelAlh = aVarES.alh();
        if (playableModelAlh instanceof Track) {
            bundle.putLong(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, playableModelAlh.getDataId());
        } else if (playableModelAlh instanceof Radio) {
            bundle.putLong(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_ID, playableModelAlh.getDataId());
        }
        SoftReference<BaseFragment> softReference2 = this.cfv;
        BaseFragment baseFragment = softReference2 != null ? softReference2.get() : null;
        if (i == 4) {
            if (baseFragment != null && bundle != null && bundle.getBoolean("back_press")) {
                if (XP()) {
                    a(true, mainActivity, baseFragment);
                    return;
                } else {
                    b(z, mainActivity, baseFragment);
                    return;
                }
            }
            int iH = h(mainActivity);
            if (iH == 3) {
                if (a(baseFragment)) {
                    iH = 8;
                } else {
                    iH = b(baseFragment) ? 10 : -1;
                }
            }
            com.ximalaya.ting.android.host.manager.t.a aVarKB = kB(iH);
            if (aVarKB == null) {
                com.ximalaya.ting.android.xmutil.d.e("PlayerManager", "!!!!!!!! \n playFactory null for type " + iH + " from PlayAbleMode \n " + playableModelAlh);
                return;
            }
            if (baseFragment == null) {
                this.cfv = new SoftReference<>(aVarKB.a(playableModelAlh, bundle));
                BaseFragment baseFragment2 = this.cfv.get();
                if (baseFragment2 != null) {
                    if (bundle != null) {
                        baseFragment2.setArguments(bundle);
                    }
                    b(z, mainActivity, baseFragment2);
                } else {
                    em(false);
                }
            } else if (aVarKB.a(baseFragment, playableModelAlh, bundle)) {
                if (baseFragment.getArguments() != null) {
                    baseFragment.getArguments().putAll(bundle);
                } else {
                    baseFragment.setArguments(bundle);
                }
                if (XP()) {
                    a(true, mainActivity, baseFragment);
                } else {
                    b(z, mainActivity, baseFragment);
                }
            } else {
                this.cfv = new SoftReference<>(aVarKB.a(playableModelAlh, bundle));
                BaseFragment baseFragment3 = this.cfv.get();
                if (baseFragment3 == null) {
                    return;
                } else {
                    b(z, mainActivity, baseFragment3);
                }
            }
            int i2 = this.cfy;
            if (i2 == -1) {
                i2 = iH;
            }
            this.cfw = i2;
        } else {
            com.ximalaya.ting.android.host.manager.t.a aVar2 = this.cfB.get(Integer.valueOf(i));
            if (aVar2 == null) {
                return;
            }
            if (baseFragment != null && this.cfw == i && aVar2.a(baseFragment, playableModelAlh, bundle)) {
                if (XP()) {
                    if (bundle != null) {
                        baseFragment.C(bundle);
                    }
                    a(true, mainActivity, baseFragment);
                } else {
                    if (bundle != null) {
                        baseFragment.setArguments(bundle);
                    }
                    b(z, mainActivity, baseFragment);
                }
            } else {
                this.cfv = new SoftReference<>(aVar2.a(playableModelAlh, bundle));
                BaseFragment baseFragment4 = this.cfv.get();
                if (baseFragment4 == null) {
                    return;
                }
                if (bundle != null) {
                    baseFragment4.setArguments(bundle);
                }
                b(z, mainActivity, baseFragment4);
            }
            this.cfw = i;
        }
        this.cfy = -1;
    }

    private boolean a(BaseFragment baseFragment) {
        boolean z;
        if (baseFragment == null) {
            return false;
        }
        Bundle arguments = baseFragment.getArguments();
        long j = -1;
        if (arguments != null) {
            j = arguments.getLong("key_live_roomid", -1L);
            z = arguments.getBoolean("key_is_weike_simpleplay", false);
        } else {
            z = false;
        }
        return j > 0 && !z;
    }

    private boolean b(BaseFragment baseFragment) {
        boolean z;
        if (baseFragment == null) {
            return false;
        }
        Bundle arguments = baseFragment.getArguments();
        long j = -1;
        if (arguments != null) {
            j = arguments.getLong("key_live_roomid", -1L);
            z = arguments.getBoolean("key_is_weike_simpleplay", false);
        } else {
            z = false;
        }
        return j > 0 && z;
    }

    private com.ximalaya.ting.android.host.manager.t.a kB(int i) {
        int i2 = this.cfy;
        if (i2 != -1) {
            i = i2;
        }
        return this.cfB.get(Integer.valueOf(i));
    }

    public BaseFragment XN() {
        SoftReference<BaseFragment> softReference = this.cfv;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public boolean XO() {
        return this.cfz;
    }

    public void em(boolean z) {
        this.cfz = z;
    }

    public boolean XP() {
        return XN() != null && XN().isAdded();
    }

    private void a(FragmentActivity fragmentActivity, BaseFragment baseFragment, int i, int i2) {
        if (fragmentActivity == null || baseFragment == null || fragmentActivity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !fragmentActivity.isDestroyed()) {
            o oVarFK = fragmentActivity.getSupportFragmentManager().fK();
            if (i != 0 && i2 != 0) {
                oVarFK.g(i, i2, i, i2);
            }
            oVarFK.c(baseFragment);
            oVarFK.commitAllowingStateLoss();
        }
    }

    private void a(FragmentActivity fragmentActivity, BaseFragment baseFragment, int i, int i2, int i3) {
        if (baseFragment == null || baseFragment.IZ() || fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !fragmentActivity.isDestroyed()) {
            SoftReference<BaseFragment> softReference = this.cfA;
            BaseFragment baseFragment2 = softReference != null ? softReference.get() : null;
            if (baseFragment2 != null) {
                baseFragment2.cQ(false);
            }
            baseFragment.cQ(true);
            this.cfA = new SoftReference<>(baseFragment);
            o oVarFK = fragmentActivity.getSupportFragmentManager().fK();
            if (i != 0 && i2 != 0) {
                oVarFK.g(i, i2, i, i2);
            }
            oVarFK.b(i3, baseFragment, "play_fragment_tag");
            oVarFK.commitAllowingStateLoss();
        }
    }

    private void a(boolean z, MainActivity mainActivity, BaseFragment baseFragment) {
        if (z) {
            a(mainActivity, baseFragment, com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out);
        } else {
            a(mainActivity, baseFragment, 0, 0);
        }
    }

    private void b(boolean z, MainActivity mainActivity, BaseFragment baseFragment) {
        if (z) {
            a(mainActivity, baseFragment, com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out, this.Cn);
        } else {
            a(mainActivity, baseFragment, 0, 0, this.Cn);
        }
        if (mainActivity.Mo().Je() != null) {
            mainActivity.Mo().Je().onPause();
        }
    }
}
