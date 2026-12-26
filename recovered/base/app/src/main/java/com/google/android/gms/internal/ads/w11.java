package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f14032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u01 f14033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14035e;

    public w11(Context context, a41 a41Var, u01 u01Var, bz0 bz0Var) {
        this.f14031a = context;
        this.f14032b = a41Var;
        this.f14033c = u01Var;
        this.f14034d = bz0Var.U();
        this.f14035e = bz0Var.l0();
    }

    public final String a(long j) {
        boolean z2;
        String strEncodeToString = "E";
        Context context = this.f14031a;
        z31 z31VarA = this.f14032b.a(55);
        try {
            z31VarA.a();
            te teVarZ = ue.z();
            String str = this.f14034d;
            teVarZ.c();
            ((ue) teVarZ.f6964b).B(str);
            teVarZ.c();
            ((ue) teVarZ.f6964b).A("0.960507516");
            String packageName = context.getPackageName();
            teVarZ.c();
            ((ue) teVarZ.f6964b).D(packageName);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            teVarZ.c();
            ((ue) teVarZ.f6964b).C(jCurrentTimeMillis);
            long jCurrentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
            teVarZ.c();
            ((ue) teVarZ.f6964b).F(jCurrentTimeMillis2);
            if (this.f14035e) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] bArrDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(signatureArr[0].toByteArray());
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b10 : bArrDigest) {
                            String hexString = Integer.toHexString(b10 & 255);
                            if (hexString.length() == 1) {
                                sb2.append('0');
                            }
                            sb2.append(hexString);
                        }
                        strEncodeToString = Base64.encodeToString(sb2.toString().getBytes(StandardCharsets.UTF_8), 11);
                    }
                } catch (Exception unused) {
                }
                teVarZ.c();
                ((ue) teVarZ.f6964b).G(strEncodeToString);
            }
            try {
                long j10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                teVarZ.c();
                ((ue) teVarZ.f6964b).E(j10);
            } catch (PackageManager.NameNotFoundException unused2) {
                teVarZ.c();
                ((ue) teVarZ.f6964b).E(-1L);
            }
            u01 u01Var = this.f14033c;
            synchronized (u01Var) {
                z2 = u01Var.f13399d;
            }
            if (!z2) {
                u01Var.a();
            }
            ze zeVarD = u01Var.d(null, ((ue) teVarZ.e()).b());
            zeVarD.c();
            ((af) zeVarD.f6964b).C(5);
            zeVarD.c();
            ((af) zeVarD.f6964b).D(2);
            byte[] bArrB = ((af) zeVarD.e()).b();
            h81 h81Var = j81.f9321e;
            if (h81Var.f9324b != null) {
                h81Var = new h81(h81Var.f9323a, (Character) null);
            }
            String strG = h81Var.g(bArrB.length, bArrB);
            z31VarA.c();
            return strG;
        } catch (Throwable th2) {
            try {
                z31VarA.b(th2);
                throw th2;
            } catch (Throwable th3) {
                z31VarA.c();
                throw th3;
            }
        }
    }
}
