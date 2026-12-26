package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ic {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ic f17333c = new ic(fc.f17177b, bc.A());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fc f17334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc f17335b;

    public ic(fc fcVar, bc bcVar) {
        fcVar.getClass();
        this.f17334a = fcVar;
        this.f17335b = bcVar;
    }

    public static ic a(uo1 uo1Var, boolean z2) throws r1 {
        fc fcVarA;
        int iE0 = uo1Var.e0();
        if (iE0 > 1) {
            throw new r1(x8.b.a(new StringBuilder(String.valueOf(iE0).length() + 44), "Unsupported version: ", iE0, ". Current version is: 1"));
        }
        uo1Var.e0();
        int iD = uo1Var.d(uo1Var.a0());
        x0 x0Var = x0.f17779a;
        int i4 = n0.f17470a;
        bc bcVarZ = bc.z(uo1Var, x0.f17780b);
        uo1Var.e(iD);
        dc dcVar = new dc();
        Inflater inflater = dcVar.f17121a;
        try {
            if (z2) {
                int iD2 = uo1Var.d(uo1Var.a0());
                int iG = uo1Var.g();
                try {
                    fcVarA = fc.a(uo1.n(new InflaterInputStream(new cc(dcVar, uo1Var), inflater, iG < 0 ? 4096 : Math.min(iG, CodedOutputStream.DEFAULT_BUFFER_SIZE)), CodedOutputStream.DEFAULT_BUFFER_SIZE));
                    inflater.reset();
                    if (uo1Var.g() != 0) {
                        throw new r1("Unexpected bytes remaining after FlagsBlob parsing.");
                    }
                    uo1Var.e(iD2);
                } catch (Throwable th2) {
                    inflater.reset();
                    throw th2;
                }
            } else {
                inflater.setInput(uo1Var.Z());
                try {
                    fcVarA = fc.a(uo1.n(new cc(dcVar, 0), CodedOutputStream.DEFAULT_BUFFER_SIZE));
                    inflater.reset();
                } catch (Throwable th3) {
                    inflater.reset();
                    throw th3;
                }
            }
            dcVar.close();
            return new ic(fcVarA, bcVarZ);
        } catch (Throwable th4) {
            try {
                dcVar.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }
}
