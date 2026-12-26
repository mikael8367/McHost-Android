package v8;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Log;
import cf.e1;
import cf.g1;
import com.google.android.gms.internal.ads.cb;
import com.google.android.gms.internal.ads.fb;
import com.google.android.gms.internal.ads.hb;
import com.google.android.gms.internal.ads.ij;
import com.google.android.gms.internal.ads.iq;
import com.google.android.gms.internal.ads.jq;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.kb;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.mq;
import com.google.android.gms.internal.ads.my;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.vf;
import com.google.android.gms.internal.ads.wv;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.measurement.dd;
import com.google.android.gms.internal.measurement.ed;
import com.google.android.gms.internal.measurement.hc;
import com.google.android.gms.internal.measurement.ib;
import com.google.android.gms.internal.measurement.ld;
import com.google.android.gms.internal.measurement.m6;
import com.google.android.gms.internal.measurement.xd;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import w8.w;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements cb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f34216c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f34218b;

    public j(Context context, int i4) {
        switch (i4) {
            case 2:
                this.f34217a = context;
                break;
            default:
                this.f34217a = context.getApplicationContext();
                break;
        }
    }

    public static j a(Context context) {
        z.h(context);
        synchronized (j.class) {
            if (f34216c == null) {
                m mVar = r.f34232a;
                synchronized (r.class) {
                    if (r.f34236e == null) {
                        r.f34236e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f34216c = new j(context, 0);
            }
        }
        return f34216c;
    }

    public static final boolean d(PackageInfo packageInfo, boolean z2) {
        p9.f fVar;
        int i4;
        if (packageInfo != null) {
            if (z2 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z2 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                p9.f fVar2 = z2 ? q.f34231c : q.f34230b;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    if (byteArray != null) {
                        p9.b bVar = p9.e.f29817b;
                        Object[] objArr = {byteArray};
                        v6.a.w(objArr, 1);
                        fVar = new p9.f(objArr, 1);
                    } else {
                        p9.b bVar2 = p9.e.f29817b;
                        fVar = p9.f.f29818e;
                    }
                } else {
                    if (i10 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        p9.b bVar3 = p9.e.f29817b;
                        fVar = p9.f.f29818e;
                    } else {
                        p9.b bVar4 = p9.e.f29817b;
                        Object[] objArrCopyOf = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length) {
                            byte[] byteArray2 = signingCertificateHistory[i11].toByteArray();
                            byteArray2.getClass();
                            int length2 = objArrCopyOf.length;
                            int i13 = i12 + 1;
                            if (i13 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i13 <= length2) {
                                i4 = length2;
                            } else {
                                i4 = (length2 >> 1) + length2 + 1;
                                if (i4 < i13) {
                                    int iHighestOneBit = Integer.highestOneBit(i12);
                                    i4 = iHighestOneBit + iHighestOneBit;
                                }
                                if (i4 < 0) {
                                    i4 = Integer.MAX_VALUE;
                                }
                            }
                            if (i4 > length2) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                            }
                            objArrCopyOf[i12] = byteArray2;
                            i11++;
                            i12 = i13;
                        }
                        fVar = i12 == 0 ? p9.f.f29818e : new p9.f(objArrCopyOf, i12);
                    }
                }
                if (fVar.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                p9.e eVarF = fVar.f();
                int size = eVarF.size();
                int i14 = 0;
                while (i14 < size) {
                    byte[] bArr = (byte[]) eVarF.get(i14);
                    p9.b bVarH = fVar2.listIterator(0);
                    do {
                        int i15 = i14 + 1;
                        if (!bVarH.hasNext()) {
                            i14 = i15;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) bVarH.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z2 ? e(packageInfo, q.f34229a) : e(packageInfo, q.f34229a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static n e(PackageInfo packageInfo, n... nVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            o oVar = new o(packageInfo.signatures[0].toByteArray());
            for (int i4 = 0; i4 < nVarArr.length; i4++) {
                if (nVarArr[i4].equals(oVar)) {
                    return nVarArr[i4];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    public boolean b(int i4) {
        u uVarB;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = ((Context) this.f34217a).getPackageManager().getPackagesForUid(i4);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            uVarB = u.b("no pkgs");
        } else {
            uVarB = null;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z.h(uVarB);
                    break;
                }
                String str = packagesForUid[i10];
                if (str == null) {
                    uVarB = u.b("null pkg");
                } else if (str.equals((String) this.f34218b)) {
                    uVarB = u.f34243d;
                } else {
                    m mVar = r.f34232a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            r.a();
                            boolean zZzg = ((w) r.f34234c).zzg();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zZzg) {
                                boolean zA = i.a((Context) this.f34217a);
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    z.h(r.f34236e);
                                    try {
                                        r.a();
                                        z.h(r.f34236e);
                                        Context context = (Context) e9.b.G1(e9.b.z1(new e9.b(r.f34236e)));
                                        try {
                                            w wVar = (w) r.f34234c;
                                            Parcel parcelU0 = wVar.u0();
                                            int i11 = p9.g.f29821a;
                                            parcelU0.writeInt(1);
                                            int iK = g1.K(parcelU0, 20293);
                                            g1.D(parcelU0, 1, str);
                                            g1.J(parcelU0, 2, 4);
                                            parcelU0.writeInt(zA ? 1 : 0);
                                            g1.J(parcelU0, 3, 4);
                                            parcelU0.writeInt(0);
                                            g1.y(parcelU0, 4, new e9.b(context));
                                            g1.J(parcelU0, 5, 4);
                                            parcelU0.writeInt(0);
                                            g1.J(parcelU0, 6, 4);
                                            parcelU0.writeInt(1);
                                            g1.J(parcelU0, 8, 4);
                                            parcelU0.writeInt(0);
                                            g1.L(parcelU0, iK);
                                            Parcel parcelI0 = wVar.i0(parcelU0, 6);
                                            s sVar = (s) p9.g.a(parcelI0, s.CREATOR);
                                            parcelI0.recycle();
                                            if (sVar.f34237a) {
                                                e1.M(sVar.f34240d);
                                                uVarB = new u(null, true, null);
                                            } else {
                                                String str2 = sVar.f34238b;
                                                PackageManager.NameNotFoundException nameNotFoundException = g1.I(sVar.f34239c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (str2 == null) {
                                                    str2 = "error checking package certificate";
                                                }
                                                e1.M(sVar.f34240d);
                                                g1.I(sVar.f34239c);
                                                uVarB = new u(str2, false, nameNotFoundException);
                                            }
                                        } catch (RemoteException e10) {
                                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                                            uVarB = u.c("module call", e10);
                                        }
                                    } catch (f9.a e11) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                                        uVarB = u.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th2) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th2;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = ((Context) this.f34217a).getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zA2 = i.a((Context) this.f34217a);
                                    if (packageInfo == null) {
                                        uVarB = u.b("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            uVarB = u.b("single cert required");
                                        } else {
                                            o oVar = new o(packageInfo.signatures[0].toByteArray());
                                            String str3 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                u uVarB2 = r.b(str3, oVar, zA2, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (uVarB2.f34244a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        u uVarB3 = r.b(str3, oVar, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (uVarB3.f34244a) {
                                                            uVarB = u.b("debuggable release cert app rejected");
                                                        }
                                                    } catch (Throwable th3) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th3;
                                                    }
                                                }
                                                uVarB = uVarB2;
                                            } catch (Throwable th4) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    if (uVarB.f34244a) {
                                        this.f34218b = str;
                                    }
                                } catch (PackageManager.NameNotFoundException e12) {
                                    uVarB = u.c("no pkg ".concat(str), e12);
                                }
                            }
                        } catch (Throwable th5) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th5;
                        }
                    } catch (RemoteException | f9.a e13) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e13);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (uVarB.f34244a) {
                        this.f34218b = str;
                    }
                }
                if (uVarB.f34244a) {
                    break;
                }
                i10++;
            }
        }
        if (!uVarB.f34244a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th6 = uVarB.f34246c;
            if (th6 != null) {
                Log.d("GoogleCertificatesRslt", uVarB.a(), th6);
            } else {
                Log.d("GoogleCertificatesRslt", uVarB.a());
            }
        }
        return uVarB.f34244a;
    }

    public ld c(final ib ibVar) {
        final dd ddVar = (dd) this.f34218b;
        dd ddVar2 = ld.j;
        if (ddVar != ddVar2) {
            m6 m6Var = ld.f17417i;
            m6Var.getClass();
            final hc hcVar = new hc();
            hcVar.f17281a = false;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) m6Var.f17458b;
            Context context = ibVar.f17325b;
            String str = ddVar.f17125d;
            if (str == null) {
                str = (String) ddVar.f17122a.apply(context);
                ddVar.f17125d = str;
            }
            ed edVar = (ed) concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.google.android.gms.internal.measurement.kd
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    ed edVar2 = new ed(new ld(ibVar, ddVar));
                    hcVar.f17281a = true;
                    return edVar2;
                }
            });
            if (hcVar.f17281a) {
                Context context2 = ibVar.f17325b;
                m6 m6Var2 = new m6(m6Var, 13);
                if (xd.f17797b == null) {
                    synchronized (xd.class) {
                        try {
                            if (xd.f17797b == null) {
                                if (!Objects.equals(context2.getPackageName(), "com.google.android.gms")) {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        context2.registerReceiver(new xd(0), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                                    } else {
                                        context2.registerReceiver(new xd(0), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                                    }
                                }
                                xd.f17797b = m6Var2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.f34217a = edVar.f17153a;
            this.f34218b = ddVar2;
        }
        return (ld) this.f34217a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0132  */
    /* JADX WARN: Code duplicated, block: B:35:0x0136  */
    /* JADX WARN: Code duplicated, block: B:38:0x013f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0147 A[LOOP:1: B:39:0x0144->B:41:0x0147, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x015d  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.cb
    public fb f(hb hbVar) throws kb {
        jq jqVar;
        jq jqVar2;
        String[] strArr;
        String[] strArr2;
        HashMap map;
        Map mapE = hbVar.e();
        int size = mapE.size();
        String[] strArr3 = new String[size];
        String[] strArr4 = new String[size];
        Object[] objArr = 0;
        int i4 = 0;
        for (Map.Entry entry : mapE.entrySet()) {
            strArr3[i4] = (String) entry.getKey();
            strArr4[i4] = (String) entry.getValue();
            i4++;
        }
        iq iqVar = new iq(hbVar.f8602c, strArr3, strArr4);
        u7.k kVar = u7.k.C;
        kVar.f33316k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            my myVar = new my();
            oa0 oa0Var = new oa0(20, (Object) this, (Object) myVar, (boolean) (objArr == true ? 1 : 0));
            vf vfVar = new vf(9, this, myVar);
            Context context = (Context) this.f34217a;
            Looper looperN = kVar.f33325t.n();
            int i10 = wv.f14329a;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            this.f34218b = new ij(context, looperN, 166, oa0Var, vfVar);
            ((ij) this.f34218b).c();
            mq mqVar = new mq(this, iqVar);
            jy jyVar = ky.f9963a;
            ListenableFuture listenableFutureR = r41.R(r41.T(myVar, mqVar, jyVar), ((Integer) v7.r.f34166e.f34169c.a(yl.H5)).intValue(), TimeUnit.MILLISECONDS, ky.f9966d);
            listenableFutureR.a(new com.google.android.gms.internal.ads.g(this, 16), jyVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) listenableFutureR.get();
            kVar.f33316k.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime2).length() + 32);
            sb2.append("Http assets remote cache took ");
            sb2.append(jElapsedRealtime2);
            sb2.append("ms");
            z7.z.k(sb2.toString());
            Parcelable.Creator<jq> creator = jq.CREATOR;
            if (parcelFileDescriptor != null) {
                DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
                try {
                    try {
                        int i11 = dataInputStream.readInt();
                        byte[] bArr = new byte[i11];
                        dataInputStream.readFully(bArr, 0, i11);
                        b9.b.d(dataInputStream);
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.unmarshall(bArr, 0, i11);
                            parcelObtain.setDataPosition(0);
                            jq jqVarCreateFromParcel = creator.createFromParcel(parcelObtain);
                            parcelObtain.recycle();
                            jqVar = jqVarCreateFromParcel;
                        } catch (Throwable th2) {
                            parcelObtain.recycle();
                            throw th2;
                        }
                    } catch (IOException e10) {
                        int i12 = z7.z.f37050b;
                        a8.m.d("Could not read from parcel file descriptor", e10);
                        b9.b.d(dataInputStream);
                        jqVar = null;
                        jqVar2 = jqVar;
                        if (jqVar2 == null) {
                            return null;
                        }
                        if (jqVar2.f9460a) {
                            throw new kb(jqVar2.f9461b);
                        }
                        strArr = jqVar2.f9464e;
                        strArr2 = jqVar2.f9465f;
                        if (strArr.length != strArr2.length) {
                            return null;
                        }
                        map = new HashMap();
                        for (int i13 = 0; i13 < strArr.length; i13++) {
                            map.put(strArr[i13], strArr2[i13]);
                        }
                        return new fb(jqVar2.f9462c, jqVar2.f9463d, map, jqVar2.C);
                    }
                    jqVar2 = jqVar;
                    if (jqVar2 == null) {
                        return null;
                    }
                    if (jqVar2.f9460a) {
                        throw new kb(jqVar2.f9461b);
                    }
                    strArr = jqVar2.f9464e;
                    strArr2 = jqVar2.f9465f;
                    if (strArr.length != strArr2.length) {
                        return null;
                    }
                    map = new HashMap();
                    while (i13 < strArr.length) {
                        map.put(strArr[i13], strArr2[i13]);
                    }
                    return new fb(jqVar2.f9462c, jqVar2.f9463d, map, jqVar2.C);
                } catch (Throwable th3) {
                    b9.b.d(dataInputStream);
                    throw th3;
                }
            }
            a8.m.c("File descriptor is empty, returning null.");
            jqVar = null;
            jqVar2 = jqVar;
            if (jqVar2 == null) {
                return null;
            }
            if (jqVar2.f9460a) {
                throw new kb(jqVar2.f9461b);
            }
            strArr = jqVar2.f9464e;
            strArr2 = jqVar2.f9465f;
            if (strArr.length != strArr2.length) {
                return null;
            }
            map = new HashMap();
            while (i13 < strArr.length) {
                map.put(strArr[i13], strArr2[i13]);
            }
            return new fb(jqVar2.f9462c, jqVar2.f9463d, map, jqVar2.C);
        } catch (InterruptedException | ExecutionException unused) {
            u7.k.C.f33316k.getClass();
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            StringBuilder sb3 = new StringBuilder(String.valueOf(jElapsedRealtime3).length() + 32);
            sb3.append("Http assets remote cache took ");
            sb3.append(jElapsedRealtime3);
            sb3.append("ms");
            z7.z.k(sb3.toString());
            return null;
        } catch (Throwable th4) {
            u7.k.C.f33316k.getClass();
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            StringBuilder sb4 = new StringBuilder(String.valueOf(jElapsedRealtime4).length() + 32);
            sb4.append("Http assets remote cache took ");
            sb4.append(jElapsedRealtime4);
            sb4.append("ms");
            z7.z.k(sb4.toString());
            throw th4;
        }
    }
}
