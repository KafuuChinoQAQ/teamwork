package com.tencent.open;

import android.net.Uri;
import android.webkit.WebView;
import com.tencent.open.a.f;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HashMap<String, C0163b> f3542a = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected WeakReference<WebView> f3543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected long f3544b;
        protected String c;

        public a(WebView webView, long j, String str) {
            this.f3543a = new WeakReference<>(webView);
            this.f3544b = j;
            this.c = str;
        }

        public void a(Object obj) {
            WebView webView = this.f3543a.get();
            if (webView == null) {
                return;
            }
            String string = "'undefined'";
            if (obj instanceof String) {
                string = "'" + ((Object) ((String) obj).replace("\\", "\\\\").replace("'", "\\'")) + "'";
            } else if ((obj instanceof Number) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Boolean)) {
                string = obj.toString();
            }
            webView.loadUrl("javascript:window.JsBridge&&JsBridge.callback(" + this.f3544b + ",{'r':0,'result':" + string + "});");
        }

        public void a() {
            WebView webView = this.f3543a.get();
            if (webView == null) {
                return;
            }
            webView.loadUrl("javascript:window.JsBridge&&JsBridge.callback(" + this.f3544b + ",{'r':1,'result':'no such method'})");
        }

        public void a(String str) {
            WebView webView = this.f3543a.get();
            if (webView != null) {
                webView.loadUrl("javascript:" + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.tencent.open.b$b, reason: collision with other inner class name */
    public static class C0163b {
        public boolean FO() {
            return false;
        }

        public void a(String str, List<String> list, a aVar) {
            Method method;
            Object objInvoke;
            Method[] declaredMethods = getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i];
                if (method.getName().equals(str) && method.getParameterTypes().length == list.size()) {
                    break;
                } else {
                    i++;
                }
            }
            if (method == null) {
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            try {
                switch (list.size()) {
                    case 0:
                        objInvoke = method.invoke(this, new Object[0]);
                        break;
                    case 1:
                        objInvoke = method.invoke(this, list.get(0));
                        break;
                    case 2:
                        objInvoke = method.invoke(this, list.get(0), list.get(1));
                        break;
                    case 3:
                        objInvoke = method.invoke(this, list.get(0), list.get(1), list.get(2));
                        break;
                    case 4:
                        objInvoke = method.invoke(this, list.get(0), list.get(1), list.get(2), list.get(3));
                        break;
                    case 5:
                        objInvoke = method.invoke(this, list.get(0), list.get(1), list.get(2), list.get(3), list.get(4));
                        break;
                    default:
                        Object[] objArr = new Object[6];
                        objArr[0] = list.get(0);
                        objArr[1] = list.get(1);
                        objArr[2] = list.get(2);
                        objArr[3] = list.get(3);
                        objArr[4] = list.get(4);
                        objArr[5] = list.get(5);
                        objInvoke = method.invoke(this, objArr);
                        break;
                }
                Class<?> returnType = method.getReturnType();
                f.b("openSDK_LOG.JsBridge", "-->call, result: " + objInvoke + " | ReturnType: " + returnType.getName());
                if (!"void".equals(returnType.getName()) && returnType != Void.class) {
                    if (aVar == null || !FO()) {
                        return;
                    }
                    aVar.a(objInvoke != null ? objInvoke.toString() : null);
                    return;
                }
                if (aVar != null) {
                    aVar.a((Object) null);
                }
            } catch (Exception e) {
                f.b("openSDK_LOG.JsBridge", "-->handler call mehtod ex. targetMethod: " + method, e);
                if (aVar != null) {
                    aVar.a();
                }
            }
        }
    }

    public void a(C0163b c0163b, String str) {
        this.f3542a.put(str, c0163b);
    }

    public void a(String str, String str2, List<String> list, a aVar) {
        f.a("openSDK_LOG.JsBridge", "getResult---objName = " + str + " methodName = " + str2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                list.set(i, URLDecoder.decode(list.get(i), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        C0163b c0163b = this.f3542a.get(str);
        if (c0163b != null) {
            f.b("openSDK_LOG.JsBridge", "call----");
            c0163b.a(str2, list, aVar);
        } else {
            f.b("openSDK_LOG.JsBridge", "not call----objName NOT FIND");
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public boolean d(WebView webView, String str) {
        f.a("openSDK_LOG.JsBridge", "-->canHandleUrl---url = " + str);
        if (str == null || !Uri.parse(str).getScheme().equals("jsbridge")) {
            return false;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList((str + "/#").split("/")));
        if (arrayList.size() < 6) {
            return false;
        }
        String str2 = (String) arrayList.get(2);
        String str3 = (String) arrayList.get(3);
        List<String> listSubList = arrayList.subList(4, arrayList.size() - 1);
        a aVar = new a(webView, 4L, str);
        webView.getUrl();
        a(str2, str3, listSubList, aVar);
        return true;
    }
}
