package com.ximalaya.ting.android.routeservice.service.d;

import android.content.Context;
import com.ximalaya.ting.android.routeservice.base.IService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IService {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.routeservice.service.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0288a {
        void onSuccess(String str);
    }

    ArrayList<String> JK();

    String JL();

    String JN();

    String JP();

    void JS();

    void JT();

    void a(InterfaceC0288a interfaceC0288a);

    void cS(boolean z);

    void cj(Context context);

    void fk(String str);
}
