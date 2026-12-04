package com.ximalaya.ting.android.host.fragment.web.a;

import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public class e extends c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private BaseDialogFragment bKO;
    private com.ximalaya.ting.android.host.manager.s.a.InterfaceC0247a bKP;

    public interface a {
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("JSPayModule.java", e.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.COPY_SRCDIR_ERROR);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.DEXOAT_EXCEPTION);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public void destroy() {
        BaseDialogFragment baseDialogFragment = this.bKO;
        if (baseDialogFragment != null) {
            baseDialogFragment.clear();
        }
        if (this.bKP != null) {
            com.ximalaya.ting.android.host.manager.s.a.XF().b(this.bKP);
        }
        super.destroy();
    }
}
