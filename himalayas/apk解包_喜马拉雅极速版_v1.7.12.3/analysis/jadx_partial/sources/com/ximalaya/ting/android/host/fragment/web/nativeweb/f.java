package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.AdapterView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.view.dialog.MenuDialog;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.util.u;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class f implements AdapterView.OnItemClickListener, com.ximalaya.ting.android.host.fragment.web.a.b {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private Uri bLq;
    private ValueCallback bLr;
    private BaseFragment2 bLs;
    private MenuDialog bLt;
    private int bLu;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MyPhotoAction.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MenuDialog", "", "", "", "void"), 115);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.fragment.web.nativeweb.MyPhotoAction", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
    }

    f(BaseFragment2 baseFragment2) {
        this.bLs = baseFragment2;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public ValueCallback Oz() {
        return this.bLr;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public void c(ValueCallback valueCallback) {
        this.bLr = valueCallback;
    }

    boolean OU() {
        return this.bLq != null;
    }

    Uri OV() {
        return this.bLq;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public void p(Uri uri) {
        this.bLq = uri;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public void q(Uri uri) {
        if (uri != null) {
            if (this.bLr != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    this.bLr.onReceiveValue(new Uri[]{uri});
                } else {
                    this.bLr.onReceiveValue(uri);
                }
            }
        } else {
            ValueCallback valueCallback = this.bLr;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        }
        this.bLr = null;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public boolean isAdded() {
        return this.bLs.isAdded();
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.b
    public Activity getActivity() {
        return this.bLs.eY();
    }

    public void jV(int i) {
        if (getActivity() == null) {
            return;
        }
        this.bLu = i;
        ArrayList arrayList = new ArrayList();
        arrayList.add("从相册中选择");
        MenuDialog menuDialog = this.bLt;
        if (menuDialog == null) {
            this.bLt = new MenuDialog(this.bLs.eY(), arrayList);
        } else {
            menuDialog.L(arrayList);
        }
        this.bLt.setOnItemClickListener(this);
        this.bLt.setCanceledOnTouchOutside(true);
        this.bLt.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.f.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (f.this.bLr != null) {
                    f.this.bLr.onReceiveValue(null);
                    f.this.bLr = null;
                }
            }
        });
        MenuDialog menuDialog2 = this.bLt;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, menuDialog2);
        try {
            menuDialog2.show();
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new g(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    static final void a(f fVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        switch (i) {
            case 0:
                u.b(fVar.bLs, fVar.bLu);
                break;
            case 1:
                if (Environment.getExternalStorageState().equals("mounted")) {
                    u.a(fVar.bLs, fVar.bLu);
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz("手机没有SD卡");
                }
                break;
        }
        MenuDialog menuDialog = fVar.bLt;
        if (menuDialog != null) {
            menuDialog.dismiss();
            fVar.bLt = null;
        }
    }
}
