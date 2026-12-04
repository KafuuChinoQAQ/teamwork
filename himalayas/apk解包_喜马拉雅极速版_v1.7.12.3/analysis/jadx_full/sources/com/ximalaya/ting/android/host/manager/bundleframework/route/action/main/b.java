package com.ximalaya.ting.android.host.manager.bundleframework.route.action.main;

import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.b.h;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.fragment.web.a.e;
import com.ximalaya.ting.android.host.manager.bundleframework.model.BundleException;
import com.ximalaya.ting.android.host.manager.l.a.f;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.host.model.earn.HasLoginEarnGuideDataModel;
import com.ximalaya.ting.android.host.model.earn.SignInDialogDataModel;
import com.ximalaya.ting.android.host.model.earn.c;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a {
    BaseFragment Uc();

    Class Ud();

    Class<?> Ue();

    BaseFragment Uf() throws BundleException;

    BaseDialogFragment Ug();

    BaseFragment a(String str, long j, int i, int i2, String str2, String str3, int i3, com.ximalaya.ting.android.host.manager.z.a.C0249a c0249a);

    BaseDialogFragment a(h hVar);

    BaseDialogFragment a(HasLoginEarnGuideDataModel hasLoginEarnGuideDataModel);

    BaseDialogFragment a(c cVar, com.ximalaya.ting.android.host.b.a aVar);

    BaseDialogFragment a(String str, double d, double d2, e.a aVar);

    BaseDialogFragment a(String str, f fVar);

    BaseFragment ap(String str, String str2);

    BaseDialogFragment b(FuliBallDialogDataModel fuliBallDialogDataModel);

    BaseDialogFragment b(FuliBallDialogDataModel fuliBallDialogDataModel, com.ximalaya.ting.android.host.c.a.c cVar);

    BaseDialogFragment b(FuliBallDialogDataModel fuliBallDialogDataModel, com.ximalaya.ting.android.host.model.ad.e eVar, com.ximalaya.ting.android.host.c.a.c cVar);

    BaseDialogFragment b(SignInDialogDataModel signInDialogDataModel, com.ximalaya.ting.android.host.model.ad.e eVar, com.ximalaya.ting.android.host.c.a.c cVar);

    BaseDialogFragment c(FuliBallDialogDataModel fuliBallDialogDataModel, com.ximalaya.ting.android.host.model.ad.e eVar, com.ximalaya.ting.android.host.c.a.c cVar);

    BaseDialogFragment d(com.ximalaya.ting.android.framework.a.a aVar);

    BaseDialogFragment ec(boolean z);

    BaseFragment2 ed(boolean z);

    BaseFragment f(long j, int i);

    BaseFragment km(int i) throws BundleException;

    Class kn(int i);

    BaseFragment2 ko(int i);

    BaseDialogFragment kp(int i);
}
