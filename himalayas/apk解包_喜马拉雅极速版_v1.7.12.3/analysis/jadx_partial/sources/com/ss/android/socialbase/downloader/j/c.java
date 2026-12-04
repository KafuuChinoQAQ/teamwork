package com.ss.android.socialbase.downloader.j;

import android.util.SparseArray;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.l;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static void a(int i, SparseArray<ac> sparseArray, boolean z, com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (!z || sparseArray == null) {
            return;
        }
        try {
            synchronized (sparseArray) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ac acVar = sparseArray.get(sparseArray.keyAt(i2));
                    if (acVar != null) {
                        switch (i) {
                            case -7:
                                if (acVar instanceof l) {
                                    ((l) acVar).q(cVar);
                                }
                                break;
                            case -6:
                                acVar.p(cVar);
                                break;
                            case -5:
                            case -2:
                                acVar.i(cVar);
                                break;
                            case -4:
                                acVar.k(cVar);
                                break;
                            case -3:
                                acVar.j(cVar);
                                break;
                            case -1:
                                acVar.a(cVar, aVar);
                                break;
                            case 1:
                                acVar.a(cVar);
                                break;
                            case 2:
                                acVar.b(cVar);
                                break;
                            case 4:
                                acVar.h(cVar);
                                break;
                            case 5:
                                acVar.b(cVar, aVar);
                                break;
                            case 6:
                                acVar.o(cVar);
                                break;
                            case 7:
                                acVar.c(cVar, aVar);
                                break;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
