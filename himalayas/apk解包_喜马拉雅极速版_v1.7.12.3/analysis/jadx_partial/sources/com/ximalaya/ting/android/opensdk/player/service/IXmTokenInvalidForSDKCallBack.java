package com.ximalaya.ting.android.opensdk.player.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IXmTokenInvalidForSDKCallBack extends IInterface {
    void anl() throws RemoteException;

    public static abstract class Stub extends Binder implements IXmTokenInvalidForSDKCallBack {
        public Stub() {
            attachInterface(this, "com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack");
        }

        public static IXmTokenInvalidForSDKCallBack J(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IXmTokenInvalidForSDKCallBack)) {
                return (IXmTokenInvalidForSDKCallBack) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack");
            anl();
            parcel2.writeNoException();
            return true;
        }

        private static class a implements IXmTokenInvalidForSDKCallBack {
            private IBinder mRemote;

            a(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack
            public void anl() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ximalaya.ting.android.opensdk.player.service.IXmTokenInvalidForSDKCallBack");
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
