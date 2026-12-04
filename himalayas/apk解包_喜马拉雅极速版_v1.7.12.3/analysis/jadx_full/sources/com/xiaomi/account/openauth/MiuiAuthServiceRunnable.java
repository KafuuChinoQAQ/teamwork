package com.xiaomi.account.openauth;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import miui.net.IXiaomiAuthService;

/* JADX INFO: loaded from: classes.dex */
abstract class MiuiAuthServiceRunnable<V> extends XiaomiOAuthRunnable<V> implements ServiceConnection {
    private static final String ACTION_FOR_AUTH_SERVICE = "android.intent.action.XIAOMI_ACCOUNT_AUTHORIZE";
    private static final String PACKAGE_NAME_FOR_AUTH_SERVICE = "com.xiaomi.account";
    protected final Account account;
    private final Context context;
    protected final Bundle options;

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }

    protected abstract V talkWithMiuiV5(IXiaomiAuthService iXiaomiAuthService) throws RemoteException;

    protected abstract V talkWithMiuiV6(com.xiaomi.account.IXiaomiAuthService iXiaomiAuthService) throws RemoteException;

    static class NoMiuiAuthServiceException extends Exception {
        NoMiuiAuthServiceException() {
        }
    }

    MiuiAuthServiceRunnable(Context context, Account account, Bundle bundle) {
        this.context = context;
        this.account = account;
        this.options = bundle;
    }

    @Override // com.xiaomi.account.openauth.XiaomiOAuthRunnable
    public final void doRun() {
        if (this.context.bindService(getAuthServiceIntent(), this, 1)) {
            return;
        }
        this.context.unbindService(this);
        this.mFuture.setException(new NoMiuiAuthServiceException());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            try {
                try {
                    this.mFuture.set(talkWithMiuiV6(com.xiaomi.account.IXiaomiAuthService.Stub.asInterface(iBinder)));
                } catch (RemoteException e) {
                    this.mFuture.setException(e);
                } finally {
                    this.context.unbindService(this);
                }
            } catch (SecurityException unused) {
                this.mFuture.setException(new NoMiuiAuthServiceException());
            }
        } catch (SecurityException unused2) {
            this.mFuture.set(talkWithMiuiV5(IXiaomiAuthService.Stub.asInterface(iBinder)));
        }
    }

    private static Intent getAuthServiceIntent() {
        Intent intent = new Intent(ACTION_FOR_AUTH_SERVICE);
        if (Build.VERSION.SDK_INT >= 21) {
            intent.setPackage(PACKAGE_NAME_FOR_AUTH_SERVICE);
        }
        return intent;
    }
}
