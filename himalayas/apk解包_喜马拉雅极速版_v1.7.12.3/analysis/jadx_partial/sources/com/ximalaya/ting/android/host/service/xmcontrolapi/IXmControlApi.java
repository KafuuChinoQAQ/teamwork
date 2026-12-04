package com.ximalaya.ting.android.host.service.xmcontrolapi;

import android.os.Binder;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface IXmControlApi extends IInterface {
    Bundle Zi() throws RemoteException;

    void a(IXmPlayStatusChangeCallBack iXmPlayStatusChangeCallBack) throws RemoteException;

    void a(String str, Bundle bundle, IXmApiCallback iXmApiCallback) throws RemoteException;

    void a(List<String> list, IXmEventChangCallBack iXmEventChangCallBack) throws RemoteException;

    void b(IXmPlayStatusChangeCallBack iXmPlayStatusChangeCallBack) throws RemoteException;

    void b(List<String> list, IXmEventChangCallBack iXmEventChangCallBack) throws RemoteException;

    Bundle c(String str, Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IXmControlApi {
        public Stub() {
            attachInterface(this, "com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    Bundle bundleZi = Zi();
                    parcel2.writeNoException();
                    if (bundleZi != null) {
                        parcel2.writeInt(1);
                        bundleZi.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    Bundle bundleC = c(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (bundleC != null) {
                        parcel2.writeInt(1);
                        bundleC.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 3:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    a(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, IXmApiCallback.Stub.w(parcel.readStrongBinder()));
                    return true;
                case 4:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    a(IXmPlayStatusChangeCallBack.Stub.y(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    b(IXmPlayStatusChangeCallBack.Stub.y(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    a(parcel.createStringArrayList(), IXmEventChangCallBack.Stub.x(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.ximalaya.ting.android.host.service.xmcontrolapi.IXmControlApi");
                    b(parcel.createStringArrayList(), IXmEventChangCallBack.Stub.x(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }
}
