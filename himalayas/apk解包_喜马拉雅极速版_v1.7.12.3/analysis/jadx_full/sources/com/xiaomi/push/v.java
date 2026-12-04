package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4961a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private File f971a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Runnable f972a;

    private v(Context context, File file) {
        this.f4961a = context;
        this.f971a = file;
    }

    /* synthetic */ v(Context context, File file, w wVar) {
        this(context, file);
    }

    public static void a(Context context, File file, Runnable runnable) {
        new w(context, file, runnable).run();
    }

    protected abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        u uVarA = null;
        try {
            if (this.f971a == null) {
                this.f971a = new File(this.f4961a.getFilesDir(), "default_locker");
            }
            uVarA = u.a(this.f4961a, this.f971a);
            if (this.f972a != null) {
                this.f972a.run();
            }
            a(this.f4961a);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (uVarA != null) {
                uVarA.a();
            }
        }
    }
}
