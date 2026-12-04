package com.ximalaya.ting.android.opensdk.util;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class a<T> extends j<Object, Void, Object> {
    private InterfaceC0281a<T> cRS;
    private InterfaceC0281a<T> cRT;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.util.a$a, reason: collision with other inner class name */
    public interface InterfaceC0281a<T> {
        void bg(T t);

        void j(Exception exc);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object[] objArr) {
        if (objArr.length == 1) {
            try {
                String json = new Gson().toJson(objArr[0]);
                if (this.cRT != null) {
                    this.cRT.bg(json);
                }
                return json;
            } catch (Exception e) {
                e.printStackTrace();
                InterfaceC0281a<T> interfaceC0281a = this.cRT;
                if (interfaceC0281a != null) {
                    interfaceC0281a.j(e);
                }
                return e;
            }
        }
        if (objArr.length == 2) {
            if (objArr[1] instanceof Type) {
                try {
                    return new Gson().fromJson((String) objArr[0], (Type) objArr[1]);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return e2;
                }
            }
            try {
                return new Gson().fromJson((String) objArr[0], (Class) objArr[1]);
            } catch (Exception e3) {
                e3.printStackTrace();
                return e3;
            }
        }
        return new Exception("params is error");
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        super.onPostExecute(obj);
        InterfaceC0281a<T> interfaceC0281a = this.cRS;
        if (interfaceC0281a != null) {
            if (obj instanceof Exception) {
                interfaceC0281a.j((Exception) obj);
            } else {
                interfaceC0281a.bg(obj);
            }
        }
    }

    public void a(Object obj, InterfaceC0281a<T> interfaceC0281a) {
        this.cRS = interfaceC0281a;
        if (obj == null) {
            interfaceC0281a.j(new Exception("IllegalArgument"));
        } else {
            o(obj);
        }
    }

    public void b(Object obj, InterfaceC0281a interfaceC0281a) {
        this.cRT = interfaceC0281a;
        if (obj == null) {
            interfaceC0281a.j(new Exception("IllegalArgument"));
        } else {
            o(obj);
        }
    }

    public void a(String str, Class<T> cls, InterfaceC0281a<T> interfaceC0281a) {
        this.cRS = interfaceC0281a;
        if (TextUtils.isEmpty(str) || cls == null) {
            interfaceC0281a.j(new Exception("IllegalArgument"));
        } else {
            o(str, cls);
        }
    }
}
