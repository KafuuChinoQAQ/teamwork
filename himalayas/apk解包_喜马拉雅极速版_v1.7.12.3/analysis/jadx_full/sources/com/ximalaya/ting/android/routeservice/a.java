package com.ximalaya.ting.android.routeservice;

import android.content.Context;
import com.ximalaya.ting.android.routeservice.base.IService;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private android.support.v4.f.a<String, Class<? extends IService>> cXl;
    private android.support.v4.f.a<String, IService> cXm;
    private Context mAppContext;

    private a() {
        this.cXl = new android.support.v4.f.a<>();
        this.cXm = new android.support.v4.f.a<>();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.routeservice.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    private static class C0286a {
        private static final a cXn = new a();
    }

    public static a arl() {
        return C0286a.cXn;
    }

    public void init(Context context) {
        this.mAppContext = context;
    }

    public synchronized void a(Class<? extends IService> cls, Class<? extends IService> cls2) {
        if (this.cXl != null && cls != null) {
            this.cXl.put(cls.getName(), cls2);
        }
    }

    public synchronized <T> T x(Class<? extends T> cls) {
        Class<? extends IService> cls2;
        if (cls != null) {
            if (this.cXm != null && this.cXl != null) {
                T t = (T) this.cXm.get(cls.getName());
                if (t == null && (cls2 = this.cXl.get(cls.getName())) != null) {
                    try {
                        Constructor<? extends IService> declaredConstructor = cls2.getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        IService iServiceNewInstance = declaredConstructor.newInstance(new Object[0]);
                        try {
                            iServiceNewInstance.init(this.mAppContext);
                            this.cXm.put(cls.getName(), iServiceNewInstance);
                            t = (T) iServiceNewInstance;
                        } catch (IllegalAccessException e) {
                            e = e;
                            t = (T) iServiceNewInstance;
                            e.printStackTrace();
                        } catch (InstantiationException e2) {
                            e = e2;
                            t = (T) iServiceNewInstance;
                            e.printStackTrace();
                        } catch (NoSuchMethodException e3) {
                            e = e3;
                            t = (T) iServiceNewInstance;
                            e.printStackTrace();
                        } catch (InvocationTargetException e4) {
                            e = e4;
                            t = (T) iServiceNewInstance;
                            e.printStackTrace();
                        }
                    } catch (IllegalAccessException e5) {
                        e = e5;
                    } catch (InstantiationException e6) {
                        e = e6;
                    } catch (NoSuchMethodException e7) {
                        e = e7;
                    } catch (InvocationTargetException e8) {
                        e = e8;
                    }
                }
                if (t != null) {
                    return t;
                }
                return null;
            }
        }
        return null;
    }
}
