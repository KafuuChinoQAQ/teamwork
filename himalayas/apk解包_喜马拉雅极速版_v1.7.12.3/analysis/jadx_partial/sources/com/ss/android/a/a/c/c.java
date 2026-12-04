package com.ss.android.a.a.c;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3123b;
    public b bbZ;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public Drawable g;
    public View i;
    public int j;

    public interface b {
        void a(DialogInterface dialogInterface);

        void b(DialogInterface dialogInterface);

        void c(DialogInterface dialogInterface);
    }

    private c(a aVar) {
        this.f = true;
        this.f3122a = aVar.c;
        this.f3123b = aVar.d;
        this.c = aVar.e;
        this.d = aVar.f;
        this.e = aVar.g;
        this.f = aVar.h;
        this.g = aVar.i;
        this.bbZ = aVar.bca;
        this.i = aVar.f3124a;
        this.j = aVar.f3125b;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f3124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3125b;
        private b bca;
        private Context c;
        private String d;
        private String e;
        private String f;
        private String g;
        private boolean h;
        private Drawable i;

        public a(Context context) {
            this.c = context;
        }

        public a df(String str) {
            this.d = str;
            return this;
        }

        public a dg(String str) {
            this.e = str;
            return this;
        }

        public a dh(String str) {
            this.f = str;
            return this;
        }

        public a di(String str) {
            this.g = str;
            return this;
        }

        public a bw(boolean z) {
            this.h = z;
            return this;
        }

        public a F(Drawable drawable) {
            this.i = drawable;
            return this;
        }

        public a a(b bVar) {
            this.bca = bVar;
            return this;
        }

        public a gs(int i) {
            this.f3125b = i;
            return this;
        }

        public c Cm() {
            return new c(this);
        }
    }
}
