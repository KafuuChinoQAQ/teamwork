package com.ximalaya.ting.android.host.manager.l;

import android.app.Activity;
import android.graphics.Bitmap;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static void a(com.ximalaya.ting.android.host.model.earn.c cVar, com.ximalaya.ting.android.host.manager.l.a.c cVar2) {
        a(cVar, cVar2, null);
    }

    public static void a(final com.ximalaya.ting.android.host.model.earn.c cVar, final com.ximalaya.ting.android.host.manager.l.a.c cVar2, final com.ximalaya.ting.android.host.b.a aVar) {
        if (cVar == null) {
            if (cVar2 != null) {
                cVar2.Wu();
            }
        } else {
            if (TextUtils.isEmpty(cVar.imageUrl)) {
                if (cVar2 != null) {
                    cVar2.Wu();
                    return;
                }
                return;
            }
            Activity topActivity = BaseApplication.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                com.ximalaya.ting.android.framework.c.h.bZ(topActivity).a(cVar.imageUrl, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.manager.l.h.1
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                    static {
                        ajc$preClinit();
                    }

                    private static void ajc$preClinit() {
                        org.a.b.b.b bVar = new org.a.b.b.b("CommonPopupDialogShowManager.java", AnonymousClass1.class);
                        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 74);
                    }

                    @Override // com.ximalaya.ting.android.framework.c.h.a
                    public void e(String str, Bitmap bitmap) {
                        if (bitmap == null) {
                            com.ximalaya.ting.android.host.manager.l.a.c cVar3 = cVar2;
                            if (cVar3 != null) {
                                cVar3.Wu();
                                return;
                            }
                            return;
                        }
                        Activity topActivity2 = BaseApplication.getTopActivity();
                        if (!(topActivity2 instanceof FragmentActivity)) {
                            com.ximalaya.ting.android.host.manager.l.a.c cVar4 = cVar2;
                            if (cVar4 != null) {
                                cVar4.Wu();
                                return;
                            }
                            return;
                        }
                        FragmentActivity fragmentActivity = (FragmentActivity) topActivity2;
                        try {
                            BaseDialogFragment baseDialogFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().a(cVar, aVar);
                            android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragmentA, supportFragmentManager, "");
                            try {
                                baseDialogFragmentA.a(supportFragmentManager, "");
                                PluginAgent.aspectOf().afterDFShow(aVarA);
                                if (cVar2 != null) {
                                    cVar2.Wv();
                                }
                            } catch (Throwable th) {
                                PluginAgent.aspectOf().afterDFShow(aVarA);
                                throw th;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            com.ximalaya.ting.android.host.manager.l.a.c cVar5 = cVar2;
                            if (cVar5 != null) {
                                cVar5.Wu();
                            }
                        }
                    }
                });
            } else if (cVar2 != null) {
                cVar2.Wu();
            }
        }
    }
}
