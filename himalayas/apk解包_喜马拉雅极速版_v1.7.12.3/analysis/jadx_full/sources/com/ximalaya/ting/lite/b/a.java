package com.ximalaya.ting.lite.b;

/* JADX INFO: loaded from: classes2.dex */
public class a<P, Progress, R> extends c<f<P, Progress, R>> implements f<P, Progress, R> {
    public a(f<P, Progress, R> fVar) {
        super(fVar);
    }

    @Override // com.ximalaya.ting.lite.b.f
    public void onPreExecute() {
        if (aBj() != null) {
            aBj().onPreExecute();
        }
    }

    @Override // com.ximalaya.ting.lite.b.f
    @SafeVarargs
    public final R doInBackground(P... pArr) {
        if (aBj() != null) {
            return aBj().doInBackground(pArr);
        }
        return null;
    }

    @Override // com.ximalaya.ting.lite.b.f
    public void onPostExecute(R r) {
        if (aBj() != null) {
            aBj().onPostExecute(r);
        }
    }
}
