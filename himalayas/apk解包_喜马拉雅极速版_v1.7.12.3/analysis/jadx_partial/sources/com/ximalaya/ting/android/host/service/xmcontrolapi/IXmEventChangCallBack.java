package com.ximalaya.ting.android.host.service.xmcontrolapi;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IXmEventChangCallBack extends IInterface {
    void d(String str, Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IXmEventChangCallBack {
        public Stub() {
            attachInterface(this, "com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack");
        }

        public static IXmEventChangCallBack x(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IXmEventChangCallBack)) {
                return (IXmEventChangCallBack) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack");
                d(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack");
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class a implements IXmEventChangCallBack {
            private IBinder mRemote;

            a(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack
            public void d(String str, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmEventChangCallBack");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
