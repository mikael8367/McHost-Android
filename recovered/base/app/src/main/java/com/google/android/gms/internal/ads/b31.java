package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b31 implements u21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f6449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nz0 f6450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a41 f6453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c31 f6454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6455h;

    public b31(Context context, ExecutorService executorService, bz0 bz0Var, nz0 nz0Var, a41 a41Var, c31 c31Var) {
        this.f6448a = context;
        this.f6449b = executorService;
        this.f6450c = nz0Var;
        this.f6453f = a41Var;
        this.f6454g = c31Var;
        this.f6451d = bz0Var.U();
        int iN = bz0Var.N();
        if (iN == 1) {
            np1.a();
            throw null;
        }
        this.f6455h = hf1.n(iN - 2);
        this.f6452e = bz0Var.a0().B();
    }

    public static f01 a(int i4) {
        e01 e01VarC = f01.C();
        e01VarC.h(i4);
        return (f01) e01VarC.e();
    }

    @Override // com.google.android.gms.internal.ads.u21
    public final ListenableFuture zza() {
        int i4;
        eh ehVarZ = fh.z();
        byte[] bArrS = s80.s();
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT = qo1.t(bArrS, 0, bArrS.length);
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).A(oo1VarT);
        long j = Build.VERSION.SDK_INT;
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).B(j);
        String str = Build.MODEL;
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).C(str);
        Context context = this.f6448a;
        String packageName = context.getPackageName();
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).D(packageName);
        try {
            i4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i4 = -1;
        }
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).E(i4);
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).F(this.f6451d);
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).G(3);
        ehVarZ.c();
        ((fh) ehVarZ.f6964b).H(this.f6455h);
        byte[] bArrB = ((fh) ehVarZ.e()).b();
        h81 h81Var = j81.f9321e;
        if (h81Var.f9324b != null) {
            h81Var = new h81(h81Var.f9323a, (Character) null);
        }
        String strG = h81Var.g(bArrB.length, bArrB);
        nz0 nz0Var = this.f6450c;
        nz0Var.getClass();
        final int i10 = 2;
        r91 r91VarV = r41.V(ga1.s(cf.nh.i(new hx0(nz0Var, Uri.parse(this.f6452e).buildUpon().appendQueryParameter("aspq", strG).build().toString(), false, (String) null, new byte[0]))), new y41(this) { // from class: com.google.android.gms.internal.ads.z21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b31 f15532b;

            {
                this.f15532b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                f01 f01VarA;
                switch (i10) {
                    case 0:
                        this.f15532b.f6453f.b(20007);
                        return b31.a(13);
                    case 1:
                        this.f15532b.f6453f.b(20008);
                        return b31.a(13);
                    default:
                        mz0 mz0Var = (mz0) obj;
                        b31 b31Var = this.f15532b;
                        a41 a41Var = b31Var.f6453f;
                        if (mz0Var.f10725a != 200) {
                            a41Var.c(20003, new String(s80.s(), StandardCharsets.UTF_8));
                            return b31.a(7);
                        }
                        try {
                            String str2 = new String(mz0Var.f10726b);
                            if (TextUtils.isEmpty(str2)) {
                                a41Var.b(20004);
                                f01VarA = b31.a(8);
                            } else {
                                gh ghVarB = gh.B(s80.B(str2, true), yo1.a());
                                if (!ghVarB.z().B() || !ghVarB.z().z()) {
                                    a41Var.b(20004);
                                    f01VarA = b31.a(8);
                                } else if (b31Var.f6454g.a(ghVarB)) {
                                    e01 e01VarC = f01.C();
                                    g01 g01VarF = h01.F();
                                    ph phVarA = ghVarB.z().A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).I(phVarA);
                                    List listA = ghVarB.A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).K((jp1) listA);
                                    h01 h01Var = (h01) g01VarF.e();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).D(h01Var);
                                    qo1 qo1VarC = ghVarB.z().C();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).E(qo1VarC);
                                    e01VarC.h(2);
                                    f01VarA = (f01) e01VarC.e();
                                } else {
                                    a41Var.b(20006);
                                    f01VarA = b31.a(12);
                                }
                            }
                            return f01VarA;
                        } catch (Throwable th2) {
                            a41Var.d(20005, th2);
                            return b31.a(6);
                        }
                }
            }
        }, this.f6449b);
        final int i11 = 0;
        y41 y41Var = new y41(this) { // from class: com.google.android.gms.internal.ads.z21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b31 f15532b;

            {
                this.f15532b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                f01 f01VarA;
                switch (i11) {
                    case 0:
                        this.f15532b.f6453f.b(20007);
                        return b31.a(13);
                    case 1:
                        this.f15532b.f6453f.b(20008);
                        return b31.a(13);
                    default:
                        mz0 mz0Var = (mz0) obj;
                        b31 b31Var = this.f15532b;
                        a41 a41Var = b31Var.f6453f;
                        if (mz0Var.f10725a != 200) {
                            a41Var.c(20003, new String(s80.s(), StandardCharsets.UTF_8));
                            return b31.a(7);
                        }
                        try {
                            String str2 = new String(mz0Var.f10726b);
                            if (TextUtils.isEmpty(str2)) {
                                a41Var.b(20004);
                                f01VarA = b31.a(8);
                            } else {
                                gh ghVarB = gh.B(s80.B(str2, true), yo1.a());
                                if (!ghVarB.z().B() || !ghVarB.z().z()) {
                                    a41Var.b(20004);
                                    f01VarA = b31.a(8);
                                } else if (b31Var.f6454g.a(ghVarB)) {
                                    e01 e01VarC = f01.C();
                                    g01 g01VarF = h01.F();
                                    ph phVarA = ghVarB.z().A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).I(phVarA);
                                    List listA = ghVarB.A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).K((jp1) listA);
                                    h01 h01Var = (h01) g01VarF.e();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).D(h01Var);
                                    qo1 qo1VarC = ghVarB.z().C();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).E(qo1VarC);
                                    e01VarC.h(2);
                                    f01VarA = (f01) e01VarC.e();
                                } else {
                                    a41Var.b(20006);
                                    f01VarA = b31.a(12);
                                }
                            }
                            return f01VarA;
                        } catch (Throwable th2) {
                            a41Var.d(20005, th2);
                            return b31.a(6);
                        }
                }
            }
        };
        da1 da1Var = da1.f7227a;
        final int i12 = 1;
        x81 x81VarN = r41.N(r41.N(r91VarV, UnknownHostException.class, y41Var, da1Var), SocketException.class, new y41(this) { // from class: com.google.android.gms.internal.ads.z21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b31 f15532b;

            {
                this.f15532b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                f01 f01VarA;
                switch (i12) {
                    case 0:
                        this.f15532b.f6453f.b(20007);
                        return b31.a(13);
                    case 1:
                        this.f15532b.f6453f.b(20008);
                        return b31.a(13);
                    default:
                        mz0 mz0Var = (mz0) obj;
                        b31 b31Var = this.f15532b;
                        a41 a41Var = b31Var.f6453f;
                        if (mz0Var.f10725a != 200) {
                            a41Var.c(20003, new String(s80.s(), StandardCharsets.UTF_8));
                            return b31.a(7);
                        }
                        try {
                            String str2 = new String(mz0Var.f10726b);
                            if (TextUtils.isEmpty(str2)) {
                                a41Var.b(20004);
                                f01VarA = b31.a(8);
                            } else {
                                gh ghVarB = gh.B(s80.B(str2, true), yo1.a());
                                if (!ghVarB.z().B() || !ghVarB.z().z()) {
                                    a41Var.b(20004);
                                    f01VarA = b31.a(8);
                                } else if (b31Var.f6454g.a(ghVarB)) {
                                    e01 e01VarC = f01.C();
                                    g01 g01VarF = h01.F();
                                    ph phVarA = ghVarB.z().A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).I(phVarA);
                                    List listA = ghVarB.A();
                                    g01VarF.c();
                                    ((h01) g01VarF.f6964b).K((jp1) listA);
                                    h01 h01Var = (h01) g01VarF.e();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).D(h01Var);
                                    qo1 qo1VarC = ghVarB.z().C();
                                    e01VarC.c();
                                    ((f01) e01VarC.f6964b).E(qo1VarC);
                                    e01VarC.h(2);
                                    f01VarA = (f01) e01VarC.e();
                                } else {
                                    a41Var.b(20006);
                                    f01VarA = b31.a(12);
                                }
                            }
                            return f01VarA;
                        } catch (Throwable th2) {
                            a41Var.d(20005, th2);
                            return b31.a(6);
                        }
                }
            }
        }, da1Var);
        this.f6453f.e(20002, x81VarN);
        return x81VarN;
    }
}
