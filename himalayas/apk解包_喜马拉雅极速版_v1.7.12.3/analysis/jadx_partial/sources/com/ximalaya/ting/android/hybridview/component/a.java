package com.ximalaya.ting.android.hybridview.component;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.hybridview.a.b;
import com.ximalaya.ting.android.hybridview.a.b.g;
import com.ximalaya.ting.android.hybridview.a.b.l;
import com.ximalaya.ting.android.hybridview.a.d;
import com.ximalaya.ting.android.hybridview.ac;
import com.ximalaya.ting.android.hybridview.f;
import com.ximalaya.ting.android.hybridview.h.h;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private b cGk = b.ajv();
    private Handler handler;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.component.a$a, reason: collision with other inner class name */
    public interface InterfaceC0269a {
        void a(Component component, CompPage compPage, int i, int i2, long j, long j2);
    }

    public void a(String str, final String str2, final InterfaceC0269a interfaceC0269a) {
        CompPage compPage;
        Component componentKH;
        this.handler = new Handler(Looper.getMainLooper());
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("compid or comppage is null");
        }
        if (f.isDebug() && (componentKH = this.cGk.kH(str)) != null) {
            interfaceC0269a.a(componentKH, componentKH.kO(str2), 1, -1, -1L, -1L);
            return;
        }
        Component componentKD = this.cGk.kD(str);
        Component componentKF = this.cGk.kF(str);
        Component componentKG = this.cGk.kG(str);
        Component component = null;
        if (this.cGk.kz(str)) {
            Log.i("srcomp", "组件已经打开过!");
            Component componentKA = this.cGk.kA(str);
            CompPage compPageKO = componentKA.kO(str2);
            if (compPageKO == null) {
                Log.i("srcomp", "page 页面丢失!");
                interfaceC0269a.a(componentKA, compPageKO, 8, -1, -1L, -1L);
                return;
            } else if (!compPageKO.ajS() || !componentKA.ajS()) {
                Log.i("srcomp", "page或者comp 文件损坏了，删除本地组件，重新下载组件包！");
                this.cGk.kE(str);
            } else {
                Log.i("srcomp", "page 页面存在直接进入！");
                interfaceC0269a.a(componentKA, compPageKO, 1, -1, -1L, -1L);
                return;
            }
        } else {
            if (componentKF != null && !componentKF.equals(componentKD)) {
                if (componentKD != null && !componentKF.ajX()) {
                    CompPage compPageKO2 = componentKD.kO(str2);
                    if (compPageKO2 == null) {
                        interfaceC0269a.a(null, null, 2, 0, 0L, 0L);
                    } else {
                        if (componentKD.ajS() && compPageKO2.ajS()) {
                            Log.i("srcomp", "有历史版本可以直接进入历史版本!");
                            interfaceC0269a.a(componentKD, compPageKO2, WXMediaMessage.TITLE_LENGTH_LIMIT, 0, 0L, 0L);
                        }
                        component = componentKD;
                        compPage = compPageKO2;
                    }
                    componentKD = null;
                    compPageKO2 = null;
                    component = componentKD;
                    compPage = compPageKO2;
                } else {
                    interfaceC0269a.a(null, null, 2, 0, 0L, 0L);
                }
                a(str, str2, interfaceC0269a, component, compPage);
            }
            if (componentKD != null) {
                Log.i("srcomp", "组件没有打开过且没有正在同步操作!");
                CompPage compPageKO3 = componentKD.kO(str2);
                if (compPageKO3 == null) {
                    Log.i("srcomp", "组件没有打开过 组件本地存在，page丢失,删除组件包重新下载");
                    this.cGk.kE(str);
                } else if (!compPageKO3.ajS() || !componentKD.ajS()) {
                    Log.i("srcomp", "page或者comp 文件损坏了，删除本地组件，重新下载组件包！");
                    this.cGk.kE(str);
                } else {
                    if (f.isDebug()) {
                        Log.i("srcomp", "组件本地存在，直接进入组件" + compPageKO3.ajP());
                    }
                    this.cGk.kB(str);
                    interfaceC0269a.a(componentKD, compPageKO3, 1, -1, -1L, -1L);
                    return;
                }
            } else if (componentKG != null) {
                b.ajv().a(str, new d.a() { // from class: com.ximalaya.ting.android.hybridview.component.a.1
                    @Override // com.ximalaya.ting.android.hybridview.a.d.a
                    public void b(String str3, int i, long j, long j2) {
                    }

                    @Override // com.ximalaya.ting.android.hybridview.a.d.a
                    public void a(String str3, boolean z, l lVar) {
                        Component componentKD2;
                        CompPage compPageKO4;
                        if (!z || (componentKD2 = a.this.cGk.kD(str3)) == null || (compPageKO4 = componentKD2.kO(str2)) == null || !compPageKO4.ajS()) {
                            a.this.a(str3, str2, interfaceC0269a, null, null);
                        } else {
                            a.this.cGk.kB(str3);
                            interfaceC0269a.a(componentKD2, compPageKO4, 1, -1, -1L, -1L);
                        }
                    }
                });
                return;
            }
        }
        compPage = null;
        a(str, str2, interfaceC0269a, component, compPage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final String str2, final InterfaceC0269a interfaceC0269a, final Component component, final CompPage compPage) {
        if (b.ajv().kF(str) != null) {
            b(str, str2, interfaceC0269a, component, compPage);
        } else {
            com.ximalaya.ting.android.hybridview.b.a(new ac() { // from class: com.ximalaya.ting.android.hybridview.component.a.2
                @Override // com.ximalaya.ting.android.hybridview.ac
                public void at(List<Component> list) {
                    b.ajv().au(list);
                    interfaceC0269a.a(null, null, 4, 0, 0L, 0L);
                    a.this.b(str, str2, interfaceC0269a, component, compPage);
                }

                @Override // com.ximalaya.ting.android.hybridview.ac
                public void G(int i, String str3) {
                    Log.i("srcomp", "同步失败了");
                    Component component2 = component;
                    if (component2 != null && compPage != null && component2.ajS() && compPage.ajS()) {
                        interfaceC0269a.a(component, compPage, WXMediaMessage.THUMB_LENGTH_LIMIT, -1, -1L, -1L);
                    } else {
                        interfaceC0269a.a(null, null, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, -1, -1L, -1L);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, final String str2, final InterfaceC0269a interfaceC0269a, final Component component, final CompPage compPage) {
        Component componentKF = b.ajv().kF(str);
        if (componentKF == null) {
            interfaceC0269a.a(null, null, 32, -1, -1L, -1L);
        }
        g.ajJ().a(componentKF, new d.a() { // from class: com.ximalaya.ting.android.hybridview.component.a.3
            @Override // com.ximalaya.ting.android.hybridview.a.d.a
            public void b(String str3, final int i, final long j, final long j2) {
                Log.i("srcomp", "compId: " + str3 + " 进度同步: progress:" + i + " totalBytes:" + j2);
                h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.component.a.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        interfaceC0269a.a(null, null, 2, i, j, j2);
                    }
                }, a.this.handler);
            }

            @Override // com.ximalaya.ting.android.hybridview.a.d.a
            public void a(String str3, boolean z, final l lVar) {
                if (z) {
                    final Component componentKD = a.this.cGk.kD(str3);
                    if (componentKD == null) {
                        Log.i("srcomp", "同步完成,返回成功，但未找到组件包");
                        h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.component.a.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                interfaceC0269a.a(null, null, 256, -1, -1L, -1L);
                            }
                        }, a.this.handler);
                        return;
                    }
                    final CompPage compPageKO = componentKD.kO(str2);
                    if (compPageKO == null) {
                        Log.i("srcomp", "同步完成,page 丢失");
                        h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.component.a.3.3
                            @Override // java.lang.Runnable
                            public void run() {
                                interfaceC0269a.a(null, null, 8, -1, -1L, -1L);
                            }
                        }, a.this.handler);
                        return;
                    } else {
                        Log.i("srcomp", "同步完成,page 正常");
                        a.this.cGk.kB(str3);
                        h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.component.a.3.4
                            @Override // java.lang.Runnable
                            public void run() {
                                interfaceC0269a.a(componentKD, compPageKO, 1, -1, -1L, -1L);
                            }
                        }, a.this.handler);
                        return;
                    }
                }
                h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.component.a.3.5
                    @Override // java.lang.Runnable
                    public void run() {
                        int i;
                        switch (lVar.ajL()) {
                            case 2:
                                i = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
                                break;
                            case 3:
                                Log.i("srcomp", "同步失败了，准备重试");
                                i = 16384;
                                break;
                            case 4:
                            case 5:
                                Log.i("srcomp", "同步失败了");
                                i = Message.MESSAGE_BASE;
                                break;
                            case 6:
                                i = 64;
                                break;
                            case 7:
                                i = 32;
                                break;
                            default:
                                Log.i("srcomp", "同步失败了 default");
                                i = 256;
                                break;
                        }
                        if (i != 16384 && component != null && compPage != null && component.ajS() && compPage.ajS()) {
                            interfaceC0269a.a(component, compPage, WXMediaMessage.THUMB_LENGTH_LIMIT, -1, -1L, -1L);
                        } else {
                            interfaceC0269a.a(null, null, i, -1, -1L, -1L);
                        }
                    }
                }, a.this.handler);
            }
        }, true);
    }
}
