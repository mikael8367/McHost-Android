package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends Binder implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1701a;

    public n(p pVar) {
        this.f1701a = pVar;
        attachInterface(this, d.f1579g);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i10) {
        String str = d.f1579g;
        if (i4 >= 1 && i4 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i4 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i4 != 1) {
            return super.onTransact(i4, parcel, parcel2, i10);
        }
        w0(parcel.createStringArray());
        return true;
    }

    @Override // androidx.room.d
    public final void w0(String[] tables) {
        kotlin.jvm.internal.m.f(tables, "tables");
        p pVar = this.f1701a;
        ug.e0.D(pVar.f1715d, null, null, new a0.j(tables, pVar, (ag.c) null, 3), 3);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
