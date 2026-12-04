package com.ximalaya.ting.android.host.activity;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsReaderView;
import com.ximalaya.ting.android.detect.PhoneGrade;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.fragment.ManageFragment;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.XiMaLaYaService;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.host.b.g;
import com.ximalaya.ting.android.host.b.j;
import com.ximalaya.ting.android.host.c.o;
import com.ximalaya.ting.android.host.c.s;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.other.PreItingAuditionDialogFragment;
import com.ximalaya.ting.android.host.fragment.play.PlayBarFragment;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.c.aa;
import com.ximalaya.ting.android.host.manager.c.x;
import com.ximalaya.ting.android.host.manager.e;
import com.ximalaya.ting.android.host.manager.h;
import com.ximalaya.ting.android.host.manager.l.l;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.manager.t.f;
import com.ximalaya.ting.android.host.model.setting.InterestCardSwitchInfo;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.q;
import com.ximalaya.ting.android.host.view.OpenPushSettingDialog;
import com.ximalaya.ting.android.host.view.d;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends BaseFragmentActivity2 implements View.OnClickListener, RadioGroup.OnCheckedChangeListener, g, com.ximalaya.ting.android.host.manager.a.a.InterfaceC0225a, i.a, com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public static boolean bDU;
    public static boolean bDX;
    public static long bDb;
    public static long bDc;
    public static boolean bDd;
    public static boolean bDe;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private TextView bDA;
    private com.ximalaya.ting.android.host.b.i bDC;
    private FrameLayout bDD;
    private j bDE;
    private BaseFragment bDH;
    private ImageView bDI;
    private Class bDJ;
    private Toast bDK;
    private com.ximalaya.ting.android.framework.view.dialog.a bDL;
    private View bDM;
    private long bDN;
    private d bDP;
    private com.ximalaya.ting.android.host.util.e.d bDQ;
    private com.ximalaya.ting.android.host.d.b.a bDR;
    private Dialog bDV;
    public f bDf;
    private com.ximalaya.ting.android.host.manager.aa.a bDk;
    private com.ximalaya.ting.android.host.manager.r.a bDl;
    private com.ximalaya.ting.android.host.manager.x.a bDm;
    private ManageFragment bDn;
    private PlayBarFragment bDo;
    private m bDp;
    private RadioGroup bDr;
    private RadioButton bDs;
    private RadioButton bDt;
    private TextView bDu;
    private TextView bDv;
    private RadioButton bDw;
    private RadioButton bDx;
    private RelativeLayout bDy;
    private ImageView bDz;
    private b bEa;
    public boolean bDg = false;
    private boolean bDh = false;
    public ServiceConnection bDi = new ServiceConnection() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MainActivity.this.bDh = false;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MainActivity.this.bDh = true;
        }
    };
    private boolean bDj = false;
    private boolean bDq = true;
    private boolean bDB = false;
    private List<com.ximalaya.ting.android.host.b.c> bDF = new CopyOnWriteArrayList();
    private boolean bDG = false;
    private boolean bDO = false;
    private ManageFragment.c bDS = new ManageFragment.c() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.12
        @Override // com.ximalaya.ting.android.framework.fragment.ManageFragment.c
        public void G(Fragment fragment) {
            MainActivity.this.LY();
            if (MainActivity.this.Mn() == null || MainActivity.this.bDo == null) {
                return;
            }
            MainActivity.this.bDo.dx(true);
        }

        @Override // com.ximalaya.ting.android.framework.fragment.ManageFragment.c
        public void H(Fragment fragment) {
            if (fragment == null) {
                MainActivity.this.bDJ = null;
            } else {
                MainActivity.this.bDJ = fragment.getClass();
            }
            MainActivity.this.LY();
            if (MainActivity.this.Mn() != null || MainActivity.this.bDo == null) {
                return;
            }
            MainActivity.this.bDo.dx(false);
        }
    };
    private boolean bDT = false;
    private boolean bDW = false;
    boolean bDY = false;
    private Set<g.a> bDZ = new HashSet();

    public interface a {
        void a(String str, com.ximalaya.ting.android.host.model.share.a aVar);
    }

    public interface b {
        boolean MM();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MainActivity.java", MainActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 622);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.ximalaya.ting.android.host.activity.MainActivity", "", "", "", "void"), 1343);
        aJs = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.android.host.activity.MainActivity", "android.widget.RadioGroup:int", "group:checkedId", "", "void"), 2022);
        bsq = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.activity.MainActivity", "android.view.View", "v", "", "void"), 2189);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
    public void onConnected() {
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle bundle) {
    }

    static {
        ajc$preClinit();
        bDb = 0L;
        bDc = 0L;
        bDd = true;
        bDe = false;
        bDU = false;
        bDX = false;
    }

    private void LX() {
        if (this.bDC == null) {
            this.bDC = new com.ximalaya.ting.android.host.b.i() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.15
                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void a(LoginInfoModelNew loginInfoModelNew) {
                    p.getDownloadService().userLogout(loginInfoModelNew.getUid(), true);
                    MainActivity.this.My();
                    MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.15.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MainActivity.this.dq(false);
                        }
                    });
                    e.Sj().So();
                }

                @Override // com.ximalaya.ting.android.host.b.i
                public void b(LoginInfoModelNew loginInfoModelNew) {
                    p.getDownloadService().userChange(loginInfoModelNew.getUid(), true);
                    MainActivity.this.My();
                    MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.15.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MainActivity.this.dq(true);
                        }
                    });
                    e.Sj().Sn();
                    MainActivity.fV(m.fr(BaseApplication.getMyApplicationContext()).getString("KEY_SHARE_WEIXIN_UID"));
                }
            };
            com.ximalaya.ting.android.host.manager.a.c.SH().a(this.bDC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LY() {
        if (this.bDI == null) {
            this.bDI = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.main_play_icon_img);
        }
        if (this.bDI != null) {
            if (com.ximalaya.ting.android.opensdk.player.a.eS(getApplicationContext()).alh() == null) {
                this.bDI.getDrawable().setLevel(0);
            } else {
                this.bDI.getDrawable().setLevel(1);
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) throws Throwable {
        super.onWindowFocusChanged(z);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onWindowFocusChanged begin");
        Mg();
        LZ();
        com.ximalaya.ting.android.xmutil.d.log("MainActivity : onWindowFocus ");
    }

    public void LZ() {
        if (bDU) {
            return;
        }
        bDU = true;
        com.ximalaya.ting.android.opensdk.player.a.eS(this).eS(false);
        com.ximalaya.ting.android.opensdk.player.a.eS(this).init(true);
        com.ximalaya.ting.android.host.service.a.YY().a(getApplicationContext(), com.ximalaya.ting.android.opensdk.player.a.eS(getApplicationContext()));
        com.ximalaya.ting.android.framework.c.m.p(this);
        try {
            startService(new Intent().setClass(this, XiMaLaYaService.class));
            bindService(new Intent(this, (Class<?>) DownloadService.class), this.bDi, 1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        PhoneGrade.HD().a(getApplicationContext(), new com.ximalaya.ting.android.detect.a() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.16
            @Override // com.ximalaya.ting.android.detect.a
            public void ab(Context context, String str) {
                System.loadLibrary("detect");
            }
        });
        try {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.17
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    try {
                        WebView webView = new WebView(MainApplication.getMyApplicationContext());
                        webView.loadUrl("about:blank");
                        webView.destroy();
                        return false;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return false;
                    }
                }
            });
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        com.ximalaya.ting.android.firework.b.HU().Ib();
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        if (!h.Su().Sv()) {
            super.onCreate(bundle);
            startActivity(new Intent(this, (Class<?>) WelComeActivity.class));
            finish();
            return;
        }
        BaseApplication.setMainActivity(this);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin");
        super.onCreate(bundle);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin1112");
        setContentView(com.ximalaya.ting.android.host.a.f.host_act_main);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin111");
        MainApplication.getInstance().init();
        this.bDT = bundle != null;
        this.bDk = new com.ximalaya.ting.android.host.manager.aa.a(this);
        this.bDm = new com.ximalaya.ting.android.host.manager.x.a(this);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin11");
        if (((ActivityManager) getSystemService("activity")).getLargeMemoryClass() >= 96) {
            bDd = false;
        }
        this.bDp = m.fr(this);
        this.bDD = (FrameLayout) findViewById(com.ximalaya.ting.android.host.a.e.fragment_playbar);
        Bundle bundle2 = new Bundle();
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin22");
        this.bDf = f.XM();
        this.bDf.a(this, com.ximalaya.ting.android.host.a.e.fragment_play);
        this.bDn = new ManageFragment();
        this.bDn.setArguments(bundle2);
        f(com.ximalaya.ting.android.host.a.e.fragment_full, this.bDn);
        this.bDn.a(this.bDS);
        this.bDo = new PlayBarFragment();
        this.bDo.setArguments(bundle2);
        f(com.ximalaya.ting.android.host.a.e.fragment_playbar, this.bDo);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate begin33");
        LH();
        this.bDR = new com.ximalaya.ting.android.host.d.b.a(this);
        this.bDR.onCreate();
        m(getIntent());
        JS();
        com.ximalaya.ting.android.host.manager.a.a.da(this).a(this);
        LX();
        getWindow().setBackgroundDrawable(null);
        new com.ximalaya.ting.android.xmtrace.g.j().nl(8894).mO("navAppOpen").ath();
        My();
        new com.ximalaya.ting.android.host.xdcs.a.b().setId("7756").statIting("beforeOpenCommand");
        x.Tn().a(this, new x.a() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.18
            @Override // com.ximalaya.ting.android.host.manager.c.x.a
            public void MJ() {
                if (MainActivity.this.Me()) {
                    return;
                }
                l.Wo().a(new l.a() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.18.1
                    @Override // com.ximalaya.ting.android.host.manager.l.l.a
                    public void MK() {
                        if (MainActivity.this.isFinishing() || MainActivity.this.bDY) {
                            return;
                        }
                        MainActivity.this.Ma();
                    }

                    @Override // com.ximalaya.ting.android.host.manager.l.l.a
                    public void ML() {
                        if (MainActivity.this.isFinishing() || MainActivity.this.bDY) {
                            return;
                        }
                        MainActivity.this.Ma();
                    }
                });
            }
        });
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.19
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.host.manager.w.a.dN(MainActivity.this.getApplicationContext());
                com.ximalaya.ting.android.host.manager.w.a.XY();
                com.ximalaya.ting.android.host.manager.w.a.XZ();
                com.ximalaya.ting.android.host.manager.w.a.dO(MainActivity.this.getApplicationContext());
                com.ximalaya.ting.android.opensdk.player.a.eS(MainActivity.this).a(com.ximalaya.ting.android.opensdk.player.service.f.a.mz(m.fr(MainActivity.this).getInt("play_mode", com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST.ordinal())));
            }
        });
        com.ximalaya.ting.android.host.view.other.a.cBi = false;
        if (com.ximalaya.ting.android.host.util.a.l.aaa() != null) {
            com.ximalaya.ting.android.host.manager.a.c.dd(this);
        }
        com.ximalaya.ting.android.host.manager.z.a.cjw = com.ximalaya.ting.android.host.manager.c.a.bXi;
        this.bDP = new d(this);
        com.ximalaya.ting.android.host.manager.g.St().d("TEMP_DATA_MAIN_TIPS", this.bDP);
        com.ximalaya.ting.android.xmutil.d.i("MAINACTIVITY", "app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCreate finish");
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.20
            @Override // java.lang.Runnable
            public void run() {
                o.RB().RC();
                com.ximalaya.ting.android.host.manager.l.m.Wp().init();
                com.ximalaya.ting.android.host.manager.l.m.Wp().Wq();
                com.ximalaya.ting.android.host.c.l.Ri().Rk();
                MainActivity.this.MH();
            }
        }, 2000L);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.21
            @Override // java.lang.Runnable
            public void run() {
                if (MainActivity.this.isFinishing()) {
                    return;
                }
                s.RO().RP();
            }
        }, 10000L);
    }

    private void LH() throws Throwable {
        this.bDr = (RadioGroup) findViewById(com.ximalaya.ting.android.host.a.e.rg_tabs);
        this.bDr.setOnCheckedChangeListener(this);
        this.bDs = (RadioButton) this.bDr.findViewById(com.ximalaya.ting.android.host.a.e.tab_listen_book);
        this.bDt = (RadioButton) this.bDr.findViewById(com.ximalaya.ting.android.host.a.e.tab_listen_radio);
        this.bDw = (RadioButton) this.bDr.findViewById(com.ximalaya.ting.android.host.a.e.tab_collected_and_download);
        this.bDu = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_iv_red_dot_subscribe);
        this.bDv = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.main_tv_rot_tab_fuli);
        this.bDx = (RadioButton) this.bDr.findViewById(com.ximalaya.ting.android.host.a.e.tab_myspace);
        this.bDy = (RelativeLayout) findViewById(com.ximalaya.ting.android.host.a.e.host_global_loading_content);
        this.bDz = (ImageView) findViewById(com.ximalaya.ting.android.host.a.e.host_global_loading_icon);
        this.bDA = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_global_loading_text);
        this.bDs.setOnClickListener(this);
        this.bDt.setOnClickListener(this);
        this.bDw.setOnClickListener(this);
        AutoTraceHelper.a(this.bDr, "default", "");
        AutoTraceHelper.a(this.bDs, "default", "");
        AutoTraceHelper.a(this.bDt, "default", "");
        AutoTraceHelper.a(this.bDw, "default", "");
        this.bDr.findViewById(com.ximalaya.ting.android.host.a.e.play).setClickable(false);
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity initTitleBar begin");
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity initTitleBar finish");
        if (com.ximalaya.ting.android.opensdk.a.b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZH.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZH.bZW) {
            try {
                i.UN();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (com.ximalaya.ting.android.opensdk.a.b.cJz && com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZP && !com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bZW) {
            i.f(this);
            if (!isFinishing() && !this.bDY) {
                try {
                    this.bDV = new com.ximalaya.ting.android.host.view.a.e(this);
                    Dialog dialog = this.bDV;
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dialog);
                    try {
                        dialog.show();
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                    } catch (Throwable th) {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } else {
            com.ximalaya.ting.android.xmutil.d.i("MainActivityBundle", "main bundle already ready");
            MF();
        }
        if (com.ximalaya.ting.android.host.manager.y.a.Yx()) {
            this.bDv.setVisibility(0);
        } else {
            this.bDv.setVisibility(8);
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity initUi finish");
        dq(com.ximalaya.ting.android.host.manager.a.c.SI());
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity initUi finish111");
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        com.ximalaya.ting.android.xmutil.d.i("MAINACTIVITY", "MainActivity app_start_time onNewIntent");
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        try {
            if (intent.hasExtra(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN)) {
                c(this.bDm.getCurrentTab(), (Bundle) null);
            }
            this.bDT = false;
            m(intent);
        } catch (Exception unused) {
        }
    }

    private void m(Intent intent) {
        if (!this.bDT) {
            if (this.bDl == null) {
                this.bDl = new com.ximalaya.ting.android.host.manager.r.a(this);
            }
            this.bDO = this.bDl.q(intent);
            return;
        }
        this.bDT = false;
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void Iz() {
        ManageFragment manageFragment;
        super.Iz();
        com.ximalaya.ting.android.host.manager.a.a.da(this).db(getApplicationContext());
        if (this.bDj) {
            com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
            if (aVar != null) {
                aVar.el(false);
            }
            this.bDj = false;
        }
        if (!Mp() && (manageFragment = this.bDn) != null && manageFragment.Jf() == 0) {
            Mq();
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.SH().SK();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ma() {
        com.ximalaya.ting.android.host.c.e.log("领钱弹框==请求兴趣卡片开始");
        new com.ximalaya.ting.android.host.xdcs.a.b().setId("7757").statIting("interestCardRequest");
        if (!com.ximalaya.ting.android.host.manager.h.a.Vj().Vl()) {
            Mc();
        } else {
            CommonRequestM.requestIsInterestCardOfHomepage(new com.ximalaya.ting.android.opensdk.b.c<InterestCardSwitchInfo>() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(InterestCardSwitchInfo interestCardSwitchInfo) {
                    com.ximalaya.ting.android.host.c.e.log("领钱弹框==请求兴趣卡片结束");
                    if (MainActivity.this.bDY) {
                        new com.ximalaya.ting.android.host.xdcs.a.b().setId("7758").setRequestResult("-1").statIting("interestCardRequestResult");
                        return;
                    }
                    if (interestCardSwitchInfo == null) {
                        new com.ximalaya.ting.android.host.xdcs.a.b().setId("7758").setRequestResult("-1").statIting("interestCardRequestResult");
                        MainActivity.this.Mc();
                        return;
                    }
                    new com.ximalaya.ting.android.host.xdcs.a.b().setId("7758").setRequestResult(String.valueOf(interestCardSwitchInfo.showInterestCard)).statIting("interestCardRequestResult");
                    if (!interestCardSwitchInfo.showInterestCard) {
                        MainActivity.this.Mc();
                        com.ximalaya.ting.android.host.manager.h.a.Vj().Vn();
                    } else {
                        MainActivity.this.Mb();
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    new com.ximalaya.ting.android.host.xdcs.a.b().setId("7759").statIting("failLoading");
                    MainActivity.this.Mc();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mb() {
        if (com.ximalaya.ting.android.host.util.a.l.cs(this) && m.fr(this).getBoolean("key_guide_showed", false)) {
            return;
        }
        try {
            BaseFragment2 baseFragment2Ed = i.UU().UE().ed(!com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "userPortraitSwitch", true));
            if (baseFragment2Ed != null) {
                baseFragment2Ed.a(new com.ximalaya.ting.android.host.b.f() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.3
                    @Override // com.ximalaya.ting.android.host.b.f
                    public void a(Class<?> cls, int i, Object... objArr) {
                        if (MainActivity.this.MC() != null && (MainActivity.this.MC().Yu() instanceof IMainFunctionAction.AbstractHomePageFragment)) {
                            ((IMainFunctionAction.AbstractHomePageFragment) MainActivity.this.MC().Yu()).onRefresh();
                        }
                        MainActivity.this.Mc();
                    }
                });
                com.ximalaya.ting.android.host.manager.h.a.Vj().Vm();
                d(baseFragment2Ed, com.ximalaya.ting.android.host.a.C0195a.host_slide_in_bottom, com.ximalaya.ting.android.host.a.C0195a.host_slide_out_bottom);
            }
        } catch (Exception unused) {
            Mc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mc() {
        com.ximalaya.ting.android.host.c.e.log("领钱弹框==checkEarnHomeGuideShow");
        com.ximalaya.ting.android.host.manager.l.i.a(this, new com.ximalaya.ting.android.host.b.h() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.4
            @Override // com.ximalaya.ting.android.host.b.h
            public void MI() {
                com.ximalaya.ting.android.host.c.e.log("领钱弹框==可以执行后续操作");
                if (MainActivity.this.isFinishing() || MainActivity.this.bDY) {
                    return;
                }
                MainActivity.this.Md();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Md() {
        com.ximalaya.ting.android.host.manager.aa.a aVar = this.bDk;
        if (aVar != null) {
            aVar.m(null, true);
        }
        if (com.ximalaya.ting.android.host.util.a.l.cs(this) || com.ximalaya.ting.android.host.util.m.cF(this)) {
            return;
        }
        if (System.currentTimeMillis() - m.fr(this).getLong("key_push_setting_dialog_dismiss") < TimeUnit.DAYS.toMillis(3L)) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.5
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("MainActivity.java", AnonymousClass5.class);
                ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.view.OpenPushSettingDialog", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 843);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.ximalaya.ting.android.host.manager.g.St().getBoolean("update_dialog_shown")) {
                    return;
                }
                OpenPushSettingDialog openPushSettingDialog = new OpenPushSettingDialog();
                android.support.v4.app.j supportFragmentManager = MainActivity.this.getSupportFragmentManager();
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, openPushSettingDialog, supportFragmentManager, "");
                try {
                    openPushSettingDialog.a(supportFragmentManager, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Me() {
        ClipData primaryClip;
        ClipboardManager clipboardManager = (ClipboardManager) getApplicationContext().getSystemService("clipboard");
        if (clipboardManager != null) {
            try {
                primaryClip = clipboardManager.getPrimaryClip();
            } catch (Exception e) {
                e.printStackTrace();
                primaryClip = null;
            }
        } else {
            primaryClip = null;
        }
        if (clipboardManager == null || primaryClip == null || primaryClip.getItemAt(0) == null || primaryClip.getItemAt(0).getText() == null || TextUtils.isEmpty(primaryClip.getItemAt(0).getText().toString())) {
            return false;
        }
        return fR(primaryClip.getItemAt(0).getText().toString());
    }

    public boolean fR(final String str) {
        if (this.bDW) {
            return false;
        }
        this.bDW = true;
        String strFS = fS(str);
        if (TextUtils.isEmpty(strFS) || strFS.length() > 32) {
            this.bDW = false;
            return false;
        }
        if (!strFS.startsWith("Xm")) {
            this.bDW = false;
            return false;
        }
        q.cmB = true;
        if (!q.jD(strFS)) {
            this.bDW = false;
            return false;
        }
        q.ZB();
        a(strFS, new a() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.6
            @Override // com.ximalaya.ting.android.host.activity.MainActivity.a
            public void a(String str2, com.ximalaya.ting.android.host.model.share.a aVar) {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(5141).mO("commandOpenSucceed").bj(CommandMessage.COMMAND, str).bj("srcPageUrl", aVar != null ? aVar.getLink() : "").ath();
                MainActivity.this.a(str2, aVar);
            }
        });
        return true;
    }

    @Override // com.ximalaya.ting.android.host.manager.a.a.InterfaceC0225a
    public void a(final com.ximalaya.ting.android.host.model.v.e eVar) {
        if (eVar == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (MainActivity.this.bDu == null) {
                    return;
                }
                int unreadSubscribeCount = eVar.getUnreadSubscribeCount();
                if (unreadSubscribeCount <= 0) {
                    MainActivity.this.bDu.setVisibility(8);
                    return;
                }
                MainActivity.this.bDu.setVisibility(0);
                if (unreadSubscribeCount > 99) {
                    MainActivity.this.bDu.setText("99+");
                    return;
                }
                MainActivity.this.bDu.setText(eVar.getUnreadSubscribeCount() + "");
            }
        });
    }

    public void a(final String str, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            this.bDW = false;
        } else {
            CommonRequestM.decodeShareCommand(str, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.a>() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.8
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.share.a aVar2) {
                    a aVar3;
                    MainActivity.this.bDW = false;
                    if (aVar2 == null) {
                        return;
                    }
                    ClipboardManager clipboardManager = (ClipboardManager) BaseApplication.getMyApplicationContext().getSystemService("clipboard");
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(null, ""));
                    }
                    String link = aVar2.getLink();
                    if (TextUtils.isEmpty(link)) {
                        return;
                    }
                    MainActivity.V(str, link);
                    String strFT = MainActivity.fT(link);
                    if (TextUtils.isEmpty(strFT)) {
                        strFT = MainActivity.fU(link);
                    }
                    if (TextUtils.isEmpty(strFT) || (aVar3 = aVar) == null) {
                        return;
                    }
                    aVar3.a(strFT, aVar2);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    MainActivity.this.bDW = false;
                }
            });
        }
    }

    private String fS(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.contains("#")) {
            return str;
        }
        int iIndexOf = str.indexOf("#");
        int iLastIndexOf = str.lastIndexOf("#");
        return (iIndexOf < 0 || iIndexOf == iLastIndexOf) ? "" : str.substring(iIndexOf + 1, iLastIndexOf).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(String str, String str2) {
        com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
        bVar.setUserId(com.ximalaya.ting.android.host.manager.a.c.SI() ? String.valueOf(com.ximalaya.ting.android.host.manager.a.c.getUid()) : "null");
        bVar.setSrcPageUrl(str2);
        HashMap<String, String> params = bVar.getParams();
        if (params != null) {
            params.put(CommandMessage.COMMAND, str);
            params.put("isFirstInstall", "" + com.ximalaya.ting.android.host.util.a.l.cs(BaseApplication.getMyApplicationContext()));
        }
        bVar.statIting("lite-event", "viewSuccess");
        m.fr(BaseApplication.getMyApplicationContext()).j("key_h5_string_uploaded", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, final com.ximalaya.ting.android.host.model.share.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.bDO) {
            this.bDO = false;
            return;
        }
        com.ximalaya.ting.android.host.manager.g.St().j("is_handle_iting", true);
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("msg_type");
        if (!TextUtils.isEmpty(queryParameter)) {
            if (queryParameter.equals(String.valueOf(11))) {
                String queryParameter2 = uri.getQueryParameter("track_id");
                HashMap map = new HashMap();
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, queryParameter2);
                CommonRequestM.getBatchTracks(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.9
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str2) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(TrackM trackM) {
                        if (trackM == null || TextUtils.isEmpty(trackM.getTrackTitle())) {
                            return;
                        }
                        MainActivity.this.m(trackM);
                        new com.ximalaya.ting.android.xmtrace.g.j().nl(5142).mO("commandOpenPlayPageSucceed").bj(CommandMessage.COMMAND, aVar.getCommand()).ath();
                    }
                });
                return;
            }
            if (queryParameter.equals(String.valueOf(29)) || queryParameter.equals(String.valueOf(13))) {
                o(uri);
                return;
            } else if (queryParameter.equals(String.valueOf(118))) {
                new PreItingAuditionDialogFragment().a(getSupportFragmentManager(), "pre_iting", str, aVar.getShowPicUrl(), aVar.getShowTitle(), uri.getQueryParameter("videoId"));
                bDe = true;
                return;
            } else {
                o(uri);
                return;
            }
        }
        o(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final Track track) {
        com.ximalaya.ting.android.host.manager.p.a.Xs().postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.10
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(track);
                com.ximalaya.ting.android.host.util.c.d.a(MainActivity.this, arrayList, 0, (View) null);
            }
        }, 500L);
    }

    private void o(Uri uri) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setData(uri);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fT(String str) {
        String strGroup = null;
        try {
            String strDecode = URLDecoder.decode(str, "utf-8");
            Matcher matcher = Pattern.compile("iting://open\\?.*").matcher(strDecode);
            strGroup = matcher.find() ? matcher.group(0) : null;
            Matcher matcher2 = Pattern.compile("uid=(\\d+)").matcher(strDecode);
            if (matcher2.find()) {
                try {
                    fV(matcher2.group(1));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return strGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fU(String str) {
        String strGroup = null;
        try {
            String strDecode = URLDecoder.decode(str, "utf-8");
            Matcher matcher = Pattern.compile("uting://open\\?.*").matcher(strDecode);
            strGroup = matcher.find() ? matcher.group(0) : null;
            Matcher matcher2 = Pattern.compile("uid=(\\d+)").matcher(strDecode);
            if (matcher2.find()) {
                try {
                    fV(matcher2.group(1));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return strGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fV(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            m.fr(BaseApplication.getMyApplicationContext()).av("KEY_SHARE_WEIXIN_UID", str);
        } else {
            CommonRequestM.uploadFriend(str, new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.11
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Boolean bool) {
                    m.fr(BaseApplication.getMyApplicationContext()).av("KEY_SHARE_WEIXIN_UID", "");
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        if (!isFinishing()) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(8897).mO("navAppSleep").ath();
        }
        super.onStop();
        this.bDj = true;
        com.ximalaya.ting.android.host.d.b.a aVar = this.bDR;
        if (aVar != null) {
            aVar.onStop();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        try {
            super.onStart();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.bEx) {
            new com.ximalaya.ting.android.xmtrace.g.j().nl(8896).mO("navAppWakeUp").ath();
            new com.ximalaya.ting.android.host.xdcs.a.b().statIting("lite-event", "engagement");
        }
        this.bEx = true;
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() throws Throwable {
        try {
            super.onResume();
            BaseApplication.setMainActivity(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onResume finish");
        com.ximalaya.ting.android.host.c.l.Ri().dP(true);
        Mf();
        Me();
        com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wy();
        com.ximalaya.ting.android.host.d.b.a aVar = this.bDR;
        if (aVar != null) {
            aVar.onResume();
        }
    }

    private void Mf() {
        if (com.ximalaya.ting.android.firework.b.HU().getLastUpdateTime() <= 0 || System.currentTimeMillis() < com.ximalaya.ting.android.firework.b.HU().getLastUpdateTime() + 600000) {
            return;
        }
        com.ximalaya.ting.android.firework.b.HU().update();
    }

    @SuppressLint({"StaticFieldLeak"})
    public void Mg() {
        if (bDX) {
            return;
        }
        if (com.ximalaya.ting.android.host.util.a.l.cs(this)) {
            com.ximalaya.ting.android.xmpushservice.g.asf().fB(this);
        }
        if (!com.ximalaya.ting.android.xmpushservice.g.asf().asg()) {
            com.ximalaya.ting.android.xmpushservice.g.asf().a(this, com.ximalaya.ting.android.opensdk.httputil.b.akQ().LF());
        }
        bDX = true;
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void cJ(boolean z) {
        super.cJ(z);
        Fragment fragmentYu = this.bDm.Yu();
        if (fragmentYu == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                com.ximalaya.ting.android.framework.g.g.fz("Tab页面空指针啦！showFragment");
            }
        } else {
            if (z) {
                if (fragmentYu.getView() != null) {
                    fragmentYu.getView().setVisibility(0);
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.framework.g.l.o(fragmentYu, false);
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.c.l.Ri().dP(false);
        MG();
        com.ximalaya.ting.android.host.d.b.a aVar = this.bDR;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void IA() {
        super.IA();
        com.ximalaya.ting.android.xmutil.d.i("MAINACTIVITY", this.bDn.Ji() + "");
        com.ximalaya.ting.android.xmutil.d.log("MainActivity : onPause ");
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            manageFragment.cR(false);
        }
        Fragment fragmentZ = getSupportFragmentManager().Z("pre_iting");
        if (fragmentZ != null) {
            getSupportFragmentManager().fK().a(fragmentZ).commitAllowingStateLoss();
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void cK(boolean z) {
        super.cK(z);
        Fragment fragmentYu = this.bDm.Yu();
        if (fragmentYu == null) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                com.ximalaya.ting.android.framework.g.g.fz("Tab页面空指针啦！hideFragment");
            }
        } else {
            if (z) {
                if (fragmentYu.getView() != null) {
                    fragmentYu.getView().setVisibility(8);
                    return;
                }
                return;
            }
            com.ximalaya.ting.android.framework.g.l.o(fragmentYu, true);
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_act_main;
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(org.a.b.b.b.a(ajc$tjp_1, this, this));
        if (isFinishing()) {
            return;
        }
        b bVar = this.bEa;
        if ((bVar == null || !bVar.MM()) && !this.bDB) {
            if (this.bDf.XO()) {
                if (Mm()) {
                    return;
                }
                this.bDn.j(true, false);
                return;
            }
            BaseFragment baseFragment = (BaseFragment) this.bDn.Je();
            ManageFragment manageFragment = this.bDn;
            if (manageFragment != null && manageFragment.jE()) {
                if (!this.bDn.Jg() && baseFragment.IT()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("back_press", true);
                    a((View) null, bundle, 4);
                    return;
                }
                return;
            }
            Toast toast = this.bDK;
            if (toast != null) {
                toast.cancel();
                this.bDK = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.bDN > 2000) {
                com.ximalaya.ting.android.framework.g.a.c.makeText(this, com.ximalaya.ting.android.host.a.h.host_press_again_to_exit_to_launcher, 0).show();
                this.bDN = jCurrentTimeMillis;
                return;
            }
            if (Build.VERSION.SDK_INT >= 24 && (isInMultiWindowMode() || isInPictureInPictureMode())) {
                finish();
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void Mh() {
        this.bDg = true;
        finish();
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.bDY = true;
        l.Wo().release();
        com.ximalaya.ting.android.host.manager.login.d.XA().release();
        try {
            stopService(new Intent().setClass(this, XiMaLaYaService.class));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.bDg) {
            MainApplication.getInstance().exit();
        }
        com.ximalaya.ting.android.host.util.a.l.es(this);
        com.ximalaya.ting.android.host.util.a.l.ZT();
        com.ximalaya.ting.android.framework.view.dialog.a aVar = this.bDL;
        if (aVar != null) {
            aVar.Lf();
            this.bDL = null;
        }
        z.a(Looper.getMainLooper());
        p.getDownloadService().unRegisterAllCallback();
        try {
            if (this.bDh) {
                unbindService(this.bDi);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JT();
        if (this.bDC != null) {
            com.ximalaya.ting.android.host.manager.a.c.SH().b(this.bDC);
            this.bDC = null;
        }
        bDc = 0L;
        bDb = 0L;
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            manageFragment.b(this.bDS);
        }
        com.ximalaya.ting.android.host.manager.a.a.release();
        f.release();
        com.ximalaya.ting.android.host.manager.w.a.Ya();
        com.ximalaya.ting.android.framework.g.b.bvW = false;
        com.ximalaya.ting.android.opensdk.player.a.eS(this).b(this);
        Mi();
        com.ximalaya.ting.android.host.d.b.a aVar2 = this.bDR;
        if (aVar2 != null) {
            aVar2.onDestroy();
        }
    }

    private void Mi() {
        com.ximalaya.ting.android.host.manager.a.Sg().hq("ContinuePlayTip");
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void C(Fragment fragment) {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            if (manageFragment.Je() == fragment) {
                onBackPressed();
                return;
            } else {
                this.bDn.n(fragment, false);
                return;
            }
        }
        onBackPressed();
    }

    public void Mj() {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            manageFragment.Jh();
        }
    }

    public int Mk() {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            return manageFragment.Ji();
        }
        return 0;
    }

    public void Ml() {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment != null) {
            manageFragment.Jc();
            if (Mp()) {
                return;
            }
            Mq();
        }
    }

    public boolean b(int i, Bundle bundle) {
        com.ximalaya.ting.android.host.manager.x.a aVar = this.bDm;
        if (aVar != null && i == aVar.getCurrentTab()) {
            Fragment fragmentYu = this.bDm.Yu();
            if (fragmentYu != null && bundle != null) {
                fragmentYu.setArguments(bundle);
            }
            cJ(false);
            return false;
        }
        c(i, bundle);
        return true;
    }

    public void p(View view, int i, int i2) {
        a(view, i, (Bundle) null, i2);
    }

    public void K(View view, int i) {
        a(view, 0, (Bundle) null, i);
    }

    public void a(View view, Bundle bundle) {
        a(view, bundle, 0);
    }

    public void b(View view, Bundle bundle) {
        a(view, bundle, 8);
    }

    public void c(View view, Bundle bundle) {
        a(view, bundle, 10);
    }

    public void d(View view, Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.putBoolean("is_new_fragment", true);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        a((Class<?>) i.UU().UF().Uh(), bundle);
    }

    public void a(View view, Bundle bundle, int i) {
        a(view, 0, bundle, i);
    }

    public void a(View view, int i, Bundle bundle, int i2) {
        if (this.bDf == null || isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !isDestroyed()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (this.bDf.XN() == null && view != null) {
                bundle.putParcelable("buried_points", (Parcelable) view.getTag(com.ximalaya.ting.android.host.a.e.host_buried_points));
            }
            bundle.putInt("channel_play_fragment", i);
            this.bDf.a(true, i2, bundle);
            com.ximalaya.ting.android.xmutil.d.e("BaseFragment", "start play fragment");
            PlayBarFragment playBarFragment = this.bDo;
            if (playBarFragment != null) {
                playBarFragment.dw(com.ximalaya.ting.android.opensdk.player.a.eS(this).isPlaying());
            }
        }
    }

    public boolean Mm() {
        if (this.bDf.XN() == null || !this.bDf.XP() || this.bDf.XN().jE()) {
            return true;
        }
        p(null, false);
        if (this.bDf.XN() != null) {
            this.bDf.XN().cP(true);
        }
        return false;
    }

    public void I(Fragment fragment) {
        p(fragment, true);
    }

    public void p(Fragment fragment, boolean z) {
        f fVar = this.bDf;
        if (fVar == null || fVar.XN() == null || this.bDf.XN().isHidden()) {
            return;
        }
        this.bDf.XN().cP(false);
        if (z && this.bDf.XO() && fragment != null) {
            ((BaseFragment) fragment).cN(true);
        }
        this.bDf.em(false);
        if (fragment == null && this.bDn.Je() != null) {
            this.bDn.Je().onResume();
        }
        b(this.bDf.XN(), com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out);
        PlayBarFragment playBarFragment = this.bDo;
        if (playBarFragment != null) {
            playBarFragment.dw(com.ximalaya.ting.android.opensdk.player.a.eS(this).isPlaying());
        }
    }

    public void a(Fragment fragment, View view) {
        a(fragment, view, 0, 0);
    }

    public void a(Fragment fragment, View view, int i, int i2) {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return;
        }
        I(fragment);
        this.bDn.a(fragment, view, i, i2);
    }

    @Deprecated
    public Fragment a(Class<?> cls, Bundle bundle, View view) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return null;
        }
        try {
            if (!Fragment.class.isAssignableFrom(cls)) {
                return null;
            }
            Fragment fragmentH = cls == NativeHybridFragment.class ? NativeHybridFragment.H(bundle) : null;
            if (fragmentH == null) {
                fragmentH = (Fragment) cls.newInstance();
                I(fragmentH);
            }
            return this.bDn.a(fragmentH, bundle, view);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public Fragment a(Class<?> cls, Bundle bundle, View view, int i, int i2) {
        Fragment fragment;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return null;
        }
        try {
            if (!Fragment.class.isAssignableFrom(cls)) {
                return null;
            }
            BaseFragment baseFragmentH = cls == NativeHybridFragment.class ? NativeHybridFragment.H(bundle2) : null;
            if (baseFragmentH == null) {
                Fragment fragment2 = (Fragment) cls.newInstance();
                I(fragment2);
                fragment = fragment2;
            } else {
                fragment = baseFragmentH;
            }
            return this.bDn.a(fragment, bundle2, view, i, i2);
        } catch (Exception unused) {
            return null;
        }
    }

    public Fragment a(Class<?> cls, Bundle bundle) {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return null;
        }
        try {
            if (!Fragment.class.isAssignableFrom(cls)) {
                return null;
            }
            Fragment fragmentH = cls == NativeHybridFragment.class ? NativeHybridFragment.H(bundle) : null;
            if (fragmentH == null) {
                fragmentH = (Fragment) cls.newInstance();
                I(fragmentH);
            }
            return this.bDn.a(fragmentH, bundle);
        } catch (Exception unused) {
            return null;
        }
    }

    public void d(Fragment fragment, int i, int i2) {
        b(fragment, "", i, i2);
    }

    public void b(Fragment fragment, String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return;
        }
        d.agt();
        I(fragment);
        this.bDn.b(fragment, str, i, i2);
    }

    public void F(Fragment fragment) {
        d(fragment, 0, 0);
    }

    public void j(boolean z, boolean z2) {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return;
        }
        this.bDn.j(z, z2);
    }

    public void k(boolean z, boolean z2) {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return;
        }
        this.bDn.k(z, z2);
    }

    public Fragment Mn() {
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || !manageFragment.isAdded()) {
            return null;
        }
        return this.bDn.Je();
    }

    public ManageFragment Mo() {
        return this.bDn;
    }

    public boolean Mp() {
        return this.bDq;
    }

    public void Mq() {
        if (this.bDq) {
            return;
        }
        ObjectAnimator.ofFloat(findViewById(com.ximalaya.ting.android.host.a.e.fragment_playbar), "y", 0.0f).start();
        this.bDq = true;
        PlayBarFragment playBarFragment = this.bDo;
        if (playBarFragment != null) {
            playBarFragment.dw(com.ximalaya.ting.android.opensdk.player.a.eS(this).isPlaying());
        }
    }

    public void Mr() {
        if (this.bDq) {
            ObjectAnimator.ofFloat(findViewById(com.ximalaya.ting.android.host.a.e.fragment_playbar), "y", com.ximalaya.ting.android.framework.g.b.cn(this)).start();
            this.bDq = false;
            PlayBarFragment playBarFragment = this.bDo;
            if (playBarFragment != null) {
                playBarFragment.dw(com.ximalaya.ting.android.opensdk.player.a.eS(this).isPlaying());
            }
        }
    }

    public void Ms() {
        try {
            NativeHybridFragment.a(this, "iting://open?msg_type=107&cluster_type=4&category_id=0&ranking_list_id=163", false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        b(i, i2, intent);
        if (i == 6532) {
            com.ximalaya.ting.android.host.manager.f.Sq().i(Message.MESSAGE, true);
        }
        j jVar = this.bDE;
        if (jVar != null) {
            if (i == 10) {
                if (i2 == -1) {
                    jVar.c(i, intent);
                } else if (i2 == 0) {
                    jVar.NE();
                }
            } else if (i == 11) {
                if (i2 == -1) {
                    jVar.c(i, intent);
                } else if (i2 == 0) {
                    jVar.NE();
                }
            } else if (i == 12) {
                com.ximalaya.ting.android.xmutil.d.e("MAINACTIVITY", "看看返回的东西      resultCode = " + i2 + "   " + this.bDE);
                if (i2 == -1) {
                    this.bDE.ND();
                } else if (i2 == 0) {
                    this.bDE.NE();
                }
            }
        }
        if (i == 10103 || i == 10104) {
            com.tencent.tauth.b bVarYb = com.ximalaya.ting.android.host.manager.share.b.Yb();
            if (bVarYb != null) {
                com.tencent.tauth.c.b(i, i2, intent, bVarYb);
            }
        } else if (i == 11101) {
            com.tencent.tauth.c.b(i, i2, intent, null);
        }
        if ((i == 0 || i == 1) && i2 == -1) {
            Iterator<com.ximalaya.ting.android.host.b.c> it = this.bDF.iterator();
            while (it.hasNext()) {
                it.next().QO();
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void b(int i, int i2, Intent intent) {
        Fragment fragment;
        android.support.v4.app.j supportFragmentManager = getSupportFragmentManager();
        int i3 = i >> 16;
        if (i3 != 0) {
            int i4 = i3 - 1;
            if (supportFragmentManager.getFragments() == null || i4 < 0 || i4 >= supportFragmentManager.getFragments().size() || (fragment = supportFragmentManager.getFragments().get(i4)) == null) {
                return;
            }
            a(fragment, i, i2, intent);
        }
    }

    private void a(Fragment fragment, int i, int i2, Intent intent) {
        fragment.onActivityResult(65535 & i, i2, intent);
        List<Fragment> fragments = fragment.fa().getFragments();
        if (fragments != null) {
            for (Fragment fragment2 : fragments) {
                if (fragment2 != null) {
                    a(fragment2, i, i2, intent);
                }
            }
        }
    }

    public void a(j jVar) {
        this.bDE = jVar;
    }

    public void b(j jVar) {
        if (this.bDE == jVar) {
            this.bDE = null;
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) throws Throwable {
        TextView textView;
        PluginAgent.aspectOf().rGOnCheckedChanged(org.a.b.b.b.a(aJs, this, this, radioGroup, org.a.b.a.b.pc(i)));
        com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = MainActivity onCheckedChanged");
        this.bDm.h(i, radioGroup.getTag());
        radioGroup.setTag(null);
        if (this.bDm != null) {
            m.fr(this).m("last_tab_index", this.bDm.kH(i));
        }
        if (i == com.ximalaya.ting.android.host.manager.x.a.cjl && (textView = this.bDu) != null) {
            textView.setVisibility(8);
        }
        if (i == com.ximalaya.ting.android.host.manager.x.a.cjk && this.bDv.getVisibility() == 0) {
            this.bDv.setVisibility(8);
            com.ximalaya.ting.android.host.manager.y.a.Yw();
        }
        com.ximalaya.ting.android.host.model.earn.p pVar = new com.ximalaya.ting.android.host.model.earn.p();
        pVar.bottomTabCheckId = i;
        s.RO().a(9, pVar);
        com.ximalaya.ting.android.host.manager.l.m.Wp().Wq();
        com.ximalaya.ting.android.host.d.b.a aVar = this.bDR;
        if (aVar != null) {
            aVar.Se();
        }
    }

    public void D(Bundle bundle) {
        Ml();
        I(null);
        b(com.ximalaya.ting.android.host.manager.x.a.cjj, bundle);
        if (Mp()) {
            return;
        }
        Mq();
    }

    public void E(Bundle bundle) {
        Ml();
        I(null);
        b(com.ximalaya.ting.android.host.manager.x.a.cjl, bundle);
        if (Mp()) {
            return;
        }
        Mq();
    }

    public void F(Bundle bundle) {
        Ml();
        I(null);
        b(com.ximalaya.ting.android.host.manager.x.a.cjk, bundle);
        if (Mp()) {
            return;
        }
        Mq();
    }

    public void G(Bundle bundle) {
        Ml();
        I(null);
        b(com.ximalaya.ting.android.host.manager.x.a.cjm, bundle);
        if (Mp()) {
            return;
        }
        Mq();
    }

    public void c(int i, Bundle bundle) {
        RadioGroup radioGroup = this.bDr;
        if (radioGroup == null || radioGroup.findViewById(i) == null) {
            return;
        }
        this.bDr.setTag(bundle);
        RadioButton radioButton = (RadioButton) this.bDr.findViewById(i);
        if (radioButton != null) {
            radioButton.setChecked(true);
        }
    }

    public Rect Mt() {
        Rect rect = new Rect();
        RadioGroup radioGroup = this.bDr;
        if (radioGroup != null) {
            radioGroup.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    public synchronized void Mu() {
        if (this.bDH == null) {
            try {
                this.bDH = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.b.a) i.UR().Uv()).km(TbsReaderView.ReaderCallback.HIDDEN_BAR);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (this.bDH == null) {
            return;
        }
        if (!this.bDH.IZ() && !this.bDG) {
            this.bDG = true;
            com.ximalaya.ting.android.xmutil.d.i("cf_test", "添加锁屏——————addFragmentToLayout");
            Mv();
            a(com.ximalaya.ting.android.host.a.e.host_lock_screen, this.bDH, com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out);
        } else {
            a(this.bDH, com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out);
        }
        this.bDB = true;
    }

    private void Mv() {
        if (this.bDQ == null) {
            this.bDQ = new com.ximalaya.ting.android.host.util.e.d(this);
        }
        this.bDQ.agb();
    }

    public synchronized void Mw() {
        if (this.bDH == null) {
            return;
        }
        if (this.bDH.isAdded()) {
            this.bDH.onPause();
            b(this.bDH, com.ximalaya.ting.android.host.a.C0195a.host_player_push_up_in, com.ximalaya.ting.android.host.a.C0195a.host_player_push_down_out);
            this.bDB = false;
        }
    }

    private void JS() {
        p.ZA().JS();
    }

    private void JT() {
        p.ZA().JT();
    }

    static final void a(MainActivity mainActivity, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.host.a.e.host_btn_top) {
            mainActivity.db(view);
        } else {
            mainActivity.bDm.kG(id);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(bsq, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        if (Build.VERSION.SDK_INT < 14) {
            this.bDn.Jd();
            this.bDm.Yt();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 15) {
            this.bDm.Yt();
        } else if (i == 40) {
            this.bDn.Jd();
        } else if ((i == 60 || i == 80) && !com.ximalaya.ting.android.framework.g.b.cr(this)) {
            finish();
        }
        com.ximalaya.ting.android.xmutil.d.i("MAINACTIVITY", "onTrimMemory level = " + i);
    }

    public boolean Mx() {
        f fVar = this.bDf;
        return fVar != null && fVar.XO();
    }

    public void F(CharSequence charSequence) {
        PlayBarFragment playBarFragment = this.bDo;
        if (playBarFragment != null) {
            playBarFragment.F(charSequence);
        }
    }

    public void e(CharSequence charSequence, int i) {
        PlayBarFragment playBarFragment = this.bDo;
        if (playBarFragment != null) {
            playBarFragment.e(charSequence, i);
        }
    }

    public void My() {
        try {
            i.c(new i.a() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.13
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                    try {
                        i.UN().UZ().Up();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 66) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (!inputMethodManager.isActive() || getCurrentFocus() == null || getCurrentFocus().getWindowToken() == null) {
                return true;
            }
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            getCurrentFocus().clearFocus();
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void Mz() {
        Fragment fragmentJe;
        ManageFragment manageFragment = this.bDn;
        if (manageFragment == null || (fragmentJe = manageFragment.Je()) == null || !(fragmentJe instanceof NativeHybridFragment)) {
            return;
        }
        if (fragmentJe instanceof BaseActivityLikeFragment) {
            this.bDn.j(((BaseActivityLikeFragment) fragmentJe).IT(), false);
        } else {
            this.bDn.j(false, false);
        }
        ((NativeHybridFragment) fragmentJe).close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dq(boolean z) {
        RadioButton radioButton = this.bDx;
        if (z) {
            radioButton.setText("我的");
        } else {
            radioButton.setText("未登录");
        }
    }

    public PlayBarFragment MA() {
        return this.bDo;
    }

    public RadioGroup MB() {
        return this.bDr;
    }

    public com.ximalaya.ting.android.host.manager.x.a MC() {
        return this.bDm;
    }

    public com.ximalaya.ting.android.host.manager.aa.a MD() {
        if (this.bDk == null) {
            this.bDk = new com.ximalaya.ting.android.host.manager.aa.a(this);
        }
        return this.bDk;
    }

    @Override // com.ximalaya.ting.android.host.b.g
    public void reset() {
        View view = this.bDM;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.ximalaya.ting.android.host.b.g
    public void a(g.a aVar) {
        if (aVar != null) {
            this.bDZ.add(aVar);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.g
    public void b(g.a aVar) {
        if (aVar != null) {
            this.bDZ.remove(aVar);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.g
    public void dr(boolean z) {
        if (z || this.bDM != null) {
            ME();
            this.bDM.setVisibility(z ? 0 : 8);
        }
    }

    private void ME() {
        if (this.bDM != null) {
            return;
        }
        if (this.bDQ == null) {
            this.bDQ = new com.ximalaya.ting.android.host.util.e.d(this);
        }
        this.bDQ.aga();
        this.bDM = findViewById(com.ximalaya.ting.android.host.a.e.host_btn_top);
        this.bDM.setOnClickListener(this);
        AutoTraceHelper.d(this.bDM, "");
    }

    private void db(View view) {
        Iterator<g.a> it = this.bDZ.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
    public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) throws Throwable {
        if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bundleName.equals(aVar.bundleName)) {
            com.ximalaya.ting.android.xmutil.d.i("MainActivityBundle", "main bundle install success");
            i.a(this);
            com.ximalaya.ting.android.xmutil.d.logToSd("MAINACTIVITY_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time));
            MF();
            Dialog dialog = this.bDV;
            if (dialog != null) {
                try {
                    dialog.dismiss();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            aa.l(this);
        }
    }

    private void MF() {
        this.bDs.setChecked(true);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        com.ximalaya.ting.android.xmutil.d.i("MAINACTIVITY", "onConfigurationChanged invoked, newConfig.orientation:" + configuration.orientation);
        super.onConfigurationChanged(configuration);
    }

    public void ds(boolean z) {
        com.ximalaya.ting.android.host.d.b.a aVar = this.bDR;
        if (aVar == null) {
            return;
        }
        aVar.ds(z);
    }

    public void fW(String str) {
        if (TextUtils.isEmpty(str) || this.bDy == null || this.bDz == null || this.bDA == null) {
            return;
        }
        this.bDz.startAnimation(AnimationUtils.loadAnimation(this, com.ximalaya.ting.android.host.a.C0195a.host_anim_main_global_loading));
        this.bDy.setVisibility(0);
        this.bDA.setText(str);
    }

    public void MG() {
        ImageView imageView;
        if (this.bDy == null || (imageView = this.bDz) == null) {
            return;
        }
        imageView.clearAnimation();
        this.bDy.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MH() {
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.MainActivity.14
            @Override // java.lang.Runnable
            public void run() {
                new com.ximalaya.ting.android.xmtrace.g.j().nl(10139).mO("navRoot").bj("isRoot", com.ximalaya.ting.android.framework.g.s.KD() + "").ath();
            }
        });
    }
}
