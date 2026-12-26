package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sg extends bh {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final wy0 f12833k = new wy0(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vd f12834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f12835i;
    public final zq0 j;

    public sg(hg hgVar, zd zdVar, int i4, Context context, vd vdVar, zq0 zq0Var) {
        super(hgVar, "5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", zdVar, i4, 27);
        this.f12835i = context;
        this.f12834h = vdVar;
        this.j = zq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081 A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099 A[Catch: all -> 0x003e, InterruptedException | ExecutionException -> 0x00bf, TryCatch #1 {InterruptedException | ExecutionException -> 0x00bf, blocks: (B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e), top: B:81:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009e A[Catch: all -> 0x003e, InterruptedException | ExecutionException -> 0x00bf, TryCatch #1 {InterruptedException | ExecutionException -> 0x00bf, blocks: (B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e), top: B:81:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4 A[Catch: all -> 0x003e, InterruptedException | ExecutionException -> 0x00bf, TryCatch #1 {InterruptedException | ExecutionException -> 0x00bf, blocks: (B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e), top: B:81:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9 A[Catch: all -> 0x003e, InterruptedException | ExecutionException -> 0x00bf, TryCatch #1 {InterruptedException | ExecutionException -> 0x00bf, blocks: (B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e), top: B:81:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001d, B:14:0x0029, B:16:0x0033, B:64:0x00e7, B:65:0x00ed, B:21:0x0041, B:23:0x0047, B:63:0x00e4, B:24:0x004d, B:26:0x0075, B:28:0x007b, B:30:0x0081, B:33:0x0089, B:39:0x0095, B:41:0x0099, B:45:0x00a4, B:47:0x00ab, B:46:0x00a9, B:48:0x00ae, B:50:0x00b4, B:52:0x00ba, B:42:0x009e, B:55:0x00c0, B:57:0x00d5, B:61:0x00de), top: B:83:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        v7.r rVar;
        Boolean bool;
        String strA0;
        String str;
        bf bfVarC;
        hg hgVar;
        boolean z2;
        dl0 dl0Var;
        Object obj;
        ne neVarB;
        Future future;
        bf bfVar;
        Context context = this.f12835i;
        AtomicReference atomicReferenceE = f12833k.e(context.getPackageName());
        synchronized (atomicReferenceE) {
            try {
                bf bfVar2 = (bf) atomicReferenceE.get();
                if (bfVar2 != null) {
                    String str2 = bfVar2.f6553o0;
                    char[] cArr = jg.f9393a;
                    if ((str2 == null || str2.isEmpty()) || bfVar2.f6553o0.equals("E") || bfVar2.f6553o0.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                        char[] cArr2 = jg.f9393a;
                        if (this.j != null) {
                            bfVarC = c();
                        } else {
                            Boolean boolValueOf = Boolean.valueOf(!this.f12834h.z());
                            ul ulVar = yl.f15293y3;
                            rVar = v7.r.f34166e;
                            bool = (Boolean) rVar.f34169c.a(ulVar);
                            if (((Boolean) rVar.f34169c.a(yl.x3)).booleanValue()) {
                                strA0 = b();
                            } else {
                                strA0 = null;
                            }
                            if (bool.booleanValue()) {
                                hgVar = this.f6566a;
                                if (hgVar.f8646l) {
                                    if (strA0 != null || strA0.isEmpty()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        try {
                                            dl0Var = hgVar.j;
                                            if (dl0Var != null) {
                                                obj = (db1) dl0Var.f7314b;
                                            } else {
                                                obj = hgVar.f8644i;
                                            }
                                            if (obj != null) {
                                                if (dl0Var != null) {
                                                    future = (db1) dl0Var.f7314b;
                                                } else {
                                                    future = hgVar.f8644i;
                                                }
                                                future.get();
                                            }
                                            neVarB = hgVar.b();
                                            if (neVarB == null && neVarB.z0()) {
                                                strA0 = neVarB.A0();
                                            } else {
                                                strA0 = null;
                                            }
                                        } catch (InterruptedException | ExecutionException unused) {
                                        }
                                    }
                                }
                            }
                            bf bfVar3 = new bf((String) this.f6570e.invoke(null, context, boolValueOf, strA0));
                            str = bfVar3.f6553o0;
                            if (!(str != null || str.isEmpty())) {
                                str.equals("E");
                            }
                            bfVarC = bfVar3;
                        }
                        atomicReferenceE.set(bfVarC);
                    }
                } else {
                    char[] cArr3 = jg.f9393a;
                    if (this.j != null) {
                        bfVarC = c();
                    } else {
                        Boolean boolValueOf2 = Boolean.valueOf(!this.f12834h.z());
                        ul ulVar2 = yl.f15293y3;
                        rVar = v7.r.f34166e;
                        bool = (Boolean) rVar.f34169c.a(ulVar2);
                        if (((Boolean) rVar.f34169c.a(yl.x3)).booleanValue()) {
                            strA0 = b();
                        } else {
                            strA0 = null;
                        }
                        if (bool.booleanValue()) {
                            hgVar = this.f6566a;
                            if (hgVar.f8646l) {
                                if (strA0 != null) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    dl0Var = hgVar.j;
                                    if (dl0Var != null) {
                                        obj = (db1) dl0Var.f7314b;
                                    } else {
                                        obj = hgVar.f8644i;
                                    }
                                    if (obj != null) {
                                        if (dl0Var != null) {
                                            future = (db1) dl0Var.f7314b;
                                        } else {
                                            future = hgVar.f8644i;
                                        }
                                        future.get();
                                    }
                                    neVarB = hgVar.b();
                                    if (neVarB == null) {
                                        strA0 = null;
                                    } else {
                                        strA0 = null;
                                    }
                                }
                            }
                        }
                        bf bfVar4 = new bf((String) this.f6570e.invoke(null, context, boolValueOf2, strA0));
                        str = bfVar4.f6553o0;
                        if (!(str != null || str.isEmpty())) {
                            str.equals("E");
                        }
                        bfVarC = bfVar4;
                    }
                    atomicReferenceE.set(bfVarC);
                }
                bfVar = (bf) atomicReferenceE.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            if (bfVar != null) {
                try {
                    String str3 = bfVar.f6553o0;
                    zdVar.c();
                    ((ne) zdVar.f6964b).A(str3);
                    long j = bfVar.f6554p0;
                    zdVar.c();
                    ((ne) zdVar.f6964b).G(j);
                    String str4 = bfVar.f6555q0;
                    zdVar.c();
                    ((ne) zdVar.f6964b).F(str4);
                    String str5 = bfVar.f6556r0;
                    zdVar.c();
                    ((ne) zdVar.f6964b).P(str5);
                    String str6 = bfVar.f6557s0;
                    zdVar.c();
                    ((ne) zdVar.f6964b).Q(str6);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final String b() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            ul ulVar = yl.f15310z3;
            v7.r rVar = v7.r.f34166e;
            byte[] bArrA = jg.a((String) rVar.f34169c.a(ulVar));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrA)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(jg.a((String) rVar.f34169c.a(yl.A3)))));
            }
            Context context = this.f12835i;
            String packageName = context.getPackageName();
            ExecutorService executorService = this.f6566a.f8637b;
            return r41.h(context, packageName, arrayList);
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    public final bf c() {
        String str;
        db1 db1Var;
        ul ulVar = yl.N3;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        int iIntValue = ((Integer) wlVar.a(ulVar)).intValue();
        vd vdVar = this.f12834h;
        int iA = (iIntValue <= 0 || ((Integer) wlVar2.a(ulVar)).intValue() >= vdVar.A()) ? vdVar.A() : ((Integer) wlVar2.a(ulVar)).intValue();
        bf bfVar = new bf((String) this.f6570e.invoke(null, this.f12835i, Boolean.FALSE, ""));
        zq0 zq0Var = this.j;
        if (zq0Var == null || (db1Var = (db1) zq0Var.f15752b) == null) {
            str = "E";
        } else {
            try {
                str = (String) db1Var.get(iA, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        bfVar.f6553o0 = str;
        return bfVar;
    }
}
