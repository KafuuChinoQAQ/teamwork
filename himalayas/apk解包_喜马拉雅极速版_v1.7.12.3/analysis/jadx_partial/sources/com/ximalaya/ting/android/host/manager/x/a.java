package com.ximalaya.ting.android.host.manager.x;

import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.j;
import android.support.v4.app.o;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.opensdk.a.b;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int cjj = com.ximalaya.ting.android.host.a.e.tab_listen_book;
    public static final int cjk = com.ximalaya.ting.android.host.a.e.tab_listen_radio;
    public static final int cjl = com.ximalaya.ting.android.host.a.e.tab_collected_and_download;
    public static final int cjm = com.ximalaya.ting.android.host.a.e.tab_myspace;
    private MainActivity ceR;
    private boolean cjr;
    private boolean cjn = false;
    private boolean cjo = false;
    private boolean cjp = false;
    private boolean cjq = false;
    private Fragment cjs = null;
    private int cjt = -1;
    private int cju = -1;

    public a(MainActivity mainActivity) {
        this.ceR = mainActivity;
    }

    public void h(int i, Object obj) {
        Bundle bundle;
        this.cju = i;
        if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.TY()) {
            return;
        }
        d.i("TabFragmentManagerTAG", "tabfragmentmanager startfragment " + i);
        if (this.ceR.isFinishing()) {
            return;
        }
        if ((Build.VERSION.SDK_INT < 17 || !this.ceR.isDestroyed()) && i != -1) {
            d.logToSd("TabFragmentManagerTAG_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = TabFragmentManager showFragment");
            if (obj != null && (obj instanceof Bundle)) {
                bundle = (Bundle) obj;
            } else {
                bundle = new Bundle();
            }
            boolean z = MainActivity.bDd;
            if (bundle.containsKey("tab_show_replace")) {
                z = bundle.getBoolean("tab_show_replace");
            }
            j supportFragmentManager = this.ceR.getSupportFragmentManager();
            Fragment fragmentZ = supportFragmentManager.Z(String.valueOf(cjj));
            Fragment fragmentZ2 = supportFragmentManager.Z(String.valueOf(cjk));
            Fragment fragmentZ3 = supportFragmentManager.Z(String.valueOf(cjl));
            Fragment fragmentZ4 = supportFragmentManager.Z(String.valueOf(cjm));
            o oVarFK = supportFragmentManager.fK();
            if (z) {
                Yv();
            } else {
                if (fragmentZ != null) {
                    oVarFK.b(fragmentZ);
                }
                if (fragmentZ2 != null) {
                    oVarFK.b(fragmentZ2);
                }
                if (fragmentZ3 != null) {
                    oVarFK.b(fragmentZ3);
                }
                if (fragmentZ4 != null) {
                    oVarFK.b(fragmentZ4);
                }
            }
            this.cjr = true;
            if (i == cjj) {
                if (z) {
                    fragmentZ = kF(i);
                    if (fragmentZ == null) {
                        return;
                    } else {
                        oVarFK.b(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ, String.valueOf(cjj));
                    }
                } else if (fragmentZ == null && !this.cjn) {
                    fragmentZ = kF(i);
                    if (fragmentZ == null) {
                        return;
                    }
                    this.cjn = true;
                    oVarFK.a(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ, String.valueOf(cjj));
                } else if (fragmentZ != null) {
                    oVarFK.c(fragmentZ);
                }
                this.cjs = fragmentZ;
            } else if (i == cjk) {
                if (z) {
                    fragmentZ2 = kF(i);
                    if (fragmentZ2 == null) {
                        return;
                    } else {
                        oVarFK.b(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ2, String.valueOf(cjk));
                    }
                } else if (fragmentZ2 == null && !this.cjo) {
                    fragmentZ2 = kF(i);
                    if (fragmentZ2 == null) {
                        return;
                    }
                    this.cjo = true;
                    oVarFK.a(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ2, String.valueOf(cjk));
                } else if (fragmentZ2 != null) {
                    oVarFK.c(fragmentZ2);
                }
                this.cjs = fragmentZ2;
            } else if (i == cjl) {
                if (z) {
                    fragmentZ3 = kF(i);
                    if (fragmentZ3 == null) {
                        return;
                    } else {
                        oVarFK.b(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ3, String.valueOf(cjl));
                    }
                } else if (fragmentZ3 == null && !this.cjp) {
                    fragmentZ3 = kF(i);
                    if (fragmentZ3 == null) {
                        return;
                    }
                    this.cjp = true;
                    oVarFK.a(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ3, String.valueOf(cjl));
                } else if (fragmentZ3 != null) {
                    oVarFK.c(fragmentZ3);
                }
                this.cjs = fragmentZ3;
            } else if (i == cjm) {
                if (z) {
                    fragmentZ4 = kF(i);
                    if (fragmentZ4 == null) {
                        return;
                    } else {
                        oVarFK.b(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ4, String.valueOf(cjm));
                    }
                } else if (fragmentZ4 == null && !this.cjq) {
                    fragmentZ4 = kF(i);
                    if (fragmentZ4 == null) {
                        return;
                    }
                    this.cjq = true;
                    oVarFK.a(com.ximalaya.ting.android.host.a.e.fragment_container, fragmentZ4, String.valueOf(cjm));
                } else if (fragmentZ4 != null) {
                    oVarFK.c(fragmentZ4);
                }
                this.cjs = fragmentZ4;
            }
            this.cjt = i;
            if (oVarFK != null) {
                oVarFK.commitNowAllowingStateLoss();
            }
        }
    }

    private BaseFragment2 kF(int i) {
        try {
            return i.UU().UE().ko(i);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void kG(int i) {
        Fragment fragment;
        if (b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) {
            return;
        }
        if (!this.cjr) {
            if (i == cjj) {
                return;
            }
            int i2 = cjk;
            if (i == i2) {
                Fragment fragment2 = this.cjs;
                if (fragment2 != null && this.cjt == i2 && (fragment2 instanceof IMainFunctionAction.AbstractListenNoteFragment)) {
                    ((IMainFunctionAction.AbstractListenNoteFragment) fragment2).onRefresh();
                    return;
                }
                return;
            }
            int i3 = cjl;
            if (i == i3 && (fragment = this.cjs) != null && this.cjt == i3 && (fragment instanceof IMainFunctionAction.AbstractFindingFragment)) {
                ((IMainFunctionAction.AbstractFindingFragment) fragment).onRefresh();
                return;
            }
            return;
        }
        this.cjr = false;
    }

    public void Yt() {
        if ((b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) || this.ceR.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !this.ceR.isDestroyed()) {
            Yv();
            j supportFragmentManager = this.ceR.getSupportFragmentManager();
            o oVarFK = supportFragmentManager.fK();
            BaseFragment baseFragment = (BaseFragment) supportFragmentManager.Z(String.valueOf(cjj));
            if (baseFragment != null && baseFragment != this.cjs) {
                oVarFK.a(baseFragment);
            }
            BaseFragment baseFragment2 = (BaseFragment) supportFragmentManager.Z(String.valueOf(cjk));
            if (baseFragment2 != null && baseFragment2 != this.cjs) {
                oVarFK.a(baseFragment2);
            }
            BaseFragment baseFragment3 = (BaseFragment) supportFragmentManager.Z(String.valueOf(cjl));
            if (baseFragment3 != null && baseFragment3 != this.cjs) {
                oVarFK.a(baseFragment3);
            }
            BaseFragment baseFragment4 = (BaseFragment) supportFragmentManager.Z(String.valueOf(cjm));
            if (baseFragment4 != null && baseFragment4 != this.cjs) {
                oVarFK.a(baseFragment4);
            }
            oVarFK.commitNowAllowingStateLoss();
        }
    }

    public Fragment Yu() {
        if (b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) {
            return null;
        }
        return this.cjs;
    }

    public int getCurrentTab() {
        if (b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) {
            return -1;
        }
        return this.cjt;
    }

    public int kH(int i) {
        if (i == cjj) {
            return 0;
        }
        if (i == cjk) {
            return 1;
        }
        if (i == cjl) {
            return 2;
        }
        return i == cjm ? 3 : 0;
    }

    private void Yv() {
        if (b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) {
            return;
        }
        this.cjn = false;
        this.cjo = false;
        this.cjp = false;
        this.cjq = false;
    }
}
