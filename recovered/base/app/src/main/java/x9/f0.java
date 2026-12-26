package x9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.measurement.i6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends th implements h0 {
    public f0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 1);
    }

    @Override // x9.h0
    public final void B2(e eVar, g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, eVar);
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 12);
    }

    @Override // x9.h0
    public final void C0(long j, String str, String str2, String str3) {
        Parcel parcelU0 = u0();
        parcelU0.writeLong(j);
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        parcelU0.writeString(str3);
        E0(parcelU0, 10);
    }

    @Override // x9.h0
    public final String C1(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        Parcel parcelM0 = m0(parcelU0, 11);
        String string = parcelM0.readString();
        parcelM0.recycle();
        return string;
    }

    @Override // x9.h0
    public final void F3(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 25);
    }

    @Override // x9.h0
    public final void I2(Bundle bundle, g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, bundle);
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 19);
    }

    @Override // x9.h0
    public final void N0(c4 c4Var, g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, c4Var);
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 2);
    }

    @Override // x9.h0
    public final void O1(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 20);
    }

    @Override // x9.h0
    public final List P0(String str, String str2, boolean z2, g4 g4Var) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        ClassLoader classLoader = i6.f17318a;
        parcelU0.writeInt(z2 ? 1 : 0);
        i6.b(parcelU0, g4Var);
        Parcel parcelM0 = m0(parcelU0, 14);
        ArrayList arrayListCreateTypedArrayList = parcelM0.createTypedArrayList(c4.CREATOR);
        parcelM0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // x9.h0
    public final void P3(g4 g4Var, Bundle bundle, j0 j0Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        i6.b(parcelU0, bundle);
        i6.c(parcelU0, j0Var);
        E0(parcelU0, 31);
    }

    @Override // x9.h0
    public final void V0(u uVar, g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, uVar);
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 1);
    }

    @Override // x9.h0
    public final List V1(String str, String str2, g4 g4Var) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.b(parcelU0, g4Var);
        Parcel parcelM0 = m0(parcelU0, 16);
        ArrayList arrayListCreateTypedArrayList = parcelM0.createTypedArrayList(e.CREATOR);
        parcelM0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // x9.h0
    public final List W0(String str, String str2, String str3) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(null);
        parcelU0.writeString(str2);
        parcelU0.writeString(str3);
        Parcel parcelM0 = m0(parcelU0, 17);
        ArrayList arrayListCreateTypedArrayList = parcelM0.createTypedArrayList(e.CREATOR);
        parcelM0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // x9.h0
    public final void X0(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 18);
    }

    @Override // x9.h0
    public final void Y2(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 4);
    }

    @Override // x9.h0
    public final byte[] Z2(String str, u uVar) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, uVar);
        parcelU0.writeString(str);
        Parcel parcelM0 = m0(parcelU0, 9);
        byte[] bArrCreateByteArray = parcelM0.createByteArray();
        parcelM0.recycle();
        return bArrCreateByteArray;
    }

    @Override // x9.h0
    public final void a2(g4 g4Var, d dVar) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        i6.b(parcelU0, dVar);
        E0(parcelU0, 30);
    }

    @Override // x9.h0
    public final void c1(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 27);
    }

    @Override // x9.h0
    public final List d0(String str, String str2, String str3, boolean z2) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(null);
        parcelU0.writeString(str2);
        parcelU0.writeString(str3);
        ClassLoader classLoader = i6.f17318a;
        parcelU0.writeInt(z2 ? 1 : 0);
        Parcel parcelM0 = m0(parcelU0, 15);
        ArrayList arrayListCreateTypedArrayList = parcelM0.createTypedArrayList(c4.CREATOR);
        parcelM0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // x9.h0
    public final void d4(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 26);
    }

    @Override // x9.h0
    public final void g4(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        E0(parcelU0, 6);
    }

    @Override // x9.h0
    public final void n3(g4 g4Var, s3 s3Var, l0 l0Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        i6.b(parcelU0, s3Var);
        i6.c(parcelU0, l0Var);
        E0(parcelU0, 29);
    }

    @Override // x9.h0
    public final i x2(g4 g4Var) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, g4Var);
        Parcel parcelM0 = m0(parcelU0, 21);
        i iVar = (i) i6.a(parcelM0, i.CREATOR);
        parcelM0.recycle();
        return iVar;
    }
}
