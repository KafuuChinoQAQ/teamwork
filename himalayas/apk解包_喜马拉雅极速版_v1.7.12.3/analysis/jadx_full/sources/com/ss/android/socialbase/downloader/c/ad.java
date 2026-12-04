package com.ss.android.socialbase.downloader.c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ad extends IInterface {
    long bi(int i, int i2) throws RemoteException;

    public static abstract class a extends Binder implements ad {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
        }

        public static ad g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ad)) {
                return (ad) iInterfaceQueryLocalInterface;
            }
            return new C0134a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
            long jBi = bi(parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeLong(jBi);
            return true;
        }

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.c.ad$a$a, reason: collision with other inner class name */
        private static class C0134a implements ad {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f3251a;

            C0134a(IBinder iBinder) {
                this.f3251a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3251a;
            }

            @Override // com.ss.android.socialbase.downloader.c.ad
            public long bi(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f3251a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
