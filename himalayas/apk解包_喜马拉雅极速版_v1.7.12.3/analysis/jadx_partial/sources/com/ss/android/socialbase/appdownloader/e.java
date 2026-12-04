package com.ss.android.socialbase.appdownloader;

import android.app.Activity;
import android.content.Context;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.c.t;
import com.ss.android.socialbase.downloader.c.w;
import com.ss.android.socialbase.downloader.downloader.r;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private boolean A;
    private boolean B;
    private boolean C;
    private int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f3219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3220b;
    private ac bdZ;
    private ac bea;
    private com.ss.android.socialbase.downloader.downloader.i beb;
    private r bec;
    private com.ss.android.socialbase.downloader.notification.a bed;
    private ae bef;
    private t beg;
    private com.ss.android.socialbase.appdownloader.b.e beh;
    private w bei;
    private com.ss.android.socialbase.downloader.c.c bej;
    private boolean bek;
    private String c;
    private String d;
    private String e;
    private String f;
    private List<com.ss.android.socialbase.downloader.f.e> g;
    private String n;
    private boolean p;
    private boolean t;
    private boolean u;
    private String v;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;
    private boolean h = true;
    private boolean i = false;
    private boolean j = true;
    private boolean k = false;
    private String o = "application/vnd.android.package-archive";
    private com.ss.android.socialbase.downloader.a.g bee = com.ss.android.socialbase.downloader.a.g.ENQUEUE_NONE;
    private int E = 150;
    private boolean G = true;

    public e(Context context, String str) {
        this.f3220b = context.getApplicationContext();
        this.c = str;
    }

    public Activity Dc() {
        return this.f3219a;
    }

    public Context b() {
        return this.f3220b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public List<com.ss.android.socialbase.downloader.f.e> f() {
        return this.g;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.j;
    }

    public boolean j() {
        return this.k;
    }

    public ac Dd() {
        return this.bdZ;
    }

    public ac De() {
        return this.bea;
    }

    public String m() {
        return this.n;
    }

    public String n() {
        return this.o;
    }

    public boolean o() {
        return this.p;
    }

    public com.ss.android.socialbase.downloader.notification.a Df() {
        return this.bed;
    }

    public com.ss.android.socialbase.downloader.downloader.i Dg() {
        return this.beb;
    }

    public boolean r() {
        return this.t;
    }

    public boolean s() {
        return this.u;
    }

    public String t() {
        return this.v;
    }

    public String u() {
        return this.w;
    }

    public boolean v() {
        return this.y;
    }

    public boolean w() {
        return this.z;
    }

    public boolean x() {
        return this.A;
    }

    public r Dh() {
        return this.bec;
    }

    public int Di() {
        return this.E;
    }

    public int A() {
        return this.F;
    }

    public boolean B() {
        return this.B;
    }

    public boolean C() {
        return this.C;
    }

    public boolean D() {
        return this.G;
    }

    public com.ss.android.socialbase.downloader.a.g Dj() {
        return this.bee;
    }

    public boolean F() {
        return this.x;
    }

    public String G() {
        return this.e;
    }

    public ae Dk() {
        return this.bef;
    }

    public t Dl() {
        return this.beg;
    }

    public com.ss.android.socialbase.appdownloader.b.e Dm() {
        return this.beh;
    }

    public w Dn() {
        return this.bei;
    }

    public com.ss.android.socialbase.downloader.c.c Do() {
        return this.bej;
    }

    public boolean M() {
        return this.bek;
    }

    public e dT(String str) {
        this.d = str;
        return this;
    }

    public e dU(String str) {
        this.e = str;
        return this;
    }

    public e dV(String str) {
        this.f = str;
        return this;
    }

    public e B(List<com.ss.android.socialbase.downloader.f.e> list) {
        this.g = list;
        return this;
    }

    public e bO(boolean z) {
        this.h = z;
        return this;
    }

    public e bP(boolean z) {
        this.i = z;
        return this;
    }

    public e bQ(boolean z) {
        this.k = z;
        return this;
    }

    public e a(ac acVar) {
        this.bdZ = acVar;
        return this;
    }

    public e dW(String str) {
        this.n = str;
        return this;
    }

    public e dX(String str) {
        this.o = str;
        return this;
    }

    public e bR(boolean z) {
        this.p = z;
        return this;
    }

    public e a(com.ss.android.socialbase.downloader.downloader.i iVar) {
        this.beb = iVar;
        return this;
    }

    public e bS(boolean z) {
        this.t = z;
        return this;
    }

    public e bT(boolean z) {
        this.u = z;
        return this;
    }

    public e dY(String str) {
        this.v = str;
        return this;
    }

    public e dZ(String str) {
        this.w = str;
        return this;
    }

    public e bU(boolean z) {
        this.y = z;
        return this;
    }

    public e bV(boolean z) {
        this.z = z;
        return this;
    }

    public e bW(boolean z) {
        this.A = z;
        return this;
    }

    public e bX(boolean z) {
        this.B = z;
        return this;
    }

    public e bY(boolean z) {
        this.C = z;
        return this;
    }

    public e gA(int i) {
        this.E = i;
        return this;
    }

    public e gB(int i) {
        this.F = i;
        return this;
    }

    public e bZ(boolean z) {
        this.G = z;
        return this;
    }

    public e a(com.ss.android.socialbase.downloader.a.g gVar) {
        this.bee = gVar;
        return this;
    }

    public e ca(boolean z) {
        this.x = z;
        return this;
    }

    public e a(w wVar) {
        this.bei = wVar;
        return this;
    }
}
