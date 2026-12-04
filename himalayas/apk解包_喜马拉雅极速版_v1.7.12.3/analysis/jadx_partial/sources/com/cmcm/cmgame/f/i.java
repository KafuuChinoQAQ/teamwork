package com.cmcm.cmgame.f;

import android.content.Context;
import com.cmcm.cmgame.utils.m;
import com.cmcm.cmgame.utils.o;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.cmcm.cmgame.f.a {
    public static final a aOX = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    @Override // com.cmcm.cmgame.f.a
    public String b() {
        Context contextA = m.a();
        yn().r(Constants.APP_ID, m.f());
        yn().r("device_id", o.a(contextA));
        yn().r("client_ver", String.valueOf(com.cmcm.cmgame.utils.i.a(contextA)));
        yn().r("client_cn", "");
        yn().r("client_iid", m.d());
        yn().r("token", com.cmcm.cmgame.e.a.aNL.a());
        yn().r(Oauth2AccessToken.KEY_UID, String.valueOf(m.e()));
        yn().r("restore_payload", com.cmcm.cmgame.e.a.aNL.c());
        yn().r("echo_token", String.valueOf(System.currentTimeMillis() / ((long) 1000)));
        yn().r("access_key", "201903046679381196927");
        String string = yn().toString();
        a.b.b.c.h(string, "params.toString()");
        return string;
    }
}
