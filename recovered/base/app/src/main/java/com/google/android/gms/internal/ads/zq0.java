package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zq0 implements m, n7, aa, w8.b, c8.l, c8.q, c8.s, c8.e, f90, vr0, ja0, rp0 {
    public static final d0 C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static zq0 f15749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f15750f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f15752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15754d;

    static {
        long j = -9223372036854775807L;
        f15750f = new d0(2, j);
        C = new d0(3, j);
    }

    public /* synthetic */ zq0(int i4, Object obj, Object obj2) {
        this.f15751a = i4;
        this.f15752b = obj;
        this.f15753c = obj2;
    }

    public static zq0 n(Context context) {
        synchronized (zq0.class) {
            try {
                zq0 zq0Var = f15749e;
                if (zq0Var != null) {
                    return zq0Var;
                }
                Context applicationContext = context.getApplicationContext();
                long jLongValue = ((Long) dn.f7335b.o()).longValue();
                v7.d1 d1VarAsInterface = null;
                if (jLongValue > 0 && jLongValue <= 263305000) {
                    try {
                        d1VarAsInterface = v7.c1.asInterface((IBinder) applicationContext.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(applicationContext));
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.d("Failed to retrieve lite SDK info.", e10);
                    }
                }
                zq0 zq0Var2 = new zq0(applicationContext, d1VarAsInterface);
                f15749e = zq0Var2;
                return zq0Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String v(Context context) {
        File file = new File(context.getPackageResourcePath());
        if (!file.exists() || !file.canRead()) {
            return "";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[16384];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                for (int i4 = fileInputStream.read(bArr); i4 != -1; i4 = fileInputStream.read(bArr)) {
                    messageDigest.update(bArr, 0, i4);
                }
                j81 j81VarF = j81.f9322f.f();
                byte[] bArrDigest = messageDigest.digest();
                String strG = j81VarF.g(bArrDigest.length, bArrDigest);
                fileInputStream.close();
                return strG;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException | UnsupportedOperationException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public ga1 A(qv qvVar, qh0 qh0Var, qh0 qh0Var2, y91 y91Var) {
        ra1 ra1Var = (ra1) this.f15752b;
        String str = qvVar.f12174d;
        z7.d0 d0Var = u7.k.C.f33309c;
        return r41.Q(r41.T(r41.T(ga1.s(z7.d0.e(str) ? r41.z(new oh0(1)) : r41.Q(qh0Var.b(qvVar), ExecutionException.class, o30.f11159g, ra1Var)), o30.f11157e, ra1Var), y91Var, ra1Var), oh0.class, new zr(this, qh0Var2, qvVar, y91Var, 3), ra1Var);
    }

    @Override // com.google.android.gms.internal.ads.n7
    public ArrayList a(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        while (true) {
            List list = (List) this.f15752b;
            if (i4 >= list.size()) {
                break;
            }
            long[] jArr = (long[]) this.f15753c;
            int i10 = i4 + i4;
            if (jArr[i10] <= j && j < jArr[i10 + 1]) {
                t8 t8Var = (t8) list.get(i4);
                f50 f50Var = t8Var.f13155a;
                if (f50Var.f7888e == -3.4028235E38f) {
                    arrayList2.add(t8Var);
                } else {
                    arrayList.add(f50Var);
                }
            }
            i4++;
        }
        Collections.sort(arrayList2, d.L);
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            f50 f50Var2 = ((t8) arrayList2.get(i11)).f13155a;
            arrayList.add(new f50(f50Var2.f7884a, f50Var2.f7885b, f50Var2.f7886c, f50Var2.f7887d, (-1) - i11, 1, f50Var2.f7890g, f50Var2.f7891h, f50Var2.f7892i, f50Var2.f7894l, f50Var2.f7895m, f50Var2.j, f50Var2.f7893k, f50Var2.f7896n, f50Var2.f7897o, f50Var2.f7898p));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.aa
    public void b(xq0 xq0Var, r2 r2Var, ga gaVar) {
        this.f15753c = xq0Var;
        gaVar.a();
        gaVar.b();
        l3 l3VarB = r2Var.b(gaVar.f8239d, 5);
        this.f15754d = l3VarB;
        l3VarB.b((jy1) this.f15752b);
    }

    @Override // com.google.android.gms.internal.ads.m
    public r71 c(int i4, ii iiVar, int[] iArr) {
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iiVar.f9061a) {
            int i12 = i4;
            ii iiVar2 = iiVar;
            l lVar = new l(i12, iiVar2, i10, (k) this.f15752b, iArr[i10], (String) this.f15753c, (String) this.f15754d);
            int length = objArrCopyOf.length;
            int i13 = i11 + 1;
            int iD = p61.d(length, i13);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i11] = lVar;
            i10++;
            i11 = i13;
            i4 = i12;
            iiVar = iiVar2;
        }
        return v61.p(objArrCopyOf, i11);
    }

    @Override // com.google.android.gms.internal.ads.aa
    public void d(bn0 bn0Var) {
        long jA;
        long j;
        ((xq0) this.f15753c).getClass();
        String str = zr0.f15760a;
        xq0 xq0Var = (xq0) this.f15753c;
        synchronized (xq0Var) {
            try {
                long j10 = xq0Var.f14620c;
                jA = j10 != -9223372036854775807L ? j10 + xq0Var.f14619b : xq0Var.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        xq0 xq0Var2 = (xq0) this.f15753c;
        synchronized (xq0Var2) {
            j = xq0Var2.f14619b;
        }
        if (jA == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        jy1 jy1Var = (jy1) this.f15752b;
        if (j != jy1Var.f9565t) {
            nx1 nx1Var = new nx1(jy1Var);
            nx1Var.f11042s = j;
            jy1 jy1Var2 = new jy1(nx1Var);
            this.f15752b = jy1Var2;
            ((l3) this.f15754d).b(jy1Var2);
        }
        int iB = bn0Var.B();
        ((l3) this.f15754d).a(iB, bn0Var);
        ((l3) this.f15754d).e(jA, 1, iB, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* bridge */ /* synthetic */ ListenableFuture e(bc0 bc0Var, qp0 qp0Var) {
        return o(null);
    }

    @Override // com.google.android.gms.internal.ads.n7
    public long f(int i4) {
        iz.l(i4 >= 0);
        long[] jArr = (long[]) this.f15754d;
        iz.l(i4 < jArr.length);
        return jArr[i4];
    }

    public void g() {
        w8.z.d("#008 Must be called on the main UI thread.");
        StringBuilder sb2 = new StringBuilder(String.valueOf(0).length() + 44);
        sb2.append("Adapter called onAdFailedToLoad with error 0.");
        a8.m.a(sb2.toString());
        try {
            ((ps) this.f15752b).zzg(0);
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.e
    public void h(u8.m mVar) {
        switch (this.f15751a) {
            case 10:
                try {
                    ((kt) this.f15752b).b(mVar.p());
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                    return;
                }
                break;
            default:
                try {
                    ((ot) this.f15752b).b(mVar.p());
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) throws ia0 {
        switch (this.f15751a) {
            case 23:
                try {
                    x9.a0 a0Var = u7.k.C.f33308b;
                    x9.a0.j(context, (AdOverlayInfoParcel) ((my) this.f15752b).f10714a.get(), true, (se0) ((rj0) this.f15754d).f12431f);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    ar0 ar0Var = (ar0) ((yi0) this.f15752b).f14877b;
                    ar0Var.b(z2);
                    ms msVar = ar0Var.f6316a;
                    if (((a8.a) ((pj0) this.f15754d).f11669d).f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.A1)).intValue()) {
                        try {
                            msVar.zzh();
                            return;
                        } catch (Throwable th2) {
                            throw new uq0(th2);
                        }
                    } else {
                        try {
                            msVar.V2(new e9.b(context));
                            return;
                        } catch (Throwable th3) {
                            throw new uq0(th3);
                        }
                    }
                } catch (uq0 e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.e("Cannot show interstitial.");
                    throw new ia0(e10.getCause());
                }
                int i10 = z7.z.f37050b;
                a8.m.e("Cannot show interstitial.");
                throw new ia0(e10.getCause());
        }
    }

    public void j(u8.m mVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        int i4 = mVar.f33374b;
        String str = (String) mVar.f33375c;
        String str2 = (String) mVar.f33376d;
        int length = String.valueOf(i4).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(i4);
        sb2.append(". ErrorMessage: ");
        sb2.append(str);
        sb2.append(". ErrorDomain: ");
        sb2.append(str2);
        a8.m.a(sb2.toString());
        try {
            ((ps) this.f15752b).r2(mVar.p());
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public void k(u8.m mVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        int i4 = mVar.f33374b;
        String str = (String) mVar.f33375c;
        String str2 = (String) mVar.f33376d;
        int length = String.valueOf(i4).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(i4);
        sb2.append(". ErrorMessage: ");
        sb2.append(str);
        sb2.append(". ErrorDomain: ");
        sb2.append(str2);
        a8.m.a(sb2.toString());
        try {
            ((ps) this.f15752b).r2(mVar.p());
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public void l(u8.m mVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        int i4 = mVar.f33374b;
        String str = (String) mVar.f33375c;
        String str2 = (String) mVar.f33376d;
        int length = String.valueOf(i4).length();
        StringBuilder sb2 = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb2.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb2.append(i4);
        sb2.append(". ErrorMessage: ");
        sb2.append(str);
        sb2.append(". ErrorDomain: ");
        sb2.append(str2);
        a8.m.a(sb2.toString());
        try {
            ((ps) this.f15752b).r2(mVar.p());
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public ga1 o(c70 c70Var) {
        ListenableFuture listenableFutureF;
        ListenableFuture listenableFutureN;
        zq0 zq0Var = (zq0) this.f15752b;
        Executor executor = (Executor) this.f15753c;
        hx hxVar = new hx(zq0Var, c70Var, executor);
        np0 np0Var = (np0) hxVar.f8824e;
        if (np0Var == null) {
            if (((Boolean) jn.f9443a.o()).booleanValue()) {
                c60 c60VarZza = c70Var.zza();
                jr0 jr0Var = (jr0) zq0Var.f15753c;
                b70 b70Var = c60VarZza.f6809i;
                bs0 bs0VarQ = c60VarZza.f6803c.a(b70Var.j(), cs0.GET_CACHE_KEY).h(new bs(3, c60VarZza, jr0Var)).q();
                wy0 wy0Var = new wy0(c60VarZza, 16);
                bs0VarQ.a(new ka1(0, bs0VarQ, wy0Var), c60VarZza.j);
                listenableFutureN = r41.N(r41.V(ga1.s(bs0VarQ), new mp0(hxVar, 1), executor), oh0.class, new mp0(hxVar, 0), executor);
            } else {
                np0 np0Var2 = new np0(null, hxVar.s());
                hxVar.f8824e = np0Var2;
                listenableFutureN = r41.f(np0Var2);
            }
            listenableFutureF = r41.V(listenableFutureN, k6.f9712s, executor);
        } else {
            listenableFutureF = r41.f(np0Var);
        }
        return r41.N(r41.T(ga1.s(listenableFutureF), new bs(13, this, c70Var), executor), Exception.class, new k6(19), executor);
    }

    @Override // w8.b
    public void onConnected() {
        b1.p pVar = (b1.p) this.f15754d;
        synchronized (pVar.f1848c) {
            try {
                if (pVar.f1846a) {
                    return;
                }
                pVar.f1846a = true;
                ij ijVar = (ij) pVar.f1847b;
                if (ijVar == null) {
                    return;
                }
                jy jyVar = ky.f9963a;
                jj jjVar = (jj) this.f15752b;
                lj ljVar = (lj) this.f15753c;
                ljVar.f10714a.a(new pa.k0(7, ljVar, jyVar.k(new nv1(this, ijVar, jjVar, ljVar, 2))), ky.f9970h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c8.e
    public /* synthetic */ Object onSuccess(Object obj) {
        switch (this.f15751a) {
            case 10:
                kt ktVar = (kt) this.f15752b;
                try {
                    ((ut) this.f15754d).f13673b = (c8.n) obj;
                    ktVar.zze();
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                }
                break;
            default:
                ot otVar = (ot) this.f15752b;
                try {
                    ((ut) this.f15754d).f13674c = (com.google.ads.mediation.unity.p) obj;
                    otVar.zze();
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                }
                break;
        }
        return new vt((ps) this.f15753c);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    public void p(jq0 jq0Var, hq0 hq0Var, int i4, zi0 zi0Var, long j) {
        String strGroup;
        bc0 bc0VarA = ((se0) this.f15754d).a();
        bc0VarA.v("gqi", jq0Var.f9467b);
        bc0VarA.s(hq0Var);
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "adapter_status");
        bc0VarA.v("adapter_l", String.valueOf(j));
        bc0VarA.v("sc", Integer.toString(i4));
        ee0 ee0Var = null;
        if (zi0Var != null) {
            bc0VarA.v("arec", Integer.toString(zi0Var.f15679b.f34185a));
            yq0 yq0Var = (yq0) this.f15752b;
            String message = zi0Var.getMessage();
            Pattern pattern = yq0Var.f15357a;
            if (pattern == null || message == null) {
                strGroup = null;
            } else {
                Matcher matcher = pattern.matcher(message);
                if (matcher.find()) {
                    strGroup = matcher.group();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                bc0VarA.v("areec", strGroup);
            }
        }
        fe0 fe0Var = (fe0) this.f15753c;
        Iterator it = hq0Var.f8764t.iterator();
        while (it.hasNext()) {
            ee0 ee0VarB = fe0Var.b((String) it.next());
            if (ee0VarB != null) {
                ee0Var = ee0VarB;
                break;
            }
        }
        if (ee0Var != null) {
            bc0VarA.v("ancn", ee0Var.f7630a);
            wt wtVar = ee0Var.f7631b;
            if (wtVar != null) {
                bc0VarA.v("adapter_v", wtVar.toString());
            }
            wt wtVar2 = ee0Var.f7632c;
            if (wtVar2 != null) {
                bc0VarA.v("adapter_sv", wtVar2.toString());
            }
        }
        bc0VarA.w();
    }

    public yh0 q(xh0 xh0Var) throws ug0 {
        HttpURLConnection httpURLConnection;
        InputStreamReader inputStreamReader;
        BufferedOutputStream bufferedOutputStream;
        zq0 zq0Var = this;
        String str = xh0Var.f14573a;
        int i4 = xh0Var.f14574b;
        HashMap map = xh0Var.f14575c;
        byte[] bArr = xh0Var.f14576d;
        String str2 = xh0Var.f14577e;
        u7.k.C.f33316k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            yh0 yh0Var = new yh0();
            yh0Var.f14872a = 0;
            yh0Var.f14873b = new HashMap();
            yh0Var.f14874c = "";
            yh0Var.f14875d = -1L;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15162q3)).booleanValue() && v7.p.f34156g.f34159c) {
                yh0Var.f14872a = 410;
                return yh0Var;
            }
            String str3 = (String) zq0Var.f15753c;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 13);
            sb2.append("SDK version: ");
            sb2.append(str3);
            String string = sb2.toString();
            int i10 = z7.z.f37050b;
            a8.m.e(string);
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 39);
            sb3.append("AdRequestServiceImpl: Sending request: ");
            sb3.append(str);
            a8.m.a(sb3.toString());
            URL url = new URL(str);
            HashMap map2 = new HashMap();
            int i11 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                String str4 = (String) zq0Var.f15754d;
                if (str4 != null) {
                    httpURLConnection.setRequestMethod(str4);
                }
                try {
                    try {
                        u7.k.C.f33309c.B((Context) zq0Var.f15752b, str3, httpURLConnection, i4);
                        for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        a8.j jVar = new a8.j();
                        try {
                            jVar.a(httpURLConnection, bArr);
                        } catch (Throwable th2) {
                            a8.m.d("Network request logging failed.", th2);
                            u7.k.C.f33314h.e("HttpRequestFunction.logAdRequest", th2);
                        }
                        int length = bArr.length;
                        int i12 = 1;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    b9.b.d(bufferedOutputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    b9.b.d(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedOutputStream = null;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        Iterator<Map.Entry<String, List<String>>> it2 = httpURLConnection.getHeaderFields().entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<String, List<String>> next = it2.next();
                            int i13 = i12;
                            String key = next.getKey();
                            Iterator<Map.Entry<String, List<String>>> it3 = it2;
                            List<String> value = next.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                                map = map;
                            }
                            it2 = it3;
                            i12 = i13;
                        }
                        int i14 = i12;
                        HashMap map3 = map;
                        jVar.b(httpURLConnection, responseCode);
                        yh0Var.f14872a = responseCode;
                        yh0Var.f14873b = map2;
                        yh0Var.f14874c = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    z7.d0 d0Var = u7.k.C.f33309c;
                                    StringBuilder sb4 = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i15 = inputStreamReader.read(cArr);
                                        if (i15 == -1) {
                                            break;
                                        }
                                        sb4.append(cArr, 0, i15);
                                    }
                                    String string2 = sb4.toString();
                                    b9.b.d(inputStreamReader);
                                    if (a8.j.c() && string2 != null) {
                                        jVar.e("onNetworkResponseBody", new q5.j(string2.getBytes(), 2));
                                    }
                                    yh0Var.f14874c = string2;
                                    if (TextUtils.isEmpty(string2)) {
                                        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.N6)).booleanValue()) {
                                            throw new ug0(3);
                                        }
                                    }
                                    u7.k.C.f33316k.getClass();
                                    yh0Var.f14875d = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    break;
                                } catch (Throwable th5) {
                                    th = th5;
                                    b9.b.d(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                StringBuilder sb5 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb5.append("Received error HTTP response code: ");
                                sb5.append(responseCode);
                                a8.m.f(sb5.toString());
                                StringBuilder sb6 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb6.append("Received error HTTP response code: ");
                                sb6.append(responseCode);
                                throw new ug0(1, sb6.toString());
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                a8.m.f("No location header to follow redirect.");
                                throw new ug0(1, "No location header to follow redirect");
                            }
                            ul ulVar = yl.f15050j9;
                            v7.r rVar = v7.r.f34166e;
                            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                                try {
                                    url = new URI(headerField).toURL();
                                } catch (URISyntaxException e10) {
                                    throw new ug0(e10.getMessage(), e10);
                                }
                            } else {
                                url = new URL(headerField);
                            }
                            i11++;
                            if (i11 > ((Integer) rVar.f34169c.a(yl.f15264w6)).intValue()) {
                                a8.m.f("Too many redirects.");
                                throw new ug0(i14, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            zq0Var = this;
                            i4 = i4;
                            map = map3;
                        }
                    } catch (ug0 e11) {
                        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.P9)).booleanValue()) {
                            throw e11;
                        }
                        u7.k.C.f33316k.getClass();
                        yh0Var.f14875d = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    }
                } catch (Throwable th7) {
                    httpURLConnection.disconnect();
                    throw th7;
                }
            }
            httpURLConnection.disconnect();
            return yh0Var;
        } catch (IOException e12) {
            String strValueOf = String.valueOf(e12.getMessage());
            int i16 = z7.z.f37050b;
            String strConcat = "Error while connecting to ad server: ".concat(strValueOf);
            a8.m.f(strConcat);
            throw new ug0(strConcat, e12);
        }
    }

    public synchronized void r(lr0 lr0Var, kr0 kr0Var) {
        try {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f15752b;
            fr0 fr0Var = (fr0) concurrentHashMap.get(lr0Var);
            u7.k.C.f33316k.getClass();
            kr0Var.f9911d = System.currentTimeMillis();
            if (fr0Var == null) {
                jr0 jr0Var = (jr0) this.f15753c;
                fr0 fr0Var2 = new fr0(jr0Var.f9491e, jr0Var.f9492f * 1000);
                if (concurrentHashMap.size() == jr0Var.f9490d) {
                    int i4 = jr0Var.F;
                    int i10 = i4 - 1;
                    lr0 lr0Var2 = null;
                    if (i4 == 0) {
                        throw null;
                    }
                    long j = Long.MAX_VALUE;
                    if (i10 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((fr0) entry.getValue()).f8080d.f12916c < j) {
                                j = ((fr0) entry.getValue()).f8080d.f12916c;
                                lr0Var2 = (lr0) entry.getKey();
                            }
                        }
                        if (lr0Var2 != null) {
                            concurrentHashMap.remove(lr0Var2);
                        }
                    } else if (i10 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((fr0) entry2.getValue()).f8080d.f12917d < j) {
                                j = ((fr0) entry2.getValue()).f8080d.f12917d;
                                lr0Var2 = (lr0) entry2.getKey();
                            }
                        }
                        if (lr0Var2 != null) {
                            concurrentHashMap.remove(lr0Var2);
                        }
                    } else if (i10 == 2) {
                        int i11 = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((fr0) entry3.getValue()).f8080d.f12914a < i11) {
                                i11 = ((fr0) entry3.getValue()).f8080d.f12914a;
                                lr0Var2 = (lr0) entry3.getKey();
                            }
                        }
                        if (lr0Var2 != null) {
                            concurrentHashMap.remove(lr0Var2);
                        }
                    }
                    ma maVar = (ma) this.f15754d;
                    maVar.f10521b++;
                    ((hr0) maVar.f10525f).f8786b = true;
                }
                concurrentHashMap.put(lr0Var, fr0Var2);
                ma maVar2 = (ma) this.f15754d;
                maVar2.f10520a++;
                ((hr0) maVar2.f10525f).f8785a = true;
                fr0Var = fr0Var2;
            }
            sr0 sr0Var = fr0Var.f8080d;
            sr0Var.getClass();
            u7.k.C.f33316k.getClass();
            sr0Var.f12917d = System.currentTimeMillis();
            sr0Var.f12914a++;
            fr0Var.a();
            LinkedList linkedList = fr0Var.f8077a;
            if (linkedList.size() != fr0Var.f8078b) {
                linkedList.add(kr0Var);
            }
            ma maVar3 = (ma) this.f15754d;
            maVar3.f10524e++;
            hr0 hr0Var = (hr0) maVar3.f10525f;
            hr0 hr0VarClone = hr0Var.clone();
            hr0Var.f8785a = false;
            hr0Var.f8786b = false;
            rr0 rr0Var = (rr0) fr0Var.f8080d.f12919f;
            rr0 rr0VarClone = rr0Var.clone();
            rr0Var.f12510a = false;
            rr0Var.f12511b = 0;
            ok okVarZ = tk.z();
            mk mkVarA = nk.A();
            mkVarA.c();
            ((nk) mkVarA.f6964b).B();
            rk rkVarA = sk.A();
            boolean z2 = hr0VarClone.f8785a;
            rkVarA.c();
            ((sk) rkVarA.f6964b).B(z2);
            boolean z8 = hr0VarClone.f8786b;
            rkVarA.c();
            ((sk) rkVarA.f6964b).C(z8);
            int i12 = rr0VarClone.f12511b;
            rkVarA.c();
            ((sk) rkVarA.f6964b).z(i12);
            mkVarA.c();
            ((nk) mkVarA.f6964b).z((sk) rkVarA.e());
            okVarZ.c();
            ((tk) okVarZ.f6964b).A((nk) mkVarA.e());
            kr0Var.f9908a.zza().f6806f.f((tk) okVarZ.e());
            z();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void s(v7.b3 b3Var, int i4) {
        this.f15754d = null;
        yl0 yl0Var = new yl0(i4);
        vf vfVar = new vf(this);
        ((fj) this.f15752b).d(b3Var, (String) this.f15753c, yl0Var, vfVar);
    }

    public jq0 t() {
        return (jq0) ((nq0) this.f15752b).f10971b.f8822c;
    }

    public void u(ks ksVar) {
        ks adapterCreator;
        AtomicReference atomicReference = (AtomicReference) this.f15754d;
        if (!((Boolean) dn.f7334a.o()).booleanValue()) {
            while (!atomicReference.compareAndSet(null, ksVar) && atomicReference.get() == null) {
            }
            return;
        }
        v7.d1 d1Var = (v7.d1) this.f15753c;
        if (d1Var == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = d1Var.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        if (adapterCreator == null) {
            adapterCreator = ksVar;
        }
        while (!atomicReference.compareAndSet(null, adapterCreator) && atomicReference.get() == null) {
        }
    }

    public ArrayList w() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f15753c;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            String str = (String) v7.r.f34166e.f34169c.a((ul) obj);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        s80.I(arrayList3, new ob("gad:dynamite_module:experiment_id", 4, ""));
        s80.I(arrayList3, yv0.I);
        s80.I(arrayList3, yv0.J);
        s80.I(arrayList3, yv0.K);
        s80.I(arrayList3, yv0.L);
        s80.I(arrayList3, yv0.M);
        s80.I(arrayList3, yv0.f15397c0);
        s80.I(arrayList3, yv0.N);
        s80.I(arrayList3, yv0.U);
        s80.I(arrayList3, yv0.V);
        s80.I(arrayList3, yv0.W);
        s80.I(arrayList3, yv0.X);
        s80.I(arrayList3, yv0.Y);
        s80.I(arrayList3, yv0.Z);
        s80.I(arrayList3, yv0.f15393a0);
        s80.I(arrayList3, yv0.f15395b0);
        s80.I(arrayList3, yv0.O);
        s80.I(arrayList3, yv0.P);
        s80.I(arrayList3, yv0.Q);
        s80.I(arrayList3, yv0.R);
        s80.I(arrayList3, yv0.S);
        s80.I(arrayList3, yv0.T);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public void x() {
        try {
            ((wh0) ((jt1) this.f15752b).zzb()).Y(((a8.a) this.f15753c).f274a);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14994fg)).booleanValue()) {
                bc0 bc0VarA = ((se0) this.f15754d).a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "ptard");
                bc0VarA.v("ptard", "l");
                bc0VarA.w();
            }
        } catch (RemoteException | NullPointerException e10) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15010gg)).booleanValue()) {
                u7.k.C.f33314h.d("Preconnect Local", e10);
            }
        }
    }

    public ArrayList y() {
        ArrayList arrayListW = w();
        ArrayList arrayList = (ArrayList) this.f15754d;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str = (String) v7.r.f34166e.f34169c.a((ul) obj);
            if (!TextUtils.isEmpty(str)) {
                arrayListW.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        s80.I(arrayList2, hf1.f8633d);
        arrayListW.addAll(arrayList2);
        return arrayListW;
    }

    public void z() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.A7)).booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            jr0 jr0Var = (jr0) this.f15753c;
            sb2.append(jr0Var.f9489c);
            sb2.append(" PoolCollection");
            ma maVar = (ma) this.f15754d;
            sb2.append("\n\tPool does not exist: " + maVar.f10522c + "\n\tNew pools created: " + maVar.f10520a + "\n\tPools removed: " + maVar.f10521b + "\n\tEntries added: " + maVar.f10524e + "\n\tNo entries retrieved: " + maVar.f10523d + "\n");
            int i4 = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) this.f15752b).entrySet()) {
                i4++;
                sb2.append(i4);
                sb2.append(". ");
                sb2.append(entry.getValue());
                sb2.append("#");
                sb2.append(((lr0) entry.getKey()).hashCode());
                sb2.append("    ");
                int i10 = 0;
                while (true) {
                    fr0 fr0Var = (fr0) entry.getValue();
                    fr0Var.a();
                    if (i10 >= fr0Var.f8077a.size()) {
                        break;
                    }
                    sb2.append("[O]");
                    i10++;
                }
                fr0 fr0Var2 = (fr0) entry.getValue();
                fr0Var2.a();
                for (int size = fr0Var2.f8077a.size(); size < jr0Var.f9491e; size++) {
                    sb2.append("[ ]");
                }
                sb2.append("\n");
                sr0 sr0Var = ((fr0) entry.getValue()).f8080d;
                sb2.append("Created: " + sr0Var.f12916c + " Last accessed: " + sr0Var.f12917d + " Accesses: " + sr0Var.f12914a + "\nEntries retrieved: Valid: " + sr0Var.f12915b + " Stale: " + sr0Var.f12918e);
                sb2.append("\n");
            }
            while (i4 < jr0Var.f9490d) {
                i4++;
                sb2.append(i4);
                sb2.append(".\n");
            }
            String string = sb2.toString();
            int i11 = z7.z.f37050b;
            a8.m.a(string);
        }
    }

    @Override // com.google.android.gms.internal.ads.n7
    public int zza() {
        return ((long[]) this.f15754d).length;
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        switch (this.f15751a) {
            case 23:
                break;
        }
        return (hq0) this.f15753c;
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* bridge */ /* synthetic */ Object zzd() {
        return null;
    }

    public /* synthetic */ zq0(int i4, Object obj, Object obj2, Object obj3) {
        this.f15751a = i4;
        this.f15752b = obj;
        this.f15753c = obj2;
        this.f15754d = obj3;
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        switch (this.f15751a) {
            case 20:
                return q((xh0) obj);
            default:
                ji0 ji0Var = (ji0) this.f15752b;
                a8.p pVar = (a8.p) this.f15753c;
                String str = (String) this.f15754d;
                ji0Var.getClass();
                ji0Var.f9402b.execute(new s1(7, (SQLiteDatabase) obj, str, pVar));
                return null;
        }
    }

    public /* synthetic */ zq0(int i4, Object obj, Object obj2, Object obj3, boolean z2) {
        this.f15751a = i4;
        this.f15752b = obj2;
        this.f15753c = obj3;
        this.f15754d = obj;
    }

    public zq0(Context context, a8.a aVar, pj pjVar, bc0 bc0Var) {
        this.f15751a = 21;
        this.f15752b = context;
        this.f15754d = aVar;
        this.f15753c = pjVar;
    }

    public zq0(Context context, ra1 ra1Var, ra1 ra1Var2, jt1 jt1Var, a8.a aVar, vf vfVar, se0 se0Var) {
        this.f15751a = 19;
        this.f15752b = jt1Var;
        this.f15753c = aVar;
        this.f15754d = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((k70) obj).y((vv) this.f15752b, (String) this.f15753c, (String) this.f15754d);
    }

    public zq0(ps psVar) {
        this.f15751a = 9;
        this.f15752b = psVar;
    }

    public zq0(ss ssVar, rs rsVar, us usVar) {
        this.f15751a = 15;
        this.f15753c = ssVar;
        this.f15754d = rsVar;
        this.f15752b = usVar;
    }

    public zq0(q20 q20Var, Context context, jy jyVar) {
        this.f15751a = 18;
        this.f15753c = q20Var;
        this.f15752b = context;
        this.f15754d = jyVar;
    }

    public zq0(nq0 nq0Var, hq0 hq0Var, String str) {
        this.f15751a = 12;
        this.f15752b = nq0Var;
        this.f15753c = hq0Var;
        this.f15754d = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public zq0(int i4) {
        this.f15751a = i4;
        switch (i4) {
            case 7:
                this.f15752b = new ArrayList();
                this.f15753c = new ArrayList();
                this.f15754d = new ArrayList();
                break;
            default:
                String str = zr0.f15760a;
                this.f15752b = new j0(Executors.newSingleThreadExecutor(new tr0("ExoPlayer:Loader:ProgressiveMediaPeriod")), 0);
                break;
        }
    }

    public zq0(Context context, Executor executor, vd vdVar, dl0 dl0Var) {
        this.f15751a = 5;
        this.f15753c = dl0Var;
        this.f15754d = vdVar;
        this.f15752b = r41.F(executor, new a6.u(1, this, context, false));
    }

    public zq0(Context context, v7.d1 d1Var) {
        this.f15751a = 0;
        this.f15754d = new AtomicReference();
        this.f15752b = context;
        this.f15753c = d1Var;
    }

    public zq0(mb0 mb0Var, se0 se0Var) {
        this.f15751a = 27;
        this.f15752b = mb0Var;
        rl0 rl0Var = new rl0(se0Var);
        this.f15753c = rl0Var;
        this.f15754d = new vl0(rl0Var, mb0Var.f10540e);
    }

    public zq0(zq0 zq0Var, jy jyVar) {
        this.f15751a = 28;
        this.f15754d = new ap0(6, (byte) 0);
        this.f15752b = zq0Var;
        this.f15753c = jyVar;
    }

    public zq0(jr0 jr0Var) {
        this.f15751a = 29;
        this.f15752b = new ConcurrentHashMap(jr0Var.f9491e);
        this.f15753c = jr0Var;
        this.f15754d = new ma();
    }

    public zq0(String str) {
        this.f15751a = 4;
        nx1 nx1Var = new nx1();
        nx1Var.d("video/mp2t");
        nx1Var.e(str);
        this.f15752b = new jy1(nx1Var);
    }

    public zq0(ArrayList arrayList) {
        this.f15751a = 3;
        this.f15752b = Collections.unmodifiableList(new ArrayList(arrayList));
        int size = arrayList.size();
        this.f15753c = new long[size + size];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            t8 t8Var = (t8) arrayList.get(i4);
            long[] jArr = (long[]) this.f15753c;
            int i10 = i4 + i4;
            jArr[i10] = t8Var.f13156b;
            jArr[i10 + 1] = t8Var.f13157c;
        }
        long[] jArr2 = (long[]) this.f15753c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f15754d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // w8.b
    public void m(int i4) {
    }
}
