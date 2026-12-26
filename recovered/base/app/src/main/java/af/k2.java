package af;

import android.content.Context;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import cf.bd;
import cf.be;
import cf.cd;
import cf.fe;
import cf.hj;
import cf.jb;
import cf.jd;
import cf.kj;
import cf.n5;
import cf.n6;
import cf.p4;
import cf.q7;
import cf.sb;
import cf.th;
import cf.u6;
import cf.u8;
import cf.wa;
import cf.z6;
import com.google.android.gms.internal.ads.q41;
import com.google.android.gms.internal.ads.tk0;
import com.google.common.util.concurrent.ListenableFuture;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f651f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(n2 n2Var, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f646a = 1;
        this.f648c = n2Var;
        this.f649d = gVar;
        this.f650e = t0Var;
        this.f651f = t0Var2;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [cg.i, kg.c] */
    private final Object j(Object obj) throws Throwable {
        Mutex mutex;
        Throwable th2;
        Object objPutIfAbsent;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) this.f650e;
            try {
                n5.y(obj);
                kotlin.jvm.internal.m.c(mutex);
                mutex.Q(null);
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                kotlin.jvm.internal.m.c(mutex);
                mutex.Q(null);
                throw th2;
            }
        }
        n5.y(obj);
        ConcurrentHashMap concurrentHashMap = ((wa) this.f651f).f5189o;
        String str = (String) this.f648c;
        Object bVar = concurrentHashMap.get(str);
        if (bVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (bVar = new dh.b()))) != null) {
            bVar = objPutIfAbsent;
        }
        Mutex mutex2 = (Mutex) bVar;
        if (!mutex2.tryLock()) {
            throw new be("Another plugin operation is in progress for this server. Please retry.", null);
        }
        try {
            kg.c r7 = (cg.i) this.f649d;
            this.f650e = mutex2;
            this.f647b = 1;
            Object objInvoke = r7.invoke(this);
            if (objInvoke == aVar) {
                return aVar;
            }
            mutex = mutex2;
            obj = objInvoke;
            kotlin.jvm.internal.m.c(mutex);
            mutex.Q(null);
            return obj;
        } catch (Throwable th4) {
            mutex = mutex2;
            th2 = th4;
            kotlin.jvm.internal.m.c(mutex);
            mutex.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:52:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
    
        if (r0 == r7) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.k2.k(java.lang.Object):java.lang.Object");
    }

    private final Object l(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 == 0) {
            n5.y(obj);
            fe feVar = ((wa) this.f650e).f5190p;
            String str = (String) this.f651f;
            File file = (File) this.f648c;
            List listE = th.E((we.b) this.f649d);
            this.f647b = 1;
            if (feVar.b(str, file, listE, wf.t.f35060a, wf.u.f35061a, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }

    private final Object m(Object obj) throws Throwable {
        long j;
        q7 q7Var = (q7) this.f649d;
        jb jbVar = (jb) this.f650e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        z6 z6Var = (z6) ((we.m) this.f651f).f35031a;
        File parentFile = ((File) this.f648c).getParentFile();
        kotlin.jvm.internal.m.e(parentFile, "getParentFile(...)");
        if (q7Var == q7.f4674c) {
            j = 268435456;
        } else {
            j = wf.m.e0(wf.l.W(new q7[]{q7.f4673b, q7.f4672a}), q7Var) ? 134217728L : 16777216L;
        }
        this.f650e = null;
        this.f647b = 1;
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new u6(j, q7Var, parentFile, jbVar, z6Var, null), this);
        return objP == aVar ? aVar : objP;
    }

    private final Object n(Object obj) {
        jb jbVar = (jb) this.f650e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        sb sbVar = (sb) this.f651f;
        kg.e eVar = (kg.e) this.f648c;
        q7 q7Var = (q7) this.f649d;
        this.f650e = null;
        this.f647b = 1;
        Object objW0 = cf.d.w0(sbVar, eVar, q7Var, jbVar, this);
        return objW0 == aVar ? aVar : objW0;
    }

    private final Object o(Object obj) throws Throwable {
        Mutex mutex;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 == 0) {
            n5.y(obj);
            ug.e0.p((ug.c0) this.f651f);
            tk0 tk0Var = (tk0) this.f648c;
            cg.i iVar = (cg.i) this.f649d;
            dh.b bVar = (dh.b) tk0Var.f13270b;
            this.f651f = bVar;
            this.f650e = iVar;
            this.f647b = 1;
            if (hj.w(q41.f11894a, bVar, this) != aVar) {
                hj.l(this).resumeWith(vf.r.f34459a);
            }
            return aVar;
        }
        if (i4 != 1) {
            mutex = (Mutex) this.f651f;
            try {
                n5.y(obj);
                Mutex.unlock$default(mutex, null, 1, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                Mutex.unlock$default(mutex, null, 1, null);
                throw th;
            }
        }
        kg.e eVar = (kg.e) ((cg.i) this.f650e);
        Mutex mutex2 = (Mutex) this.f651f;
        n5.y(obj);
        try {
            this.f651f = mutex2;
            this.f650e = null;
            this.f647b = 2;
            obj = ug.e0.m(eVar, this);
            if (obj == aVar) {
                return aVar;
            }
            mutex = mutex2;
            Mutex.unlock$default(mutex, null, 1, null);
            return obj;
        } catch (Throwable th3) {
            th = th3;
            mutex = mutex2;
            Mutex.unlock$default(mutex, null, 1, null);
            throw th;
        }
    }

    private final Object p(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 == 0) {
            n5.y(obj);
            h1.g gVar = (h1.g) this.f650e;
            a6.r rVar = (a6.r) this.f651f;
            this.f647b = 1;
            obj = d6.i.a(gVar, rVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        ((AtomicInteger) this.f648c).set(((Number) obj).intValue());
        ((ListenableFuture) this.f649d).cancel(true);
        return vf.r.f34459a;
    }

    private final Object q(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f650e;
        r5.u uVar = (r5.u) this.f651f;
        h1.g gVar = (h1.g) this.f648c;
        a6.r rVar = (a6.r) this.f649d;
        this.f647b = 1;
        Object objA = ConstraintTrackingWorker.a(constraintTrackingWorker, uVar, gVar, rVar, this);
        return objA == aVar ? aVar : objA;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:142|51|55) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:118|150|119|123|(1:128)(1:129)|130) */
    /* JADX WARN: Code duplicated, block: B:129:0x0295  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01da, code lost:
    
        if (ug.e0.n(com.unity3d.ads.core.domain.WebViewScreenCapture.CACHE_TTL_MS, r18) == r2) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x021f, code lost:
    
        cf.n5.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02a3, code lost:
    
        if (ug.e0.n(com.unity3d.ads.adplayer.DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, r18) == r2) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0102, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
    
        cf.n5.i(r0);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x02a3 -> B:133:0x02a6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object r(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.k2.r(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.util.Map] */
    private final Object s(Object obj) throws IOException {
        jd jdVar = (jd) this.f649d;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i4 == 0) {
                n5.y(obj);
                URLConnection uRLConnectionOpenConnection = gd.d.a((gd.d) this.f650e).openConnection();
                kotlin.jvm.internal.m.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry entry : this.f651f.entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    e5.a aVar2 = (e5.a) this.f648c;
                    this.f647b = 1;
                    if (aVar2.invoke(jSONObject, this) == aVar) {
                        return aVar;
                    }
                } else {
                    this.f647b = 2;
                    jdVar.invoke("Bad response code: " + responseCode, this);
                    if (rVar == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i4 != 1 && i4 != 2 && i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = e10.toString();
            }
            this.f647b = 3;
            jdVar.invoke(message, this);
            if (rVar == aVar) {
                return aVar;
            }
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r2.collect(r6, r23) == r0) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object t(java.lang.Object r24) {
        /*
            r23 = this;
            r1 = r23
            bg.a r0 = bg.a.f2840a
            int r2 = r1.f647b
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L25
            if (r2 == r4) goto L21
            if (r2 != r3) goto L19
            cf.n5.y(r24)     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            goto Lc1
        L14:
            r0 = move-exception
            goto L70
        L16:
            r0 = move-exception
            goto Lc4
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L21:
            cf.n5.y(r24)
            goto L33
        L25:
            cf.n5.y(r24)
            r1.f647b = r4
            r6 = 350(0x15e, double:1.73E-321)
            java.lang.Object r2 = ug.e0.n(r6, r1)
            if (r2 != r0) goto L33
            goto L6f
        L33:
            java.lang.Object r2 = r1.f650e     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            gf.l r2 = (gf.l) r2     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            cf.dk r2 = r2.f22538e     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r4 = r1.f651f     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            cf.c0 r4 = (cf.c0) r4     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r6 = r1.f648c     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            cf.u8 r6 = (cf.u8) r6     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r2.getClass()     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            cf.fd r7 = new cf.fd     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r7.<init>(r2, r6, r4, r5)     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            xg.d r2 = xg.k.j(r7)     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            androidx.room.f1 r6 = new androidx.room.f1     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r4 = r1.f651f     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r7 = r4
            cf.c0 r7 = (cf.c0) r7     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r4 = r1.f650e     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r8 = r4
            gf.l r8 = (gf.l) r8     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r4 = r1.f649d     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r9 = r4
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r4 = r1.f648c     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r10 = r4
            cf.u8 r10 = (cf.u8) r10     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r11 = 2
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            r1.f647b = r3     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            java.lang.Object r2 = r2.collect(r6, r1)     // Catch: java.lang.Exception -> L14 java.util.concurrent.CancellationException -> L16
            if (r2 != r0) goto Lc1
        L6f:
            return r0
        L70:
            java.lang.Object r2 = r1.f650e
            gf.l r2 = (gf.l) r2
            xg.h1 r2 = r2.f22540g
            java.lang.Object r3 = r2.getValue()
            r6 = r3
            gf.j r6 = (gf.j) r6
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L9f
            android.content.Context r0 = qf.c.f30553c
            if (r0 == 0) goto L9d
            r3 = 2131756250(0x7f1004da, float:1.9143402E38)
            java.lang.String r0 = r0.getString(r3)     // Catch: java.lang.Throwable -> L8f
            goto L94
        L8f:
            r0 = move-exception
            vf.h r0 = cf.n5.i(r0)
        L94:
            boolean r3 = r0 instanceof vf.h
            if (r3 == 0) goto L99
            r0 = r5
        L99:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L9f
        L9d:
            java.lang.String r0 = "Catalog unavailable."
        L9f:
            r11 = r0
            r21 = 0
            r22 = 65511(0xffe7, float:9.18E-41)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            gf.j r0 = gf.j.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r2.getClass()
            r2.k(r5, r0)
        Lc1:
            vf.r r0 = vf.r.f34459a
            return r0
        Lc4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: af.k2.t(java.lang.Object):java.lang.Object");
    }

    private final Object u(Object obj) {
        Object value;
        gf.m mVarA;
        Object objA;
        Object value2;
        gf.m mVarA2;
        String str = (String) this.f648c;
        gf.u uVar = (gf.u) this.f651f;
        xg.h1 h1Var = uVar.f22773c;
        ug.c0 c0Var = (ug.c0) this.f650e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        try {
            if (i4 == 0) {
                n5.y(obj);
                cf.g3 g3Var = uVar.f22772b;
                cf.k0 k0Var = (cf.k0) this.f649d;
                this.f650e = c0Var;
                this.f647b = 1;
                objA = g3Var.a(str, k0Var, this);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                objA = obj;
            }
            cf.l0 l0Var = (cf.l0) objA;
            ug.e0.p(c0Var);
            do {
                value2 = h1Var.getValue();
                mVarA2 = (gf.m) value2;
                if (kotlin.jvm.internal.m.a(mVarA2.f22630a, str)) {
                    mVarA2 = gf.m.a(mVarA2, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, l0Var, null, null, null, null, 65011199);
                }
            } while (!h1Var.i(value2, mVarA2));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            ug.e0.p(c0Var);
            do {
                value = h1Var.getValue();
                mVarA = (gf.m) value;
                if (kotlin.jvm.internal.m.a(mVarA.f22630a, str)) {
                    mVarA = gf.m.a(mVarA, null, null, 0, 0, 0, false, gf.u.f(e11), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108223);
                }
            } while (!h1Var.i(value, mVarA));
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[Catch: all -> 0x002a, Exception -> 0x003e, CancellationException -> 0x0041, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0041, Exception -> 0x003e, blocks: (B:42:0x00cb, B:43:0x00cd, B:45:0x00dc, B:46:0x0119, B:33:0x00a6, B:35:0x00ac, B:49:0x0120, B:41:0x00c4, B:16:0x0038, B:32:0x009f, B:21:0x0044, B:29:0x0094, B:26:0x008b), top: B:80:0x0013, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[Catch: all -> 0x002a, Exception -> 0x003e, CancellationException -> 0x0041, TryCatch #5 {CancellationException -> 0x0041, Exception -> 0x003e, blocks: (B:42:0x00cb, B:43:0x00cd, B:45:0x00dc, B:46:0x0119, B:33:0x00a6, B:35:0x00ac, B:49:0x0120, B:41:0x00c4, B:16:0x0038, B:32:0x009f, B:21:0x0044, B:29:0x0094, B:26:0x008b), top: B:80:0x0013, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00be, code lost:
    
        if (r7 == r0) goto L38;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00be -> B:39:0x00c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object v(java.lang.Object r38) {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.k2.v(java.lang.Object):java.lang.Object");
    }

    private final Object w(Object obj) {
        bd bdVar = (bd) this.f648c;
        kotlin.jvm.internal.c0 c0Var = (kotlin.jvm.internal.c0) this.f651f;
        gf.z zVar = (gf.z) this.f650e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f647b;
        if (i4 == 0) {
            n5.y(obj);
            p4 p4Var = zVar.f22866b;
            Context context = zVar.f22874k;
            xe.g gVar = (xe.g) c0Var.f26126a;
            p4Var.getClass();
            new File(p4.w(context, gVar), "server.jar.part").delete();
            kj kjVar = zVar.f22865a;
            xe.g gVarA = xe.g.a((xe.g) c0Var.f26126a, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, bdVar.name(), null, null, null, (String) this.f649d, null, null, null, null, null, null, -570425345, 63);
            this.f647b = 1;
            if (kjVar.e(gVarA, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        xg.h1 h1Var = zVar.D;
        cd cdVar = new cd(bdVar, 0L, null, (String) this.f649d, 6);
        h1Var.getClass();
        h1Var.k(null, cdVar);
        return vf.r.f34459a;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v12, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v8, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r3v1, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r6v3, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f646a) {
            case 0:
                return new k2((n2) this.f648c, (xe.g) this.f649d, (l0.y0) this.f651f, cVar);
            case 1:
                return new k2((n2) this.f648c, (xe.g) this.f649d, (l0.t0) this.f650e, (l0.t0) this.f651f, cVar);
            case 2:
                return new k2((kg.c) this.f650e, (kg.a) this.f651f, (l0.t0) this.f648c, (l0.t0) this.f649d, cVar);
            case 3:
                return new k2((dh.b) this.f648c, (kg.e) this.f649d, cVar);
            case 4:
                k2 k2Var = new k2((androidx.lifecycle.p) this.f651f, (androidx.lifecycle.o) this.f648c, (kg.e) this.f649d, cVar);
                k2Var.f650e = obj;
                return k2Var;
            case 5:
                k2 k2Var2 = new k2((androidx.room.m0) this.f651f, (ug.m) this.f648c, (androidx.room.o0) this.f649d, cVar, 5);
                k2Var2.f650e = obj;
                return k2Var2;
            case 6:
                k2 k2Var3 = new k2((androidx.room.m1) this.f651f, (int[]) this.f648c, (String[]) this.f649d, cVar, 6);
                k2Var3.f650e = obj;
                return k2Var3;
            case 7:
                return new k2((r5.u) this.f650e, (a6.r) this.f651f, (b6.o) this.f648c, (Context) this.f649d, cVar, 7);
            case 8:
                return new k2((bf.l0) this.f650e, (bf.e) this.f651f, (String) this.f648c, (bf.g2) this.f649d, cVar, 8);
            case 9:
                return new k2((ServerService) this.f650e, (bf.c2) this.f651f, (bf.r0) this.f648c, (String) this.f649d, cVar, 9);
            case 10:
                return new k2((bf.g3) this.f650e, (androidx.lifecycle.p) this.f651f, (bf.p3) this.f648c, (l0.t0) this.f649d, cVar, 10);
            case 11:
                return new k2((File) this.f650e, (File) this.f651f, (kg.f) this.f648c, (n6) this.f649d, cVar, 11);
            case 12:
                return new k2((cf.g3) this.f648c, (String) this.f649d, cVar, 12);
            case 13:
                return new k2((we.b) this.f651f, (String) this.f648c, (wa) this.f649d, cVar, 13);
            case 14:
                k2 k2Var4 = new k2((wa) this.f651f, (String) this.f648c, cVar);
                k2Var4.f650e = obj;
                return k2Var4;
            case 15:
                return new k2((wa) this.f651f, (String) this.f648c, (kg.c) this.f649d, cVar);
            case 16:
                k2 k2Var5 = new k2((wa) this.f648c, (String) this.f649d, cVar, 16);
                k2Var5.f651f = obj;
                return k2Var5;
            case 17:
                return new k2((wa) this.f650e, (String) this.f651f, (File) this.f648c, (we.b) this.f649d, cVar, 17);
            case 18:
                k2 k2Var6 = new k2((we.m) this.f651f, (File) this.f648c, (q7) this.f649d, cVar, 18);
                k2Var6.f650e = obj;
                return k2Var6;
            case 19:
                k2 k2Var7 = new k2((sb) this.f651f, (kg.e) this.f648c, (q7) this.f649d, cVar, 19);
                k2Var7.f650e = obj;
                return k2Var7;
            case 20:
                k2 k2Var8 = new k2((tk0) this.f648c, (kg.e) this.f649d, cVar);
                k2Var8.f651f = obj;
                return k2Var8;
            case 21:
                return new k2((h1.g) this.f650e, (a6.r) this.f651f, (AtomicInteger) this.f648c, (ListenableFuture) this.f649d, cVar, 21);
            case 22:
                return new k2((ConstraintTrackingWorker) this.f650e, (r5.u) this.f651f, (h1.g) this.f648c, (a6.r) this.f649d, cVar, 22);
            case 23:
                k2 k2Var9 = new k2((ServerProcess) this.f648c, (ServerService) this.f649d, cVar, 23);
                k2Var9.f651f = obj;
                return k2Var9;
            case 24:
                return new k2((gd.d) this.f650e, this.f651f, (e5.a) this.f648c, (jd) this.f649d, cVar, 24);
            case 25:
                return new k2((gf.l) this.f650e, (cf.c0) this.f651f, (u8) this.f648c, (List) this.f649d, cVar, 25);
            case 26:
                k2 k2Var10 = new k2((gf.u) this.f651f, (String) this.f648c, (cf.k0) this.f649d, cVar, 26);
                k2Var10.f650e = obj;
                return k2Var10;
            case 27:
                return new k2((gf.u) this.f648c, (String) this.f649d, cVar, 27);
            case 28:
                return new k2((gf.z) this.f650e, (kotlin.jvm.internal.c0) this.f651f, (bd) this.f648c, (String) this.f649d, cVar, 28);
            default:
                k2 k2Var11 = new k2((gf.l2) this.f651f, (String) this.f648c, (kg.c) this.f649d, cVar);
                k2Var11.f650e = obj;
                return k2Var11;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f646a) {
            case 0:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                ((k2) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 7:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((k2) create((jb) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((k2) create((jb) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 21:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 22:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 23:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 24:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 25:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 26:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 27:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 28:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((k2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:261:0x0570  */
    /* JADX WARN: Code duplicated, block: B:264:0x0596  */
    /* JADX WARN: Code duplicated, block: B:306:0x068d A[PHI: r3
      0x068d: PHI (r3v42 xg.h) = (r3v40 xg.h), (r3v41 xg.h), (r3v47 xg.h) binds: [B:299:0x066c, B:304:0x068a, B:296:0x064d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:506:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v186, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r2v18, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r2v47, types: [ag.e] */
    /* JADX WARN: Type inference failed for: r7v2, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r9v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:257:0x052d -> B:259:0x0530). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:261:0x0570
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.k2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(n2 n2Var, xe.g gVar, l0.y0 y0Var, ag.c cVar) {
        super(2, cVar);
        this.f646a = 0;
        this.f648c = n2Var;
        this.f649d = gVar;
        this.f651f = y0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(androidx.lifecycle.p pVar, androidx.lifecycle.o oVar, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f646a = 4;
        this.f651f = pVar;
        this.f648c = oVar;
        this.f649d = (cg.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(wa waVar, String str, ag.c cVar) {
        super(2, cVar);
        this.f646a = 14;
        this.f651f = waVar;
        this.f648c = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(wa waVar, String str, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f646a = 15;
        this.f651f = waVar;
        this.f648c = str;
        this.f649d = (cg.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(tk0 tk0Var, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f646a = 20;
        this.f648c = tk0Var;
        this.f649d = (cg.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(dh.b bVar, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f646a = 3;
        this.f648c = bVar;
        this.f649d = (cg.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(gf.l2 l2Var, String str, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f646a = 29;
        this.f651f = l2Var;
        this.f648c = str;
        this.f649d = (cg.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f646a = i4;
        this.f648c = obj;
        this.f649d = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f646a = i4;
        this.f651f = obj;
        this.f648c = obj2;
        this.f649d = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f646a = i4;
        this.f650e = obj;
        this.f651f = obj2;
        this.f648c = obj3;
        this.f649d = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k2(kg.c cVar, kg.a aVar, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar2) {
        super(2, cVar2);
        this.f646a = 2;
        this.f650e = (cg.i) cVar;
        this.f651f = aVar;
        this.f648c = t0Var;
        this.f649d = t0Var2;
    }
}
