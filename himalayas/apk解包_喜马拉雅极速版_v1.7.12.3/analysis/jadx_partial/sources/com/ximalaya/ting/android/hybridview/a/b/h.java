package com.ximalaya.ting.android.hybridview.a.b;

import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.DebugComponent;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class h extends d {
    public h(Component component, com.ximalaya.ting.android.hybridview.a.d.a aVar, int i) {
        super(component, aVar, i);
    }

    @Override // com.ximalaya.ting.android.hybridview.a.b.d, java.util.concurrent.Callable
    /* JADX INFO: renamed from: ajH */
    public Boolean call() throws Exception {
        if (this.bNU instanceof DebugComponent) {
            com.ximalaya.ting.android.hybridview.h.b.x(new File(this.bNU.akd()));
            final boolean zBooleanValue = super.call().booleanValue();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.a.b.h.1
                @Override // java.lang.Runnable
                public void run() {
                    Object[] objArr = new Object[2];
                    objArr[0] = h.this.bNU.getID();
                    objArr[1] = zBooleanValue ? "成功" : "失败";
                    Toast.makeText(com.ximalaya.ting.android.hybridview.f.aiX(), String.format("测试包%1$s下载安装%2$s", objArr), 0).show();
                }
            });
            return Boolean.valueOf(zBooleanValue);
        }
        return super.call();
    }

    @Override // com.ximalaya.ting.android.hybridview.a.b.d
    protected boolean a(Component component, File file) throws Exception {
        if (this.bNU instanceof DebugComponent) {
            return true;
        }
        return super.a(component, file);
    }
}
