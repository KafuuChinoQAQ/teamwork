package com.bytedance.sdk.a.d;

/* JADX INFO: loaded from: classes.dex */
public class h implements com.bytedance.sdk.a.g.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1275b;
    private int c;
    private final float d;

    public h() {
        this(2500, 1, 1.0f);
    }

    public h fh(int i) {
        this.f1274a = i;
        return this;
    }

    public h fi(int i) {
        this.c = i;
        return this;
    }

    public h(int i, int i2, float f) {
        this.f1274a = i;
        this.c = i2;
        this.d = f;
    }

    @Override // com.bytedance.sdk.a.g.e
    public int a() {
        return this.f1274a;
    }

    @Override // com.bytedance.sdk.a.g.e
    public int b() {
        return this.f1275b;
    }

    @Override // com.bytedance.sdk.a.g.e
    public void b(com.bytedance.sdk.a.f.a aVar) throws com.bytedance.sdk.a.f.a {
        this.f1275b++;
        int i = this.f1274a;
        this.f1274a = i + ((int) (i * this.d));
        if (!c()) {
            throw aVar;
        }
    }

    protected boolean c() {
        return this.f1275b <= this.c;
    }
}
