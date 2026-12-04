package com.xiaomi.push;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
class ck extends AsyncTask<String, Integer, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ch f4558a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    co f213a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4559b;

    public ck(co coVar, String str, String str2, ch chVar) {
        this.f214a = str;
        this.f4559b = str2;
        this.f213a = coVar;
        this.f4558a = chVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer doInBackground(String... strArr) {
        return Integer.valueOf(cl.a(this.f214a, this.f4559b, this.f4558a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        co coVar = this.f213a;
        if (coVar != null) {
            coVar.a(num, this.f4558a);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        co coVar = this.f213a;
        if (coVar != null) {
            coVar.a(1, this.f4558a);
        }
    }
}
