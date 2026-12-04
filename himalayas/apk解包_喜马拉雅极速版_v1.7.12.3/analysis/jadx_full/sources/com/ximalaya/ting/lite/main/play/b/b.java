package com.ximalaya.ting.lite.main.play.b;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.support.v4.app.j;
import android.view.View;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.b.f;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.util.a.k;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;
import com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class b implements f {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static List<String> dzT;
    private final Activity aYD;
    private final PlayFragment dwR;
    private c dxV;
    private PlanTerminateFragment dxX;
    private ScheduledExecutorService dxY;
    private long leftTime;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlayFragmentManage.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 84);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 388);
    }

    @Override // com.ximalaya.ting.android.host.b.f
    public void a(Class<?> cls, int i, Object... objArr) {
    }

    public b(PlayFragment playFragment) {
        this.dwR = playFragment;
        this.aYD = playFragment.eY();
    }

    public void a(WeakReference<TextView> weakReference, Advertis advertis) {
        if (this.dwR == null) {
            return;
        }
        nA("PlanTerminateFragment");
        if (this.dxX == null && this.dwR.fa() != null) {
            this.dxX = (PlanTerminateFragment) this.dwR.fa().Z("PlanTerminalFragment");
        }
        if (this.dxX == null) {
            this.dxX = new PlanTerminateFragment();
        }
        if (this.dxX.isAdded()) {
            return;
        }
        this.dxX.setAd(advertis);
        PlanTerminateFragment planTerminateFragment = this.dxX;
        j jVarFa = this.dwR.fa();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, planTerminateFragment, jVarFa, "PlanTerminateFragment");
        try {
            planTerminateFragment.a(jVarFa, "PlanTerminateFragment");
            PluginAgent.aspectOf().afterDFShow(aVarA);
            e(weakReference);
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDFShow(aVarA);
            throw th;
        }
    }

    public void azD() {
        PlanTerminateFragment planTerminateFragment = this.dxX;
        if (planTerminateFragment != null) {
            planTerminateFragment.a((PlanTerminateFragment.a) null);
        }
    }

    public void azE() {
        if (this.dxX == null && this.dwR.fa() != null) {
            this.dxX = (PlanTerminateFragment) this.dwR.fa().Z("PlanTerminalFragment");
        }
        if (this.dxX == null) {
            this.dxX = new PlanTerminateFragment();
        }
        this.dxX.azE();
    }

    public void e(final WeakReference<TextView> weakReference) {
        if (weakReference == null) {
            return;
        }
        if (this.dxX == null && this.dwR.fa() != null) {
            this.dxX = (PlanTerminateFragment) this.dwR.fa().Z("PlanTerminalFragment");
        }
        if (this.dxX == null) {
            this.dxX = new PlanTerminateFragment();
        }
        this.dxX.a(new PlanTerminateFragment.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.1
            @Override // com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.a
            public void gl(boolean z) {
                b.this.a(z, (WeakReference<TextView>) weakReference);
            }

            @Override // com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.a
            public void k(long j, int i) {
                b.this.a(j, i, (WeakReference<TextView>) weakReference);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, int i, WeakReference<TextView> weakReference) {
        if (!m.fr(this.aYD).getBoolean("isOnForPlan", true)) {
            azF();
            if (this.dxV != null) {
                com.ximalaya.ting.android.opensdk.player.a.eS(this.aYD).c(this.dxV);
                this.dxV = null;
                return;
            }
            return;
        }
        if (i == 2) {
            f(weakReference);
        } else if (i == 3) {
            g(weakReference);
        } else if (i == 1) {
            a(j, weakReference);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WeakReference<TextView> weakReference) {
        if (z) {
            azF();
            a(-1L, weakReference);
            if (this.dxV != null) {
                com.ximalaya.ting.android.opensdk.player.a.eS(this.aYD).c(this.dxV);
                this.dxV = null;
            }
        }
    }

    public void b(long j, int i, WeakReference<TextView> weakReference) {
        a(true, weakReference);
        a(j, i, weakReference);
    }

    private void f(final WeakReference<TextView> weakReference) {
        azF();
        if (this.dxV == null) {
            this.dxV = new f.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.2
                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void Kk() {
                    WeakReference weakReference2 = weakReference;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        ((TextView) weakReference.get()).setText("更多功能");
                    }
                    if (b.this.dxV != null) {
                        com.ximalaya.ting.android.opensdk.player.a.eS(b.this.aYD).c(b.this.dxV);
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void a(PlayableModel playableModel, PlayableModel playableModel2) {
                    super.a(playableModel, playableModel2);
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void bK(int i, int i2) {
                    WeakReference weakReference2 = weakReference;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        return;
                    }
                    ((TextView) weakReference.get()).setText(k.n(((i2 * 1.0f) - i) / 1000.0f));
                }
            };
            com.ximalaya.ting.android.opensdk.player.a.eS(this.aYD).b(this.dxV);
        }
    }

    private void a(long j, final WeakReference<TextView> weakReference) {
        if (this.dxV != null) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.aYD).c(this.dxV);
            this.dxV = null;
        }
        this.leftTime = (j * 1000) + System.currentTimeMillis();
        azF();
        ayK();
        this.dxY.scheduleAtFixedRate(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.b.b.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (new Object()) {
                    if (b.this.aYD == null) {
                        return;
                    }
                    b.this.aYD.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.play.b.b.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (b.this.aYD.isFinishing()) {
                                b.this.azF();
                                return;
                            }
                            if (b.this.leftTime - System.currentTimeMillis() <= 0) {
                                if (weakReference != null && weakReference.get() != null) {
                                    ((TextView) weakReference.get()).setText(com.ximalaya.ting.android.a.a.i.main_timing_shut_down);
                                }
                                b.this.azF();
                                return;
                            }
                            if (weakReference == null || weakReference.get() == null) {
                                return;
                            }
                            ((TextView) weakReference.get()).setText(com.ximalaya.ting.android.host.util.a.j.jw(((int) (b.this.leftTime - System.currentTimeMillis())) / 1000));
                        }
                    });
                }
            }
        }, 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    private void ayK() {
        ScheduledExecutorService scheduledExecutorService = this.dxY;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.dxY = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.ximalaya.ting.lite.main.play.b.b.4
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "PlayFragmentManageTimerThread");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void azF() {
        ScheduledExecutorService scheduledExecutorService = this.dxY;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        this.dxY.shutdown();
        try {
            this.dxY.awaitTermination(0L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.dxY.shutdownNow();
    }

    private void g(final WeakReference<TextView> weakReference) {
        if (com.ximalaya.ting.android.host.service.a.clp <= 0) {
            PlanTerminateFragment.ok(m.fr(MainApplication.getMyApplicationContext()).getInt("delay_minutes_index", -1));
        }
        if (this.dxV == null) {
            this.dxV = new f.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.5
                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void a(PlayableModel playableModel, PlayableModel playableModel2) {
                    super.a(playableModel, playableModel2);
                    if (com.ximalaya.ting.android.host.service.a.clo <= 0) {
                        WeakReference weakReference2 = weakReference;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            ((TextView) weakReference.get()).setText("更多功能");
                        }
                        if (b.this.dxV != null) {
                            com.ximalaya.ting.android.opensdk.player.a.eS(b.this.aYD).c(b.this.dxV);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void Kk() {
                    super.Kk();
                    if (com.ximalaya.ting.android.host.service.a.clo <= 0) {
                        WeakReference weakReference2 = weakReference;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            ((TextView) weakReference.get()).setText("更多功能");
                        }
                        if (b.this.dxV != null) {
                            com.ximalaya.ting.android.opensdk.player.a.eS(b.this.aYD).c(b.this.dxV);
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                public void bK(int i, int i2) {
                    int i3;
                    switch (com.ximalaya.ting.android.host.service.a.clo) {
                        case 1:
                            i3 = i2 - i;
                            break;
                        case 2:
                            i3 = (com.ximalaya.ting.android.host.service.a.clp + i2) - i;
                            break;
                        case 3:
                            i3 = ((com.ximalaya.ting.android.host.service.a.clq + com.ximalaya.ting.android.host.service.a.clp) + i2) - i;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    WeakReference weakReference2 = weakReference;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        return;
                    }
                    ((TextView) weakReference.get()).setText(k.n(i3 / 1000));
                }
            };
            com.ximalaya.ting.android.opensdk.player.a.eS(this.aYD).b(this.dxV);
        }
    }

    static {
        ajc$preClinit();
        dzT = new ArrayList();
        dzT.add("PlaylistFragment");
        dzT.add("PlanTerminateFragment");
    }

    private void nA(String str) {
        j jVarEZ;
        if (this.dwR == null) {
            return;
        }
        for (String str2 : dzT) {
            if (!str2.equals(str) && (jVarEZ = this.dwR.eZ()) != null) {
                Fragment fragmentZ = jVarEZ.Z(str2);
                if (fragmentZ instanceof BaseDialogFragment) {
                    BaseDialogFragment baseDialogFragment = (BaseDialogFragment) fragmentZ;
                    if (baseDialogFragment.IZ()) {
                        baseDialogFragment.dismiss();
                    }
                }
            }
        }
    }

    public void b(View view, Advertis advertis) {
        final PlaylistFragment playlistFragmentAyt;
        if (this.dwR.aza() == null) {
            return;
        }
        nA("PlaylistFragment");
        j jVarEZ = this.dwR.eZ();
        if (jVarEZ == null) {
            return;
        }
        Fragment fragmentZ = jVarEZ.Z("PlaylistFragment");
        if (fragmentZ == null) {
            playlistFragmentAyt = PlaylistFragment.ayt();
        } else {
            playlistFragmentAyt = (PlaylistFragment) fragmentZ;
        }
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, playlistFragmentAyt, jVarEZ, "PlaylistFragment");
        try {
            playlistFragmentAyt.a(jVarEZ, "PlaylistFragment");
            PluginAgent.aspectOf().afterDFShow(aVarA);
            playlistFragmentAyt.c(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.6
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                }
            });
            playlistFragmentAyt.setOnFinishListener(new SlideView.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.7
                @Override // com.ximalaya.ting.android.framework.view.SlideView.a
                public boolean IF() {
                    playlistFragmentAyt.a((PlaylistFragment.a) null);
                    return false;
                }
            });
            playlistFragmentAyt.a(new PlaylistFragment.a() { // from class: com.ximalaya.ting.lite.main.play.b.b.8
                @Override // com.ximalaya.ting.lite.main.play.dialog.PlaylistFragment.a
                public void nS(int i) {
                    b.this.dwR.nS(i);
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDFShow(aVarA);
            throw th;
        }
    }

    public c azG() {
        return this.dxV;
    }
}
