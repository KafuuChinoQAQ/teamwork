package com.ximalaya.ting.lite.main.setting.dialog;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.j;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.g;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment;
import com.ximalaya.ting.lite.main.setting.adapter.PlanTerminateAdapter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class PlanTerminateFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static boolean bBQ;
    private ListView TK;
    private View brW;
    private m cQp;
    private TextView dCB;
    private a dCC;
    private Advertis dCD;
    private boolean dCE;
    private PlanTerminateAdapter dCx;
    private int dCy;
    private ImageView dow;
    private List<com.ximalaya.ting.android.host.data.model.f.a> dpZ;
    private View dxA;
    private com.ximalaya.ting.android.opensdk.player.service.c dxV;
    private ScheduledExecutorService dxY;
    private ImageView dxx;
    private boolean dCz = false;
    private boolean dCA = false;

    public interface a {
        void gl(boolean z);

        void k(long j, int i);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PlanTerminateFragment.java", PlanTerminateFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_9);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    public static void dt(Context context) {
        com.ximalaya.ting.android.host.service.a.clo = 0;
        com.ximalaya.ting.android.host.service.a.clq = 0;
        com.ximalaya.ting.android.host.service.a.clp = 0;
        m mVarFr = m.fr(context);
        if (mVarFr != null) {
            mVarFr.j("isOnForPlan", false);
            mVarFr.m("delay_minutes_index", -1);
            mVarFr.j("plan_play_stop_time", 0L);
        }
    }

    public void a(a aVar) {
        this.dCC = aVar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        this.bGy = 38516;
        Ak();
        super.onResume();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        KK();
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(true);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        getDialog().setCanceledOnTouchOutside(true);
        Window window = getDialog().getWindow();
        if (window == null) {
            return null;
        }
        int i = com.ximalaya.ting.android.a.a.h.main_fra_terminate;
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        this.brW = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        window.setBackgroundDrawable(new ColorDrawable(0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
        this.dxA = this.brW.findViewById(com.ximalaya.ting.android.a.a.f.main_root_view);
        window.setGravity(80);
        window.setWindowAnimations(com.ximalaya.ting.android.a.a.j.host_dialog_push_in_out);
        return this.brW;
    }

    static final View a(PlanTerminateFragment planTerminateFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LH();
        loadData();
    }

    public void azE() {
        this.dpZ = new ArrayList();
        this.cQp = m.fr(BaseApplication.getMyApplicationContext());
        this.dCy = this.cQp.getInt("delay_minutes_index", -1);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext());
        PlayableModel playableModelAlh = aVarES.alh();
        f.a aVarAlm = aVarES.alm();
        if (playableModelAlh != null && !"track".equals(playableModelAlh.getKind()) && !PlayableModel.KIND_TTS.equals(playableModelAlh.getKind())) {
            this.dCz = true;
            if (this.dCy == 1) {
                this.dCy = -1;
            }
        }
        if (playableModelAlh != null && PlayableModel.KIND_TTS.equals(playableModelAlh.getKind())) {
            this.dCA = true;
            int i = this.dCy;
            if (i == 2 || i == 3) {
                this.dCy = -1;
            }
        }
        this.dCE = aVarAlm == f.a.PLAY_MODEL_RANDOM;
        boolean z = this.cQp.contains("isOnForPlan") ? this.cQp.getBoolean("isOnForPlan", false) : false;
        String[] stringArray = BaseApplication.getTopActivity().getResources().getStringArray(com.ximalaya.ting.android.a.a.b.host_sleep_delay_list_set_off);
        String[] stringArray2 = BaseApplication.getTopActivity().getResources().getStringArray(com.ximalaya.ting.android.a.a.b.host_sleep_delay_list_set_off_value);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            com.ximalaya.ting.android.host.data.model.f.a aVar = new com.ximalaya.ting.android.host.data.model.f.a();
            if (i2 == 0 && this.dCy != -1) {
                aVar.setSwitchOn(z);
            }
            aVar.setName(stringArray[i2]);
            aVar.setIndexSelected(Integer.parseInt(stringArray2[i2]));
            aVar.setSelected(this.dCy == aVar.getIndexSelected());
            this.dpZ.add(aVar);
        }
        if (this.dCz) {
            this.dpZ.remove(1);
            this.dpZ.remove(1);
            this.dpZ.remove(1);
        } else if (this.dCA || this.dCE) {
            this.dpZ.remove(2);
            this.dpZ.remove(2);
        }
        bBQ = false;
        if (this.dpZ != null) {
            int i3 = this.dCy;
            if (i3 >= 1) {
                if (i3 == 1) {
                    a aVar2 = this.dCC;
                    if (aVar2 != null) {
                        aVar2.gl(true);
                        this.dCC.k(-1L, 2);
                    }
                } else if (i3 == 2 || i3 == 3) {
                    a aVar3 = this.dCC;
                    if (aVar3 != null) {
                        aVar3.gl(true);
                        this.dCC.k(-1L, 3);
                    }
                } else {
                    a aVar4 = this.dCC;
                    if (aVar4 != null) {
                        aVar4.gl(true);
                        this.dCC.k(-1L, 1);
                    }
                }
                ayH();
                oi(this.dCy);
                oj(ok(this.dCy));
                return;
            }
            a aVar5 = this.dCC;
            if (aVar5 != null) {
                aVar5.gl(true);
                this.dCC.k(-1L, 1);
            }
            ayH();
            oi(-1);
        }
    }

    protected void LH() {
        this.dxx = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_rl_top_ad);
        this.dow = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_ad_tag);
        setAd(this.dCD);
        this.TK = (ListView) getDialog().findViewById(com.ximalaya.ting.android.a.a.f.main_list_view);
        this.TK.setSelector(com.ximalaya.ting.android.a.a.e.host_item_selector_2);
        this.dCB = (TextView) getDialog().findViewById(com.ximalaya.ting.android.a.a.f.main_dismiss);
        this.brW.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(this.brW, "");
        this.dCB.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(this.dCB, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlanTerminateFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$1", "android.view.View", "v", "", "void"), 267);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            PlanTerminateFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.lite.main.setting.dialog.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlanTerminateFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$2", "android.view.View", "v", "", "void"), 275);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            PlanTerminateFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public final void oi(int i) {
        if (this.dpZ != null) {
            if (i >= 1 || i == -2) {
                for (int i2 = 0; i2 < this.dpZ.size(); i2++) {
                    com.ximalaya.ting.android.host.data.model.f.a aVar = this.dpZ.get(i2);
                    aVar.setSwitchOn(false);
                    aVar.isSelected = aVar.getIndexSelected() == i;
                }
                this.dCy = i;
                this.cQp.j("isOnForPlan", true);
                this.cQp.m("delay_minutes_index", this.dCy);
                return;
            }
            for (int i3 = 0; i3 < this.dpZ.size(); i3++) {
                com.ximalaya.ting.android.host.data.model.f.a aVar2 = this.dpZ.get(i3);
                aVar2.setSwitchOn(false);
                aVar2.isSelected = false;
                aVar2.timeLeft = 0L;
            }
            this.cQp.j("isOnForPlan", false);
            this.cQp.m("delay_minutes_index", -1);
            this.dCy = -1;
        }
    }

    private void Ak() {
        KK();
        int i = this.dCy;
        if (i == 1) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(getContext());
            if (aVarES != null) {
                a aVar = this.dCC;
                if (aVar != null) {
                    aVar.gl(true);
                    this.dCC.k(-1L, 2);
                }
                bU((aVarES.getDuration() - aVarES.alj()) / 1000);
                if (this.dxV == null) {
                    this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.3
                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void bK(int i2, int i3) {
                            PlanTerminateFragment.this.bU((i3 - i2) / 1000);
                        }

                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void Kk() {
                            super.Kk();
                            if (PlanTerminateFragment.this.dCy == 1) {
                                PlanTerminateFragment.this.ayH();
                            }
                        }
                    };
                }
                aVarES.b(this.dxV);
                return;
            }
            return;
        }
        if (!this.dCE && (i == 2 || i == 3)) {
            a aVar2 = this.dCC;
            if (aVar2 != null) {
                aVar2.gl(true);
                this.dCC.k(getTimeLeft(), 3);
            }
            com.ximalaya.ting.android.opensdk.player.a aVarES2 = com.ximalaya.ting.android.opensdk.player.a.eS(getContext());
            if (aVarES2 != null) {
                if (this.dxV == null) {
                    this.dxV = new com.ximalaya.ting.android.host.b.f.a() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.4
                        @Override // com.ximalaya.ting.android.host.b.f.a, com.ximalaya.ting.android.opensdk.player.service.c
                        public void bK(int i2, int i3) {
                            switch (com.ximalaya.ting.android.host.service.a.clo) {
                                case 1:
                                    PlanTerminateFragment.this.bU((i3 - i2) / 1000);
                                    break;
                                case 2:
                                    PlanTerminateFragment.this.bU(((com.ximalaya.ting.android.host.service.a.clp + i3) - i2) / 1000);
                                    break;
                                case 3:
                                    PlanTerminateFragment.this.bU((((com.ximalaya.ting.android.host.service.a.clq + com.ximalaya.ting.android.host.service.a.clp) + i3) - i2) / 1000);
                                    break;
                            }
                        }
                    };
                }
                aVarES2.b(this.dxV);
                return;
            }
            return;
        }
        a aVar3 = this.dCC;
        if (aVar3 != null) {
            aVar3.gl(true);
            this.dCC.k(getTimeLeft(), 1);
        }
        ayK();
        this.dxY.scheduleAtFixedRate(new Runnable() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.5
            @Override // java.lang.Runnable
            public void run() {
                PlanTerminateFragment planTerminateFragment = PlanTerminateFragment.this;
                FragmentActivity fragmentActivityEY = planTerminateFragment != null ? planTerminateFragment.eY() : null;
                if (fragmentActivityEY != null && fragmentActivityEY.isFinishing()) {
                    PlanTerminateFragment.this.KK();
                    return;
                }
                try {
                    long timeLeft = PlanTerminateFragment.this.getTimeLeft();
                    if (timeLeft <= 0) {
                        PlanTerminateFragment.this.oi(-1);
                    }
                    if (PlanTerminateFragment.this.bU(timeLeft)) {
                        return;
                    }
                    PlanTerminateFragment.this.aAx();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    private void ayK() {
        ScheduledExecutorService scheduledExecutorService = this.dxY;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.dxY = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.6
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "PlanTerminateFragmentTimerThread");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KK() {
        aAx();
        com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).c(this.dxV);
        this.dxV = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void aAx() {
        if (this.dxY != null && !this.dxY.isShutdown()) {
            this.dxY.shutdown();
            try {
                this.dxY.awaitTermination(0L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.dxY.shutdownNow();
        }
    }

    public long getTimeLeft() {
        m mVar = this.cQp;
        long j = mVar != null ? mVar.getLong("plan_play_stop_time") : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.ximalaya.ting.android.xmutil.d.e("dl_alarm", "getTimeLeft:" + x.ax(j) + ", now is " + x.ax(jCurrentTimeMillis));
        m mVar2 = this.cQp;
        if (mVar2 == null || !mVar2.contains("plan_play_stop_time") || j <= jCurrentTimeMillis) {
            return 0L;
        }
        return (j - jCurrentTimeMillis) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bU(long j) {
        List<com.ximalaya.ting.android.host.data.model.f.a> list = this.dpZ;
        if (list == null || list.size() <= 0 || this.dCx == null) {
            return false;
        }
        if (j <= 0 && this.dCy != 1) {
            ayH();
        }
        this.dpZ.get(0).timeLeft = j;
        boolean z = this.dpZ.get(0).timeLeft > 0;
        FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY != null) {
            fragmentActivityEY.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    if (PlanTerminateFragment.this.dCx != null) {
                        PlanTerminateFragment.this.dCx.notifyDataSetChanged();
                    }
                }
            });
        }
        return z;
    }

    @SuppressLint({"NewApi"})
    public final void oj(int i) {
        int i2;
        if (i > 0 || this.dCy == 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.add(13, i);
            this.cQp.j("plan_play_stop_time", calendar.getTimeInMillis() + 2000);
            if (this.dCE || !((i2 = this.dCy) == 2 || i2 == 3)) {
                com.ximalaya.ting.android.opensdk.player.a.eS(getContext()).bd(this.dCy == 1 ? -1L : calendar.getTimeInMillis());
            }
            Ak();
        }
    }

    public final void ayH() {
        KK();
        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).bd(0L);
        dt(BaseApplication.getMyApplicationContext());
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x0170  */
    public static int ok(int i) {
        int duration;
        int i2;
        int duration2;
        if (i == -1) {
            return 0;
        }
        if (i == -2) {
            return aAy() * 60;
        }
        if (i == 10) {
            return 600;
        }
        if (i == 20) {
            return 1200;
        }
        if (i == 30) {
            return 1800;
        }
        if (i == 60) {
            return 3600;
        }
        if (i == 90) {
            return 5400;
        }
        switch (i) {
            case 1:
                int duration3 = com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).getDuration() - com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext()).alj();
                if (duration3 > 0) {
                    return duration3 / 1000;
                }
                return 0;
            case 2:
                com.ximalaya.ting.android.host.service.a.clo = 2;
                com.ximalaya.ting.android.host.service.a.clq = 0;
                com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext());
                f.a aVarAlm = aVarES.alm();
                int iAlj = aVarES.alj();
                int duration4 = aVarES.getDuration();
                int currentIndex = aVarES.getCurrentIndex();
                int iAlp = aVarES.alp();
                if (aVarAlm == f.a.PLAY_MODEL_SINGLE_LOOP) {
                    duration = (duration4 * 2) - iAlj;
                    com.ximalaya.ting.android.host.service.a.clp = duration4;
                } else if (aVarAlm == f.a.PLAY_MODEL_LIST_LOOP) {
                    int i3 = currentIndex + 1;
                    if (i3 >= iAlp) {
                        i3 = 0;
                    }
                    Track trackMe = aVarES.me(i3);
                    if (trackMe != null) {
                        com.ximalaya.ting.android.host.service.a.clp = trackMe.getDuration() * 1000;
                        duration = ((trackMe.getDuration() * 1000) + duration4) - iAlj;
                    } else {
                        duration = 0;
                    }
                } else if (aVarAlm != f.a.PLAY_MODEL_LIST) {
                    duration = 0;
                } else {
                    int i4 = currentIndex + 1;
                    i2 = i4 < iAlp ? i4 : -1;
                    Track trackMe2 = aVarES.me(i2);
                    if (i2 > 0 && trackMe2 != null) {
                        com.ximalaya.ting.android.host.service.a.clp = trackMe2.getDuration() * 1000;
                        duration = ((trackMe2.getDuration() * 1000) + duration4) - iAlj;
                    } else if (i2 < 0) {
                        com.ximalaya.ting.android.host.service.a.clp = 0;
                        duration = duration4 - iAlj;
                        com.ximalaya.ting.android.host.service.a.clo = 1;
                    } else {
                        duration = 0;
                    }
                }
                if (duration > 0) {
                    return duration / 1000;
                }
                return 0;
            case 3:
                com.ximalaya.ting.android.host.service.a.clo = 3;
                com.ximalaya.ting.android.opensdk.player.a aVarES2 = com.ximalaya.ting.android.opensdk.player.a.eS(MainApplication.getMyApplicationContext());
                f.a aVarAlm2 = aVarES2.alm();
                int iAlj2 = aVarES2.alj();
                int duration5 = aVarES2.getDuration();
                int currentIndex2 = aVarES2.getCurrentIndex();
                int iAlp2 = aVarES2.alp();
                if (aVarAlm2 == f.a.PLAY_MODEL_SINGLE_LOOP) {
                    duration2 = (duration5 * 3) - iAlj2;
                    com.ximalaya.ting.android.host.service.a.clp = duration5;
                    com.ximalaya.ting.android.host.service.a.clq = duration5;
                } else if (aVarAlm2 == f.a.PLAY_MODEL_LIST_LOOP) {
                    int i5 = currentIndex2 + 1;
                    if (i5 >= iAlp2) {
                        i5 = 0;
                    }
                    Track trackMe3 = aVarES2.me(i5);
                    if (trackMe3 != null) {
                        com.ximalaya.ting.android.host.service.a.clp = trackMe3.getDuration() * 1000;
                        int i6 = i5 + 1;
                        if (i6 >= iAlp2) {
                            i6 = 0;
                        }
                        Track trackMe4 = aVarES2.me(i6);
                        if (trackMe4 != null) {
                            com.ximalaya.ting.android.host.service.a.clq = trackMe4.getDuration() * 1000;
                            duration2 = (((trackMe4.getDuration() * 1000) + (trackMe3.getDuration() * 1000)) + duration5) - iAlj2;
                        } else {
                            duration2 = 0;
                        }
                    } else {
                        duration2 = 0;
                    }
                } else if (aVarAlm2 != f.a.PLAY_MODEL_LIST) {
                    duration2 = 0;
                } else {
                    int i7 = currentIndex2 + 1;
                    if (i7 >= iAlp2) {
                        i7 = -1;
                    }
                    Track trackMe5 = aVarES2.me(i7);
                    if (i7 > 0 && trackMe5 != null) {
                        com.ximalaya.ting.android.host.service.a.clp = trackMe5.getDuration() * 1000;
                        int i8 = 1 + i7;
                        i2 = i8 < iAlp2 ? i8 : -1;
                        Track trackMe6 = aVarES2.me(i2);
                        if (i2 > 0 && trackMe6 != null) {
                            com.ximalaya.ting.android.host.service.a.clq = trackMe6.getDuration() * 1000;
                            duration2 = (((trackMe6.getDuration() * 1000) + (trackMe5.getDuration() * 1000)) + duration5) - iAlj2;
                        } else if (i2 < 0) {
                            duration2 = ((trackMe5.getDuration() * 1000) + duration5) - iAlj2;
                            com.ximalaya.ting.android.host.service.a.clo = 2;
                            com.ximalaya.ting.android.host.service.a.clq = 0;
                        } else {
                            duration2 = 0;
                        }
                    } else if (i7 < 0) {
                        com.ximalaya.ting.android.host.service.a.clp = 0;
                        com.ximalaya.ting.android.host.service.a.clq = 0;
                        duration2 = duration5 - iAlj2;
                        com.ximalaya.ting.android.host.service.a.clo = 1;
                    } else {
                        duration2 = 0;
                    }
                }
                if (duration2 > 0) {
                    return duration2 / 1000;
                }
                return 0;
            default:
                return 5400;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int aAy() {
        return g.St().getInt("custom_time_off");
    }

    protected void loadData() {
        this.dpZ = new ArrayList();
        this.cQp = m.fr(eY());
        this.dCy = this.cQp.getInt("delay_minutes_index", -1);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(eY());
        PlayableModel playableModelAlh = aVarES.alh();
        f.a aVarAlm = aVarES.alm();
        if (playableModelAlh != null && !"track".equals(playableModelAlh.getKind()) && !PlayableModel.KIND_TTS.equals(playableModelAlh.getKind())) {
            this.dCz = true;
            if (this.dCy == 1) {
                this.dCy = -1;
            }
        }
        if (playableModelAlh != null && PlayableModel.KIND_TTS.equals(playableModelAlh.getKind())) {
            this.dCA = true;
            int i = this.dCy;
            if (i == 2 || i == 3) {
                this.dCy = -1;
            }
        }
        this.dCE = aVarAlm == f.a.PLAY_MODEL_RANDOM;
        boolean z = this.cQp.contains("isOnForPlan") ? this.cQp.getBoolean("isOnForPlan", false) : false;
        String[] stringArray = Ja().getStringArray(com.ximalaya.ting.android.a.a.b.host_sleep_delay_list_set_off);
        String[] stringArray2 = Ja().getStringArray(com.ximalaya.ting.android.a.a.b.host_sleep_delay_list_set_off_value);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            com.ximalaya.ting.android.host.data.model.f.a aVar = new com.ximalaya.ting.android.host.data.model.f.a();
            if (i2 == 0 && this.dCy != -1) {
                aVar.setSwitchOn(z);
            }
            aVar.setName(stringArray[i2]);
            aVar.setIndexSelected(Integer.parseInt(stringArray2[i2]));
            aVar.setSelected(this.dCy == aVar.getIndexSelected());
            this.dpZ.add(aVar);
        }
        if (this.dCz) {
            this.dpZ.remove(1);
            this.dpZ.remove(1);
            this.dpZ.remove(1);
        } else if (this.dCA || this.dCE) {
            this.dpZ.remove(2);
            this.dpZ.remove(2);
        }
        this.TK.setChoiceMode(1);
        this.dCx = new PlanTerminateAdapter(this, this.dpZ);
        this.TK.setAdapter((ListAdapter) this.dCx);
        this.dCx.notifyDataSetChanged();
        this.TK.setOnItemClickListener(new AnonymousClass8());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$8, reason: invalid class name */
    class AnonymousClass8 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("PlanTerminateFragment.java", AnonymousClass8.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.CustomTimeOffDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 794);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$8", "android.widget.AdapterView:android.view.View:int:long", "arg0:view:position:arg3", "", "void"), 727);
        }

        AnonymousClass8() {
        }

        static final void a(AnonymousClass8 anonymousClass8, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            boolean unused = PlanTerminateFragment.bBQ = false;
            if (PlanTerminateFragment.this.dpZ != null) {
                final com.ximalaya.ting.android.host.data.model.f.a aVarOh = PlanTerminateFragment.this.dCx.getItem(i);
                long dataId = 0;
                if (PlanTerminateFragment.this.getContext() != null && com.ximalaya.ting.android.opensdk.player.a.eS(PlanTerminateFragment.this.getContext()) != null && com.ximalaya.ting.android.opensdk.player.a.eS(PlanTerminateFragment.this.getContext()).alh() != null) {
                    dataId = com.ximalaya.ting.android.opensdk.player.a.eS(PlanTerminateFragment.this.getContext()).alh().getDataId();
                }
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("track").setSrcPageId(dataId).setSrcModule("播放模块").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(aVarOh.getName()).statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_TRACK_PAGE);
                if (aVarOh.getIndexSelected() >= 1) {
                    if (aVarOh.getIndexSelected() == 1) {
                        if (PlanTerminateFragment.this.dCC != null) {
                            PlanTerminateFragment.this.dCC.gl(true);
                            PlanTerminateFragment.this.dCC.k(-1L, 2);
                        }
                    } else if (aVarOh.getIndexSelected() == 2 || aVarOh.getIndexSelected() == 3) {
                        if (PlanTerminateFragment.this.dCC != null) {
                            PlanTerminateFragment.this.dCC.gl(true);
                            PlanTerminateFragment.this.dCC.k(-1L, 3);
                        }
                    } else if (PlanTerminateFragment.this.dCC != null) {
                        PlanTerminateFragment.this.dCC.gl(true);
                        PlanTerminateFragment.this.dCC.k(-1L, 1);
                    }
                    PlanTerminateFragment.this.ayH();
                    PlanTerminateFragment.this.oi(aVarOh.getIndexSelected());
                    PlanTerminateFragment.this.oj(PlanTerminateFragment.ok(aVarOh.getIndexSelected()));
                    PlanTerminateFragment.this.dCx.notifyDataSetChanged();
                    PlanTerminateFragment.this.dismiss();
                    return;
                }
                if (aVarOh.getIndexSelected() == -1) {
                    if (PlanTerminateFragment.this.dCC != null) {
                        PlanTerminateFragment.this.dCC.gl(true);
                        PlanTerminateFragment.this.dCC.k(-1L, 1);
                    }
                    PlanTerminateFragment.this.ayH();
                    PlanTerminateFragment.this.oi(-1);
                    PlanTerminateFragment.this.dCx.notifyDataSetChanged();
                    PlanTerminateFragment.this.dismiss();
                    return;
                }
                if (aVarOh.getIndexSelected() == -2) {
                    CustomTimeOffDialogFragment customTimeOffDialogFragment = new CustomTimeOffDialogFragment();
                    customTimeOffDialogFragment.c(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.8.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (g.St().getInt("custom_time_off") != 0) {
                                if (PlanTerminateFragment.this.dCC != null) {
                                    PlanTerminateFragment.this.dCC.gl(true);
                                    PlanTerminateFragment.this.dCC.k(-1L, 1);
                                }
                                aVarOh.setTimeLeft(PlanTerminateFragment.aAy() * 60);
                                PlanTerminateFragment.this.ayH();
                                PlanTerminateFragment.this.oi(aVarOh.getIndexSelected());
                                PlanTerminateFragment.this.oj(PlanTerminateFragment.ok(aVarOh.getIndexSelected()));
                                if (PlanTerminateFragment.this.IX()) {
                                    PlanTerminateFragment.this.dCx.notifyDataSetChanged();
                                }
                            }
                        }
                    });
                    j jVarEZ = PlanTerminateFragment.this.eZ();
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, anonymousClass8, customTimeOffDialogFragment, jVarEZ, "custom_time_off");
                    try {
                        customTimeOffDialogFragment.a(jVarEZ, "custom_time_off");
                        PluginAgent.aspectOf().afterDFShow(aVarA);
                        PlanTerminateFragment.this.dismiss();
                    } catch (Throwable th) {
                        PluginAgent.aspectOf().afterDFShow(aVarA);
                        throw th;
                    }
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void setAd(final Advertis advertis) {
        Map<String, String> appendedCovers;
        this.dCD = advertis;
        ImageView imageView = this.dxx;
        if (imageView != null) {
            imageView.setVisibility(8);
            this.dxA.setBackgroundResource(com.ximalaya.ting.android.a.a.e.host_bg_common_dialog);
        }
        ImageView imageView2 = this.dow;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (!IX() || advertis == null || advertis.getAppendedCovers() == null || TextUtils.isEmpty(advertis.getAppendedCovers().get(Advertis.PLAYFRAGMENT_AD_RIGHT)) || (appendedCovers = advertis.getAppendedCovers()) == null) {
            return;
        }
        h.bZ(getContext()).a(appendedCovers.get(Advertis.PLAYFRAGMENT_AD_RIGHT), (h.e) null, new h.a() { // from class: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment.9
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (!PlanTerminateFragment.this.IX() || bitmap == null || PlanTerminateFragment.this.dxx == null || PlanTerminateFragment.this.dxA == null) {
                    return;
                }
                PlanTerminateFragment.this.dxA.setBackgroundColor(android.support.v4.content.a.m(PlanTerminateFragment.this.getContext(), com.ximalaya.ting.android.a.a.c.main_white));
                z.n(PlanTerminateFragment.this.dxA, 0, 2);
                PlanTerminateFragment.this.dxx.setImageBitmap(bitmap);
                PlanTerminateFragment.this.dxx.setVisibility(0);
                PlanTerminateFragment.this.dxx.setOnClickListener(new AnonymousClass1());
                AutoTraceHelper.d(PlanTerminateFragment.this.dxx, advertis);
            }

            /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$9$1, reason: invalid class name */
            class AnonymousClass1 implements View.OnClickListener {
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("PlanTerminateFragment.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.dialog.PlanTerminateFragment$9$1", "android.view.View", "v", "", "void"), 831);
                }

                AnonymousClass1() {
                }

                static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                    com.ximalaya.ting.android.host.manager.c.a.a(PlanTerminateFragment.this.getContext(), advertis, "play_skin");
                    PlanTerminateFragment.this.dismiss();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws Throwable {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                    PluginAgent.aspectOf().onClick(aVarA);
                    com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
                }
            }
        }, false);
        h.bZ(getContext()).a(this.dow, advertis.getAdMark(), com.ximalaya.ting.android.a.a.e.host_ad_tag_inbanner);
        this.dow.setVisibility(0);
    }

    public static int fV(Context context) {
        int i = m.fr(context).getInt("delay_minutes_index", -1);
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext());
        PlayableModel playableModelAlh = aVarES.alh();
        f.a aVarAlm = aVarES.alm();
        if (playableModelAlh != null && !"track".equals(playableModelAlh.getKind()) && !PlayableModel.KIND_TTS.equals(playableModelAlh.getKind()) && i == 1) {
            i = -1;
        }
        if (playableModelAlh != null && PlayableModel.KIND_TTS.equals(playableModelAlh.getKind()) && (i == 2 || i == 3)) {
            i = -1;
        }
        boolean z = aVarAlm == f.a.PLAY_MODEL_RANDOM;
        if (i == 1) {
            return 2;
        }
        return (z || !(i == 2 || i == 3)) ? 1 : 3;
    }

    public static long fW(Context context) {
        m mVarFr = m.fr(context);
        long j = mVarFr.getLong("plan_play_stop_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (mVarFr == null || !mVarFr.contains("plan_play_stop_time") || j <= jCurrentTimeMillis) {
            return 0L;
        }
        return (j - jCurrentTimeMillis) / 1000;
    }
}
