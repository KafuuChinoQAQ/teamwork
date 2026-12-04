package com.ximalaya.ting.lite.main.setting;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class DebugFragment extends BaseFragment2 implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public static long dBi;
    public static long dBj;
    private Button dBk;
    private boolean dBl;
    private TextView dBm;
    private Switch dBn;
    private Switch dBo;
    private Button dBp;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DebugFragment.java", DebugFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.DebugFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_8);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.main.setting.DebugFragment", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "debug";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    static {
        ajc$preClinit();
        dBi = 0L;
        dBj = 0L;
    }

    public DebugFragment() {
        super(true, null);
        this.dBl = false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("debug 1.0");
        this.dBk = (Button) findViewById(com.ximalaya.ting.android.a.a.f.main_debug_share_debug_info);
        AutoTraceHelper.a(this.dBk, "", "");
        this.dBk.setOnClickListener(this);
        this.dBm = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_debug_text);
        this.dBn = (Switch) findViewById(com.ximalaya.ting.android.a.a.f.main_swc_start_stop_debug);
        this.dBn.setOnCheckedChangeListener(this);
        this.dBo = (Switch) findViewById(com.ximalaya.ting.android.a.a.f.main_swc_open_play_log);
        this.dBo.setOnCheckedChangeListener(this);
        this.dBp = (Button) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_share_debug_info);
        AutoTraceHelper.a(this.dBp, "", "");
        this.dBp.setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_debug_test_iting_uting).setOnClickListener(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.DebugFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DebugFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.DebugFragment$1", "android.view.View", "v", "", "void"), 82);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            DebugFragment.this.aAl();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (com.ximalaya.ting.android.xmutil.d.isDebug) {
            this.dBn.setChecked(true);
        } else {
            this.dBn.setChecked(false);
        }
        this.dBo.setChecked(m.fr(this.mContext).getBoolean("key_open_player_logger"));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        String strL = com.ximalaya.ting.android.host.util.f.L(eY());
        if (strL == null) {
            strL = "DebugInfo view";
        }
        this.dBm.setText(strL);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_debug_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAl() {
        Bundle bundle = new Bundle();
        bundle.putString("extra_data", "<ul>\n        <li><a style=\"font-size: 100px\" href=\"iting://open\">打开应用</a></li>\n        <li><a style=\"font-size: 100px\" href=\"iting://open?msg_type=13&album_id=5213\">打开专辑页</a></li>\n        <li><a style=\"font-size: 100px\" href=\"iting://open?msg_type=14&url=www.ximalaya.com\">打开web</a></li>\n        <li><a style=\"font-size: 100px\" href=\"iting://open?msg_type=21\">打开登录 </a></li>\n        <li><a style=\"font-size: 100px\" href=\"iting://open?msg_type=46\">打开客服聊天</a></li>\n        <li><a style=\"font-size: 100px\" href=\"iting://open?msg_type=11&track_id=123456&open_doc=true\">打开声音详情</a></li>\n    </ul>");
        F(NativeHybridFragment.H(bundle));
    }

    static final void a(DebugFragment debugFragment, View view, org.a.a.a aVar) {
        File logFilePath;
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_debug_share_debug_info) {
            if (q.KC().cV(debugFragment.dBk)) {
                debugFragment.aAm();
            }
        } else if (id == com.ximalaya.ting.android.a.a.f.main_btn_share_debug_info && q.KC().cV(debugFragment.dBp) && (logFilePath = com.ximalaya.ting.android.xmutil.d.getLogFilePath()) != null) {
            if (System.currentTimeMillis() - dBi > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                dBi = System.currentTimeMillis();
                debugFragment.R(logFilePath);
            } else {
                debugFragment.S(logFilePath);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void aAm() {
        nP(com.ximalaya.ting.android.host.util.f.L(eY()));
    }

    private void nP(String str) {
        if (str == null || "".equals(str.trim())) {
            com.ximalaya.ting.android.framework.g.g.fz("无内容分享");
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) this.mActivity.getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, str));
            com.ximalaya.ting.android.framework.g.g.eQ("copied");
        }
    }

    private void R(final File file) {
        if (file == null || !file.exists()) {
            if (IX()) {
                com.ximalaya.ting.android.framework.g.g.fz("文件为空，无法分享");
            }
        } else if (file.canWrite()) {
            com.ximalaya.ting.android.host.util.f.a(eY(), this.mContext, file, new com.ximalaya.ting.android.host.util.f.a() { // from class: com.ximalaya.ting.lite.main.setting.DebugFragment.2
                @Override // com.ximalaya.ting.android.host.util.f.a
                public void Zo() {
                    DebugFragment.this.S(file);
                }
            });
        } else {
            S(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(File file) {
        if (file == null) {
            if (IX()) {
                com.ximalaya.ting.android.framework.g.g.fz("文件为空，无法分享");
                return;
            }
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        Uri uriFromFile = com.ximalaya.ting.android.framework.g.j.fromFile(file);
        if (uriFromFile == null) {
            return;
        }
        intent.putExtra("android.intent.extra.STREAM", uriFromFile);
        startActivity(intent);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_1, this, this, compoundButton, org.a.b.a.b.gJ(z)));
        if (compoundButton == null) {
            return;
        }
        int id = compoundButton.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_swc_start_stop_debug) {
            if (this.dBo.isChecked() && !z) {
                this.dBo.setChecked(false);
            }
            com.ximalaya.ting.android.xmutil.d.isDebug = z;
            m.fr(this.mContext).j("key_open_logger", com.ximalaya.ting.android.xmutil.d.isDebug);
            if (!z) {
                File logFilePath = com.ximalaya.ting.android.xmutil.d.getLogFilePath();
                if (logFilePath != null && logFilePath.exists()) {
                    logFilePath.delete();
                }
                dBi = 0L;
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).n(com.ximalaya.ting.android.xmutil.d.isDebug, m.fr(this.mContext).getBoolean("key_open_player_logger", false));
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_swc_open_play_log) {
            if (!this.dBn.isChecked() && z) {
                this.dBn.setChecked(true);
            }
            if (!z) {
                dBj = 0L;
            }
            m.fr(this.mContext).j("key_open_player_logger", z);
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).n(com.ximalaya.ting.android.xmutil.d.isDebug, z);
        }
    }
}
