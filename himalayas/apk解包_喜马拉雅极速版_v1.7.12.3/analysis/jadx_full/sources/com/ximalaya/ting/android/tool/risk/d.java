package com.ximalaya.ting.android.tool.risk;

import android.text.TextUtils;
import okhttp3.aa;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class d {
    boolean cXZ;
    c cYa;
    String cYb;
    b cYc;
    boolean isDebug;

    public interface b {
        long Ik();

        String getCookie(String str);

        String getDeviceId();
    }

    public interface c {
        x LF();

        void a(aa.a aVar);
    }

    public d(a aVar) {
        this.cXZ = aVar.cXZ;
        this.isDebug = aVar.isDebug;
        this.cYa = aVar.cYd;
        this.cYb = aVar.cYb;
        this.cYc = aVar.cYc;
    }

    public static final class a {
        String cYb;
        b cYc;
        c cYd;
        boolean cXZ = true;
        boolean isDebug = false;

        public a fD(boolean z) {
            this.cXZ = z;
            return this;
        }

        public a fE(boolean z) {
            this.isDebug = z;
            return this;
        }

        public a a(c cVar) {
            this.cYd = cVar;
            return this;
        }

        public a a(b bVar) {
            this.cYc = bVar;
            return this;
        }

        public d arM() {
            if (TextUtils.isEmpty(this.cYb)) {
                this.cYb = this.cXZ ? "https://mobile.ximalaya.com/captcha-web/check/slide/get" : "https://ops.test.ximalaya.com/captcha-web/check/slide/get";
            }
            return new d(this);
        }
    }
}
