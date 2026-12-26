package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class th implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f13255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13256c;

    public /* synthetic */ th(IBinder iBinder, String str, int i4) {
        this.f13254a = i4;
        this.f13255b = iBinder;
        this.f13256c = str;
    }

    public void B0(Parcel parcel, int i4) {
        try {
            this.f13255b.transact(i4, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public void E0(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f13255b.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public void G1(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f13255b.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public void J0(Parcel parcel) {
        try {
            this.f13255b.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public Parcel M() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f13256c);
        return parcelObtain;
    }

    public void M1(Parcel parcel, int i4) {
        try {
            this.f13255b.transact(i4, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public void O3(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f13255b.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public void Z(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f13255b.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f13254a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return this.f13255b;
    }

    public Parcel g1() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f13256c);
        return parcelObtain;
    }

    public void h4(Parcel parcel, int i4) {
        try {
            this.f13255b.transact(i4, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public Parcel i0(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f13255b.transact(i4, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    public void m(Parcel parcel, int i4) {
        try {
            this.f13255b.transact(i4, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public Parcel m0(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f13255b.transact(i4, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    public Parcel n2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f13256c);
        return parcelObtain;
    }

    public Parcel t2(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f13255b.transact(i4, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    public Parcel u0() {
        switch (this.f13254a) {
            case 1:
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(this.f13256c);
                return parcelObtain;
            case 6:
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(this.f13256c);
                return parcelObtain2;
            default:
                Parcel parcelObtain3 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken(this.f13256c);
                return parcelObtain3;
        }
    }

    public Parcel z1(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f13255b.transact(i4, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }
}
