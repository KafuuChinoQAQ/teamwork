package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
final class gw {

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        fb f4715a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f457a;

        a() {
        }
    }

    static a a(Exception exc) {
        m348a(exc);
        boolean z = exc instanceof fx;
        Throwable thA = exc;
        if (z) {
            fx fxVar = (fx) exc;
            thA = exc;
            if (fxVar.a() != null) {
                thA = fxVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        int iA = fo.a(thA);
        if (iA != 0) {
            aVar.f4715a = fb.a(fb.GSLB_REQUEST_SUCCESS.a() + iA);
        }
        if (aVar.f4715a == null) {
            aVar.f4715a = fb.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f4715a == fb.GSLB_TCP_ERR_OTHER) {
            aVar.f457a = str;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m348a(Exception exc) {
        if (exc == null) {
            throw new NullPointerException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    static a b(Exception exc) {
        fb fbVar;
        Throwable cause;
        m348a(exc);
        boolean z = exc instanceof fx;
        Throwable thA = exc;
        if (z) {
            fx fxVar = (fx) exc;
            thA = exc;
            if (fxVar.a() != null) {
                thA = fxVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fo.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA != 0) {
            aVar.f4715a = fb.a(fb.CONN_SUCCESS.a() + iA);
            if (aVar.f4715a == fb.CONN_BOSH_ERR && (cause = thA.getCause()) != null && (cause instanceof UnknownHostException)) {
                fbVar = fb.CONN_BOSH_UNKNOWNHOST;
            }
            if (aVar.f4715a != fb.CONN_TCP_ERR_OTHER || aVar.f4715a == fb.CONN_XMPP_ERR || aVar.f4715a == fb.CONN_BOSH_ERR) {
                aVar.f457a = str;
            }
            return aVar;
        }
        fbVar = fb.CONN_XMPP_ERR;
        aVar.f4715a = fbVar;
        if (aVar.f4715a != fb.CONN_TCP_ERR_OTHER) {
            aVar.f457a = str;
        } else {
            aVar.f457a = str;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    static a c(Exception exc) {
        fb fbVar;
        m348a(exc);
        boolean z = exc instanceof fx;
        Throwable thA = exc;
        if (z) {
            fx fxVar = (fx) exc;
            thA = exc;
            if (fxVar.a() != null) {
                thA = fxVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        if (thA.getCause() != null) {
            message = thA.getCause().getMessage();
        }
        int iA = fo.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            fbVar = fb.BIND_TCP_READ_TIMEOUT;
        } else if (iA == 199) {
            fbVar = fb.BIND_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.f4715a = fb.BIND_BOSH_ERR;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    fbVar = fb.BIND_BOSH_ITEM_NOT_FOUND;
                }
                if (aVar.f4715a != fb.BIND_TCP_ERR || aVar.f4715a == fb.BIND_XMPP_ERR || aVar.f4715a == fb.BIND_BOSH_ERR) {
                    aVar.f457a = str;
                }
                return aVar;
            }
            switch (iA) {
                case 109:
                    fbVar = fb.BIND_TCP_CONNRESET;
                    break;
                case 110:
                    fbVar = fb.BIND_TCP_BROKEN_PIPE;
                    break;
                default:
                    fbVar = fb.BIND_XMPP_ERR;
                    break;
            }
        }
        aVar.f4715a = fbVar;
        if (aVar.f4715a != fb.BIND_TCP_ERR) {
            aVar.f457a = str;
        } else {
            aVar.f457a = str;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    static a d(Exception exc) {
        fb fbVar;
        m348a(exc);
        boolean z = exc instanceof fx;
        Throwable thA = exc;
        if (z) {
            fx fxVar = (fx) exc;
            thA = exc;
            if (fxVar.a() != null) {
                thA = fxVar.a();
            }
        }
        a aVar = new a();
        String message = thA.getMessage();
        int iA = fo.a(thA);
        String str = thA.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iA == 105) {
            fbVar = fb.CHANNEL_TCP_READTIMEOUT;
        } else if (iA == 199) {
            fbVar = fb.CHANNEL_TCP_ERR;
        } else {
            if (iA == 499) {
                aVar.f4715a = fb.CHANNEL_BOSH_EXCEPTION;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    fbVar = fb.CHANNEL_BOSH_ITEMNOTFIND;
                }
                if (aVar.f4715a != fb.CHANNEL_TCP_ERR || aVar.f4715a == fb.CHANNEL_XMPPEXCEPTION || aVar.f4715a == fb.CHANNEL_BOSH_EXCEPTION) {
                    aVar.f457a = str;
                }
                return aVar;
            }
            switch (iA) {
                case 109:
                    fbVar = fb.CHANNEL_TCP_CONNRESET;
                    break;
                case 110:
                    fbVar = fb.CHANNEL_TCP_BROKEN_PIPE;
                    break;
                default:
                    fbVar = fb.CHANNEL_XMPPEXCEPTION;
                    break;
            }
        }
        aVar.f4715a = fbVar;
        if (aVar.f4715a != fb.CHANNEL_TCP_ERR) {
            aVar.f457a = str;
        } else {
            aVar.f457a = str;
        }
        return aVar;
    }
}
