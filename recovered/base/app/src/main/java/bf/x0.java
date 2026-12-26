package bf;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import cf.c5;
import cf.j5;
import cf.rc;
import cf.th;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.internal.ads.uf;
import com.google.android.gms.internal.measurement.cd;
import com.google.android.gms.internal.measurement.m6;
import com.google.protobuf.CodedOutputStream;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 implements fb.b, fb.a, o6.g, u0.i, x9.m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2797d;

    public /* synthetic */ x0(int i4, Object obj, Object obj2, Object obj3) {
        this.f2794a = i4;
        this.f2795b = obj;
        this.f2796c = obj2;
        this.f2797d = obj3;
    }

    public static final void c(x0 x0Var, Network network, boolean z2) {
        vf.r rVar;
        boolean z8;
        boolean z10 = false;
        for (Network network2 : ((ConnectivityManager) x0Var.f2795b).getAllNetworks()) {
            if (kotlin.jvm.internal.m.a(network2, network)) {
                z8 = z2;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) x0Var.f2795b).getNetworkCapabilities(network2);
                z8 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z8) {
                z10 = true;
                break;
            }
        }
        t6.k kVar = (t6.k) x0Var.f2796c;
        synchronized (kVar) {
            try {
                if (((e6.i) kVar.f32855a.get()) != null) {
                    kVar.f32859e = z10;
                    rVar = vf.r.f34459a;
                } else {
                    rVar = null;
                }
                if (rVar == null) {
                    kVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0089, code lost:
    
        if (cf.th.J(r5, (com.mcdroid.data.db.AppDatabase_Impl) r0.f2795b, new bf.u0(r12, r14, r16, 0), false, true) == r6) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object w(bf.x0 r18, java.lang.String r19, long r20, ag.c r22) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r4 = r22
            boolean r5 = r4 instanceof bf.s0
            if (r5 == 0) goto L1b
            r5 = r4
            bf.s0 r5 = (bf.s0) r5
            int r6 = r5.f2713f
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1b
            int r6 = r6 - r7
            r5.f2713f = r6
            goto L20
        L1b:
            bf.s0 r5 = new bf.s0
            r5.<init>(r0, r4)
        L20:
            java.lang.Object r4 = r5.f2711d
            bg.a r6 = bg.a.f2840a
            int r7 = r5.f2713f
            r8 = 0
            r9 = 2
            r10 = 1
            if (r7 == 0) goto L49
            if (r7 == r10) goto L3b
            if (r7 != r9) goto L33
            cf.n5.y(r4)
            goto L8c
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            long r0 = r5.f2710c
            java.lang.String r2 = r5.f2709b
            bf.x0 r3 = r5.f2708a
            cf.n5.y(r4)
            r12 = r0
            r16 = r2
            r0 = r3
            goto L68
        L49:
            cf.n5.y(r4)
            r5.f2708a = r0
            r5.f2709b = r1
            r5.f2710c = r2
            r5.f2713f = r10
            java.lang.Object r4 = r0.f2795b
            com.mcdroid.data.db.AppDatabase_Impl r4 = (com.mcdroid.data.db.AppDatabase_Impl) r4
            bf.t0 r7 = new bf.t0
            r11 = 0
            r7.<init>(r1, r2, r11)
            java.lang.Object r4 = cf.th.J(r5, r4, r7, r8, r10)
            if (r4 != r6) goto L65
            goto L8b
        L65:
            r16 = r1
            r12 = r2
        L68:
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 604800000(0x240c8400, double:2.988109026E-315)
            long r14 = r1 - r3
            r1 = 0
            r5.f2708a = r1
            r5.f2709b = r1
            r5.f2710c = r12
            r5.f2713f = r9
            java.lang.Object r0 = r0.f2795b
            com.mcdroid.data.db.AppDatabase_Impl r0 = (com.mcdroid.data.db.AppDatabase_Impl) r0
            bf.u0 r11 = new bf.u0
            r17 = 0
            r11.<init>(r12, r14, r16, r17)
            java.lang.Object r0 = cf.th.J(r5, r0, r11, r8, r10)
            if (r0 != r6) goto L8c
        L8b:
            return r6
        L8c:
            vf.r r0 = vf.r.f34459a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.x0.w(bf.x0, java.lang.String, long, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0050 A[EDGE_INSN: B:57:0x0050->B:55:0x0050 BREAK  A[LOOP:1: B:25:0x0072->B:60:?], SYNTHETIC] */
    public void A(com.google.android.gms.internal.measurement.r0 r0Var, Set set, String str) {
        cd[] cdVarArr;
        if (!set.isEmpty() && !((AtomicBoolean) this.f2795b).getAndSet(true)) {
            if (m6.f17454c == null) {
                synchronized (m6.class) {
                    try {
                        if (m6.f17454c == null) {
                            m6.f17454c = new m6(0);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            ((CopyOnWriteArrayList) m6.f17454c.f17458b).add(0, new com.google.android.gms.internal.measurement.c1(15));
        }
        final byte[] bArrK = r0Var.k();
        ((ConcurrentHashMap) this.f2796c).compute(str, new BiFunction() { // from class: com.google.android.gms.internal.measurement.bd
            @Override // java.util.function.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                byte[] bArr = (byte[]) obj2;
                byte[] bArr2 = bArrK;
                return Arrays.equals(bArr, bArr2) ? bArr : bArr2;
            }
        });
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AtomicReference atomicReference = (AtomicReference) ((ConcurrentHashMap) this.f2797d).putIfAbsent((String) it.next(), new AtomicReference(new cd(str, bArrK)));
            if (atomicReference != null) {
                while (true) {
                    Object obj = atomicReference.get();
                    if (obj instanceof cd) {
                        cd cdVar = (cd) obj;
                        if (str.equals(cdVar.f17100a)) {
                            cdVar.a(bArrK);
                            break;
                        }
                        cd cdVar2 = new cd(str, bArrK);
                        cdVarArr = str.compareTo(cdVar.f17100a) < 0 ? new cd[]{cdVar2, cdVar} : new cd[]{cdVar, cdVar2};
                        do {
                            if (atomicReference.compareAndSet(obj, cdVarArr)) {
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    } else {
                        cd[] cdVarArr2 = (cd[]) obj;
                        int iBinarySearch = Arrays.binarySearch(cdVarArr2, str);
                        if (iBinarySearch >= 0) {
                            cdVarArr2[iBinarySearch].a(bArrK);
                            break;
                        }
                        int i4 = ~iBinarySearch;
                        int length = cdVarArr2.length;
                        int i10 = length + 1;
                        int i11 = length - i4;
                        if (i11 == 0) {
                            cdVarArr = (cd[]) Arrays.copyOf(cdVarArr2, i10);
                        } else {
                            cd[] cdVarArr3 = new cd[i10];
                            System.arraycopy(cdVarArr2, 0, cdVarArr3, 0, i4);
                            System.arraycopy(cdVarArr2, i4, cdVarArr3, i4 + 1, i11);
                            cdVarArr = cdVarArr3;
                        }
                        cdVarArr[i4] = new cd(str, bArrK);
                        do {
                            if (atomicReference.compareAndSet(obj, cdVarArr)) {
                                break;
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    }
                }
            }
        }
    }

    public void B(String str, double d10, double d11) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) this.f2796c;
        ArrayList arrayList3 = (ArrayList) this.f2797d;
        int i4 = 0;
        while (true) {
            arrayList = (ArrayList) this.f2795b;
            if (i4 >= arrayList.size()) {
                break;
            }
            double dDoubleValue = ((Double) arrayList3.get(i4)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList2.get(i4)).doubleValue();
            if (d10 < dDoubleValue || (dDoubleValue == d10 && d11 < dDoubleValue2)) {
                break;
            } else {
                i4++;
            }
        }
        arrayList.add(i4, str);
        arrayList3.add(i4, Double.valueOf(d10));
        arrayList2.add(i4, Double.valueOf(d11));
    }

    public void C(Object obj, String str) {
        ze.f fVar = new ze.f(12, false);
        ((ze.f) this.f2797d).f37298d = fVar;
        this.f2797d = fVar;
        fVar.f37297c = obj;
        fVar.f37296b = str;
    }

    @Override // o6.g
    public boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f2795b;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[PHI: r9
      0x0033: PHI (r9v9 int) = (r9v1 int), (r9v0 int) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    @Override // x9.m2
    public void b(int i4, Throwable th2, byte[] bArr) {
        x9.p2 p2Var;
        x9.k2 k2Var = (x9.k2) this.f2795b;
        k2Var.x();
        x9.r3 r3Var = (x9.r3) this.f2797d;
        if (i4 == 200 || i4 == 204) {
            if (th2 == null) {
                x9.t0 t0Var = ((x9.j1) k2Var.f20791a).f35599f;
                x9.j1.l(t0Var);
                t0Var.J.f(Long.valueOf(r3Var.f35726a), "[sgtm] Upload succeeded for row_id");
                p2Var = x9.p2.SUCCESS;
            } else {
                x9.t0 t0Var2 = ((x9.j1) k2Var.f20791a).f35599f;
                x9.j1.l(t0Var2);
                t0Var2.E.h("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(r3Var.f35726a), Integer.valueOf(i4), th2);
                if (Arrays.asList(((String) x9.e0.f35496u.a(null)).split(",")).contains(String.valueOf(i4))) {
                    p2Var = x9.p2.BACKOFF;
                } else {
                    p2Var = x9.p2.FAILURE;
                }
            }
        } else if (i4 == 304) {
            i4 = 304;
            if (th2 == null) {
                x9.t0 t0Var3 = ((x9.j1) k2Var.f20791a).f35599f;
                x9.j1.l(t0Var3);
                t0Var3.J.f(Long.valueOf(r3Var.f35726a), "[sgtm] Upload succeeded for row_id");
                p2Var = x9.p2.SUCCESS;
            } else {
                x9.t0 t0Var4 = ((x9.j1) k2Var.f20791a).f35599f;
                x9.j1.l(t0Var4);
                t0Var4.E.h("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(r3Var.f35726a), Integer.valueOf(i4), th2);
                if (Arrays.asList(((String) x9.e0.f35496u.a(null)).split(",")).contains(String.valueOf(i4))) {
                    p2Var = x9.p2.BACKOFF;
                } else {
                    p2Var = x9.p2.FAILURE;
                }
            }
        } else {
            x9.t0 t0Var5 = ((x9.j1) k2Var.f20791a).f35599f;
            x9.j1.l(t0Var5);
            t0Var5.E.h("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(r3Var.f35726a), Integer.valueOf(i4), th2);
            if (Arrays.asList(((String) x9.e0.f35496u.a(null)).split(",")).contains(String.valueOf(i4))) {
                p2Var = x9.p2.BACKOFF;
            } else {
                p2Var = x9.p2.FAILURE;
            }
        }
        AtomicReference atomicReference = (AtomicReference) this.f2796c;
        x9.c3 c3VarO = ((x9.j1) k2Var.f20791a).o();
        long j = r3Var.f35726a;
        x9.d dVar = new x9.d(p2Var.f35684a, j, r3Var.f35731f);
        c3VarO.x();
        c3VarO.y();
        c3VarO.N(new androidx.room.n0(23, c3VarO, c3VarO.P(true), dVar));
        x9.t0 t0Var6 = ((x9.j1) k2Var.f20791a).f35599f;
        x9.j1.l(t0Var6);
        t0Var6.J.g("[sgtm] Updated status for row_id", Long.valueOf(j), p2Var);
        synchronized (atomicReference) {
            atomicReference.set(p2Var);
            atomicReference.notifyAll();
        }
    }

    @Override // fb.b
    public void d(Bundle bundle, String str) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f2797d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public Object e(cg.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f2795b, new af.l(16), true, false);
    }

    public Object f(String str, cg.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f2795b, new af.p2(str, 10), true, false);
    }

    public File g(String str) {
        Object next;
        String strConcat = sg.r.U(str, '.', '/').concat(".class");
        Iterator it = s("mods").iterator();
        while (it.hasNext()) {
            next = it.next();
            File file = (File) next;
            kotlin.jvm.internal.m.c(file);
            if (n(file).contains(strConcat)) {
                return (File) next;
            }
        }
        next = null;
        return (File) next;
    }

    @Override // fb.a
    public void h(Bundle bundle) {
        synchronized (this.f2796c) {
            try {
                eb.d dVar = eb.d.f20844a;
                dVar.e("Logging event _ae to Firebase Analytics with params " + bundle);
                this.f2797d = new CountDownLatch(1);
                ((r8.i) this.f2795b).h(bundle);
                dVar.e("Awaiting app exception callback from Analytics...");
                try {
                    if (((CountDownLatch) this.f2797d).await(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, TimeUnit.MILLISECONDS)) {
                        dVar.e("App exception callback received from Analytics listener.");
                    } else {
                        dVar.f("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.f2797d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public File i(String id2) {
        Object next;
        LinkedHashSet linkedHashSet;
        String lowerCase;
        kotlin.jvm.internal.m.f(id2, "id");
        Iterator it = ((Map) ((vf.k) this.f2796c).getValue()).entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            linkedHashSet = ((cf.r0) ((Map.Entry) next).getValue()).f4726b;
            lowerCase = id2.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        } while (!linkedHashSet.contains(lowerCase));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (File) entry.getKey();
        }
        return null;
    }

    public File j(String path) {
        File file = (File) this.f2795b;
        kotlin.jvm.internal.m.f(path, "path");
        Object obj = null;
        if (sg.r.Y(path, "mods/", false)) {
            File file2 = new File(file, path);
            if (file2.isFile() && kotlin.jvm.internal.m.a(file2.getParentFile(), new File(file, "mods"))) {
                return file2;
            }
            return null;
        }
        for (Object obj2 : s("mods")) {
            File file3 = (File) obj2;
            kotlin.jvm.internal.m.c(file3);
            if (n(file3).contains(path)) {
                obj = obj2;
                break;
            }
        }
        return (File) obj;
    }

    public Object k(a1 a1Var, m1 m1Var) {
        return th.J(m1Var, (AppDatabase_Impl) this.f2795b, new af.t2(5, this, a1Var), false, true);
    }

    public String l(File jar) {
        kotlin.jvm.internal.m.f(jar, "jar");
        String str = (String) wf.m.l0(q(jar));
        if (str != null) {
            return str;
        }
        String name = jar.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        return sg.k.T0(60, sg.k.S0(name, "."));
    }

    public void m(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f2795b;
        xb.f fVar = new xb.f(byteArrayOutputStream, map, (HashMap) this.f2796c, (ub.d) this.f2797d);
        ub.d dVar = (ub.d) map.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, fVar);
        } else {
            throw new ub.b("No encoder for " + obj.getClass());
        }
    }

    public Set n(File file) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2797d;
        Object obj = linkedHashMap.get(file);
        if (obj == null) {
            try {
                JarFile jarFile = new JarFile(file, false);
                try {
                    Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                    kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                    Set setL = rg.l.L(rg.l.G(rg.l.J(rg.l.B(new h1.g0(enumerationEntries)), 200000), new c5(12)));
                    jarFile.close();
                    obj = setL;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(jarFile, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
                obj = wf.v.f35062a;
            }
            linkedHashMap.put(file, obj);
        }
        return (Set) obj;
    }

    public Object o(String str, m1 m1Var) {
        return th.J(m1Var, (AppDatabase_Impl) this.f2795b, new af.p2(str, 6), true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public androidx.lifecycle.z0 p(kotlin.jvm.internal.f fVar, String key) {
        androidx.lifecycle.z0 viewModel;
        androidx.lifecycle.c1 c1Var = (androidx.lifecycle.c1) this.f2796c;
        kotlin.jvm.internal.m.f(key, "key");
        androidx.lifecycle.g1 g1Var = (androidx.lifecycle.g1) this.f2795b;
        g1Var.getClass();
        LinkedHashMap linkedHashMap = g1Var.f1457a;
        androidx.lifecycle.z0 z0Var = (androidx.lifecycle.z0) linkedHashMap.get(key);
        if (fVar.d(z0Var)) {
            if (c1Var instanceof androidx.lifecycle.e1) {
                kotlin.jvm.internal.m.c(z0Var);
                ((androidx.lifecycle.e1) c1Var).a(z0Var);
            }
            kotlin.jvm.internal.m.d(z0Var, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return z0Var;
        }
        l4.d dVar = new l4.d((l4.c) this.f2797d);
        dVar.f26538a.put(n4.d.f28393a, key);
        try {
            try {
                viewModel = c1Var.create(fVar, dVar);
            } catch (AbstractMethodError unused) {
                viewModel = c1Var.create(rc.o(fVar));
            }
        } catch (AbstractMethodError unused2) {
            viewModel = c1Var.create(rc.o(fVar), dVar);
        }
        kotlin.jvm.internal.m.f(viewModel, "viewModel");
        androidx.lifecycle.z0 z0Var2 = (androidx.lifecycle.z0) linkedHashMap.put(key, viewModel);
        if (z0Var2 != null) {
            z0Var2.clear$lifecycle_viewmodel_release();
        }
        return viewModel;
    }

    public Set q(File file) {
        kotlin.jvm.internal.m.f(file, "file");
        cf.r0 r0Var = (cf.r0) ((Map) ((vf.k) this.f2796c).getValue()).get(file);
        return r0Var != null ? r0Var.f4726b : wf.v.f35062a;
    }

    public boolean r() {
        if (((l0.h2) this.f2795b).getValue() != this.f2797d) {
            return true;
        }
        x0 x0Var = (x0) this.f2796c;
        return x0Var != null && x0Var.r();
    }

    public List s(String str) {
        File[] fileArrListFiles = new File((File) this.f2795b, str).listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile() && hg.l.v(file).equalsIgnoreCase("jar")) {
                arrayList.add(file);
            }
        }
        return wf.m.I0(wf.m.H0(arrayList, new cf.b(12)), CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    @Override // o6.g
    public void shutdown() {
        ((ConnectivityManager) this.f2795b).unregisterNetworkCallback((uf) this.f2797d);
    }

    public boolean t(File jar) {
        kotlin.jvm.internal.m.f(jar, "jar");
        Set<String> setQ = q(jar);
        if ((setQ instanceof Collection) && setQ.isEmpty()) {
            return false;
        }
        for (String str : setQ) {
            Map map = (Map) ((vf.k) this.f2796c).getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!kotlin.jvm.internal.m.a((File) entry.getKey(), jar)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Collection collectionValues = linkedHashMap.values();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                wf.r.Y(((cf.r0) it.next()).f4728d, arrayList);
            }
            if (wf.m.S0(arrayList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f2794a) {
            case 13:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f2795b);
                sb2.append('{');
                ze.f fVar = (ze.f) ((ze.f) this.f2796c).f37298d;
                String str = "";
                while (fVar != null) {
                    Object obj = fVar.f37297c;
                    sb2.append(str);
                    String str2 = (String) fVar.f37296b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    fVar = (ze.f) fVar.f37298d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(androidx.lifecycle.n nVar) {
        androidx.lifecycle.y0 y0Var = (androidx.lifecycle.y0) this.f2797d;
        if (y0Var != null) {
            y0Var.run();
        }
        androidx.lifecycle.y0 y0Var2 = new androidx.lifecycle.y0((androidx.lifecycle.x) this.f2795b, nVar);
        this.f2797d = y0Var2;
        ((Handler) this.f2796c).postAtFrontOfQueue(y0Var2);
    }

    public Object v(final String str, final long j, m1 m1Var) {
        return th.I((AppDatabase_Impl) this.f2795b, new kg.c() { // from class: bf.w0
            @Override // kg.c
            public final Object invoke(Object obj) {
                x0 x0Var = this.f2775a;
                x0Var.getClass();
                return x0.w(x0Var, str, j, (ag.c) obj);
            }
        }, m1Var);
    }

    public Object x(String str, String str2, String str3, m1 m1Var) {
        return th.J(m1Var, (AppDatabase_Impl) this.f2795b, new af.u2(str2, str3, 1, str), false, true);
    }

    public void y(d7.i iVar, int i4, boolean z2) {
        j7.a aVar = (j7.a) this.f2797d;
        Context context = (Context) this.f2795b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = iVar.f19455a;
        String str2 = iVar.f19455a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        a7.d dVar = iVar.f19457c;
        adler32.update(byteBufferAllocate.putInt(n7.a.a(dVar)).array());
        byte[] bArr = iVar.f19456b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z2) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i10 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i10 < i4) {
                        break;
                    }
                    af.x2.f(iVar, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((k7.i) ((k7.d) this.f2796c)).k().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(n7.a.a(dVar))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(aVar.a(dVar, jLongValue, i4));
            Set set = ((j7.b) aVar.f24872b.get(dVar)).f24875c;
            if (set.contains(j7.c.f24876a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(j7.c.f24878c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(j7.c.f24877b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i4);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, n7.a.a(dVar));
            if (bArr != null) {
                persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_EXTRAS, Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar, Integer.valueOf(value), Long.valueOf(aVar.a(dVar, jLongValue, i4)), lValueOf, Integer.valueOf(i4)};
            String strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th2) {
            cursorRawQuery.close();
            throw th2;
        }
    }

    public void z() {
        LinkedHashMap linkedHashMap = ((u0.k) this.f2795b).f33223c;
        String str = (String) this.f2796c;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((kotlin.jvm.internal.n) this.f2797d);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, list);
    }

    public /* synthetic */ x0(int i4, boolean z2) {
        this.f2794a = i4;
    }

    public x0(int i4) {
        this.f2794a = i4;
        switch (i4) {
            case 14:
                List list = Collections.EMPTY_LIST;
                this.f2795b = list;
                this.f2796c = list;
                break;
            case 19:
                this.f2795b = new ArrayList();
                this.f2796c = new ArrayList();
                this.f2797d = new ArrayList();
                break;
            default:
                this.f2795b = new AtomicBoolean(false);
                new ConcurrentHashMap();
                this.f2796c = new ConcurrentHashMap();
                new ConcurrentHashMap();
                this.f2797d = new ConcurrentHashMap();
                break;
        }
    }

    public x0(String str) {
        this.f2794a = 13;
        ze.f fVar = new ze.f(12, false);
        this.f2796c = fVar;
        this.f2797d = fVar;
        this.f2795b = str;
    }

    public x0(androidx.lifecycle.y yVar) {
        this.f2794a = 1;
        this.f2795b = new androidx.lifecycle.x(yVar);
        this.f2796c = new Handler();
    }

    public x0(AppDatabase_Impl appDatabase_Impl) {
        this.f2794a = 0;
        this.f2795b = appDatabase_Impl;
        this.f2796c = new af.x2(3);
        this.f2797d = new af.x2(4);
    }

    public x0(androidx.lifecycle.g1 store, androidx.lifecycle.c1 c1Var, l4.c extras) {
        this.f2794a = 11;
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(extras, "extras");
        this.f2795b = store;
        this.f2796c = c1Var;
        this.f2797d = extras;
    }

    public x0(r8.i iVar) {
        this.f2794a = 8;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f2796c = new Object();
        this.f2795b = iVar;
    }

    public x0(ConnectivityManager connectivityManager, t6.k kVar) {
        this.f2794a = 12;
        this.f2795b = connectivityManager;
        this.f2796c = kVar;
        uf ufVar = new uf(this, 5);
        this.f2797d = ufVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), ufVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x0(u0.k kVar, String str, kg.a aVar) {
        this.f2794a = 15;
        this.f2795b = kVar;
        this.f2796c = str;
        this.f2797d = (kotlin.jvm.internal.n) aVar;
    }

    public x0(File root) {
        this.f2794a = 2;
        kotlin.jvm.internal.m.f(root, "root");
        this.f2795b = root;
        this.f2796c = j5.z(new af.y(this, 7));
        this.f2797d = new LinkedHashMap();
    }

    public x0(f2.e0 e0Var, x0 x0Var) {
        this.f2794a = 9;
        this.f2795b = e0Var;
        this.f2796c = x0Var;
        this.f2797d = e0Var.getValue();
    }
}
