package com.ximalaya.ting.android.hybridview.a.b;

import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.hybridview.HybridView;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c<Component> implements i.a {
    public d(Component component, com.ximalaya.ting.android.hybridview.a.d.a aVar, int i) {
        super(component, aVar, i);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: ajH, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        boolean z;
        File fileA;
        boolean zA;
        l lVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(this.bNU.akc());
        com.ximalaya.ting.android.hybridview.a.b bVarAjv = com.ximalaya.ting.android.hybridview.a.b.ajv();
        Component componentKD = bVarAjv.kD(this.bNU.getID());
        boolean z2 = false;
        if (componentKD != null && componentKD.ajS() && (componentKD.equals(this.bNU) || componentKD.m(this.bNU))) {
            if (this.cGn != null) {
                this.cGn.a(this.bNU.getID(), true, new l(0));
            }
            return true;
        }
        if (this.bNU.ajS() && file.exists()) {
            bVarAjv.d(this.bNU);
            if (this.cGn != null) {
                this.cGn.a(this.bNU.getID(), true, new l(0));
            }
            return true;
        }
        i iVar = new i();
        File file2 = null;
        StringBuilder sb = null;
        long length = -1;
        int i = 3;
        boolean zA2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i <= 0) {
                z = z3;
                fileA = file2;
                zA = false;
                break;
            }
            if (file2 != null) {
                com.ximalaya.ting.android.hybridview.h.b.x(file2);
                fileA = null;
            } else {
                fileA = file2;
            }
            sb = new StringBuilder();
            try {
                fileA = iVar.a(this.bNU, this);
                zA2 = a(this.bNU, fileA);
                if (!zA2) {
                    sb.append("invalid md5！！！");
                }
                z4 = zA2;
            } catch (Exception e) {
                sb.append(e.getMessage());
                sb.append("\n");
                sb.append(Log.getStackTraceString(e));
                Log.e(HybridView.TAG, e.getMessage(), e);
                z4 = zA2;
            }
            z = fileA != null;
            length = fileA == null ? -1L : fileA.length();
            if (z && z4) {
                try {
                    zA = com.ximalaya.ting.android.hybridview.a.b.ajv().a(fileA, this.bNU);
                    break;
                } catch (com.ximalaya.ting.android.hybridview.a.a.d e2) {
                    new b(112);
                    sb.append(e2.getMessage());
                    sb.append("\n");
                    sb.append(Log.getStackTraceString(e2));
                    zA = false;
                    break;
                } catch (b e3) {
                    sb.append(e3.getMessage());
                    sb.append("\n");
                    sb.append(Log.getStackTraceString(e3));
                    zA = false;
                    break;
                } catch (IOException e4) {
                    new b(110);
                    sb.append(e4.getMessage());
                    sb.append("\n");
                    sb.append(Log.getStackTraceString(e4));
                    zA = false;
                    break;
                } catch (Exception e5) {
                    new b(110);
                    sb.append(e5.getMessage());
                    sb.append("\n");
                    sb.append(Log.getStackTraceString(e5));
                    zA = false;
                    break;
                }
            }
            i--;
            file2 = fileA;
            z3 = z;
            zA2 = z4;
        }
        if (z && z4 && zA) {
            z2 = true;
        }
        if (fileA != null) {
            com.ximalaya.ting.android.hybridview.h.b.x(fileA);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (z2) {
            lVar = new l(1);
        } else if (!z) {
            lVar = new l(2);
        } else if (!zA) {
            lVar = new l(4);
        } else {
            lVar = new l(5);
        }
        if (this.cGn != null) {
            this.cGn.a(this.bNU.getID(), z2, lVar);
        }
        HashMap map = new HashMap();
        map.put("compid", this.bNU.getID());
        map.put("compv", this.bNU.getVersion());
        map.put("compurl", this.bNU.getUrl());
        map.put("size", Long.valueOf(length));
        map.put("downsuc", Boolean.valueOf(z));
        map.put("verifysuc", Boolean.valueOf(z4));
        map.put("assemblesuc", Boolean.valueOf(zA));
        map.put("suc", Boolean.valueOf(z2));
        map.put("runloop", Long.valueOf(jCurrentTimeMillis2));
        map.put("jsv", com.ximalaya.ting.android.hybridview.b.aiR());
        if (!z2) {
            map.put("note", sb.toString());
        }
        com.ximalaya.ting.android.hybridview.g.b.akv().l("compdown", map);
        return Boolean.valueOf(z2);
    }

    @Override // com.ximalaya.ting.android.hybridview.a.b.i.a
    public void e(int i, long j, long j2) {
        if (this.cGn != null) {
            this.cGn.b(this.bNU.getID(), i, j, j2);
        }
    }

    protected boolean a(Component component, File file) throws Exception {
        if (file == null || component == null) {
            throw new IllegalArgumentException();
        }
        if (file.length() <= 0 || TextUtils.isEmpty(component.ajT())) {
            return false;
        }
        String strD = com.ximalaya.ting.android.hybridview.h.e.D(file);
        if (strD == null) {
            throw new Exception("fail to verify file:" + file.getAbsolutePath());
        }
        boolean zEquals = component.ajT().equals(strD);
        if (zEquals) {
            return zEquals;
        }
        Log.e(HybridView.TAG, "[down] fail to match " + component.getID() + " md5, " + strD + " / " + component.ajT());
        return zEquals;
    }
}
