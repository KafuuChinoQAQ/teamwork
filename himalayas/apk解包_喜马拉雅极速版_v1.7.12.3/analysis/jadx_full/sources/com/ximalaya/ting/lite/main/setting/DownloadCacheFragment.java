package com.ximalaya.ting.lite.main.setting;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.w;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadCacheFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView dBr;
    private TextView dBs;
    private TextView dBt;
    private TextView dBu;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadCacheFragment.java", DownloadCacheFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.DownloadCacheFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_4);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "下载和缓存设置";
    }

    public DownloadCacheFragment() {
        super(true, null);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle(com.ximalaya.ting.android.a.a.i.main_down_cache);
        this.dBr = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_all_occupy_size);
        this.dBs = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_down_occupy_size);
        this.dBt = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cache_occupy_size);
        this.dBu = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_down_path_content);
        this.dBt.setOnClickListener(this);
        this.dBs.setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_layout_down_path_content).setOnClickListener(this);
        AutoTraceHelper.a(this.dBt, "default", "");
        AutoTraceHelper.a(this.dBs, "default", "");
        AutoTraceHelper.a(findViewById(com.ximalaya.ting.android.a.a.f.main_layout_down_path_content), "default", "");
    }

    public void of(final int i) {
        new com.ximalaya.ting.android.framework.view.dialog.a(eY()).D(i == 1 ? "确定清除已下载文件？" : "确定要清除缓存？").a("清空", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.setting.DownloadCacheFragment.1
            /* JADX WARN: Type inference failed for: r1v3, types: [com.ximalaya.ting.lite.main.setting.DownloadCacheFragment$1$1] */
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    final ProgressDialog progressDialog = new ProgressDialog(DownloadCacheFragment.this.eY());
                    new AsyncTask<Void, Void, Void>() { // from class: com.ximalaya.ting.lite.main.setting.DownloadCacheFragment.1.1
                        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                        static {
                            ajc$preClinit();
                        }

                        private static void ajc$preClinit() {
                            org.a.b.b.b bVar = new org.a.b.b.b("DownloadCacheFragment.java", AsyncTaskC03251.class);
                            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 91);
                        }

                        @Override // android.os.AsyncTask
                        protected void onPreExecute() {
                            ProgressDialog progressDialog2 = progressDialog;
                            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, progressDialog2);
                            try {
                                progressDialog2.show();
                                PluginAgent.aspectOf().afterDialogShow(aVarA);
                                progressDialog.setCanceledOnTouchOutside(false);
                                progressDialog.setMessage("正在清空，请等待...");
                            } catch (Throwable th) {
                                PluginAgent.aspectOf().afterDialogShow(aVarA);
                                throw th;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // android.os.AsyncTask
                        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                        public Void doInBackground(Void... voidArr) {
                            if (i == 1) {
                                p.getDownloadService().deleteAllDownloadedTask();
                                com.ximalaya.ting.android.host.manager.k.a.VM().VP();
                                p.ZA().cj(DownloadCacheFragment.this.mContext);
                                return null;
                            }
                            com.ximalaya.ting.android.framework.c.h.Jv();
                            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(DownloadCacheFragment.this.mContext);
                            if (aVarES == null) {
                                return null;
                            }
                            aVarES.alt();
                            return null;
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // android.os.AsyncTask
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public void onPostExecute(Void r5) {
                            progressDialog.cancel();
                            if (i == 1) {
                                DownloadCacheFragment.this.dBs.setText(x.j(0.0d));
                            } else if (i == 2) {
                                DownloadCacheFragment.this.dBt.setText(x.j(0.0d));
                            }
                            DownloadCacheFragment.this.dBr.setText(x.j(com.ximalaya.ting.android.framework.g.k.KB() + p.getDownloadService().getDownloadedFileSize()));
                        }
                    }.execute(new Void[0]);
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz("请检查SD卡是否正常");
                }
            }
        }).Ld();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        long downloadedFileSize = p.getDownloadService().getDownloadedFileSize();
        this.dBr.setText(x.j(com.ximalaya.ting.android.framework.g.k.KB() + downloadedFileSize));
        float fCE = downloadedFileSize + w.cE(this.mContext);
        this.dBs.setText(x.j(fCE));
        this.dBs.setCompoundDrawables(null, null, fCE <= 0.0f ? null : com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_btn_del_selector), null);
        float fKB = com.ximalaya.ting.android.framework.g.k.KB();
        this.dBt.setText(x.j(fKB));
        this.dBt.setCompoundDrawables(null, null, fKB <= 0.0f ? null : com.ximalaya.ting.android.host.util.e.b.k(this.mContext, com.ximalaya.ting.android.a.a.e.main_btn_del_selector), null);
        this.dBu.setText(l.ZZ());
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_set_down_cache;
    }

    static final void a(DownloadCacheFragment downloadCacheFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_tv_down_occupy_size) {
            downloadCacheFragment.of(1);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_tv_cache_occupy_size) {
            downloadCacheFragment.of(2);
        } else if (id == com.ximalaya.ting.android.a.a.f.main_layout_down_path_content) {
            DownloadLocationFragment downloadLocationFragment = new DownloadLocationFragment();
            downloadLocationFragment.a(new com.ximalaya.ting.android.host.b.f() { // from class: com.ximalaya.ting.lite.main.setting.DownloadCacheFragment.2
                @Override // com.ximalaya.ting.android.host.b.f
                public void a(Class<?> cls, int i, Object... objArr) {
                    if (DownloadCacheFragment.this.IX()) {
                        DownloadCacheFragment.this.dBu.setText(l.ZZ());
                    }
                }
            });
            downloadCacheFragment.F(downloadLocationFragment);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (this.bGu != null) {
            h(Float.valueOf((com.ximalaya.ting.android.framework.g.k.KB() + p.getDownloadService().getDownloadedFileSize()) * 1.0f));
        }
        return super.jE();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38357;
        super.IJ();
    }
}
