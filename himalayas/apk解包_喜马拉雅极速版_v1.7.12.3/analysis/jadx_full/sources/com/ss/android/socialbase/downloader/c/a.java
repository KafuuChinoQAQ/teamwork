package com.ss.android.socialbase.downloader.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3249a = false;

    @Override // com.ss.android.socialbase.downloader.c.x
    public void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f3249a = true;
    }

    @Override // com.ss.android.socialbase.downloader.c.x
    public boolean a() {
        return this.f3249a;
    }
}
