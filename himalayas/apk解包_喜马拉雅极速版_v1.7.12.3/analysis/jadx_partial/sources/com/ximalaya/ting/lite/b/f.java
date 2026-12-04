package com.ximalaya.ting.lite.b;

/* JADX INFO: loaded from: classes2.dex */
public interface f<Params, Progress, Result> {
    Result doInBackground(Params... paramsArr);

    void onPostExecute(Result result);

    void onPreExecute();
}
