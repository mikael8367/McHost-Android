package gf;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import cf.f6;
import cf.n5;
import cf.t5;
import com.google.android.gms.internal.ads.b70;
import com.google.common.util.concurrent.ListenableFuture;
import com.mcdroid.MainActivity;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f22661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m1(l2 l2Var, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f22657a = 1;
        this.f22659c = l2Var;
        this.f22661e = (cg.i) cVar;
    }

    private final Object j(Object obj) {
        Object objC;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22658b;
        if (i4 == 0) {
            n5.y(obj);
            xg.g data = ((rb.b) this.f22660d).f31553c.getData();
            this.f22658b = 1;
            obj = xg.k.q(data, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        a4.c cVar = (a4.c) obj;
        return (cVar == null || (objC = cVar.c((a4.f) this.f22661e)) == null) ? this.f22659c : objC;
    }

    private final Object k(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22658b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        w3.g gVar = ((rb.b) this.f22660d).f31553c;
        af.s sVar = new af.s((a4.f) this.f22661e, (Long) this.f22659c, null, 20);
        this.f22658b = 1;
        Object objG = t5.g(gVar, sVar, this);
        return objG == aVar ? aVar : objG;
    }

    private final Object l(Object obj) {
        t.y0 y0Var = (t.y0) this.f22661e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22658b;
        if (i4 == 0) {
            n5.y(obj);
            l0.f1 f1Var = (l0.f1) this.f22660d;
            d6.f fVarW = l0.p.W(new s.n(y0Var, 0));
            b5.k kVar = new b5.k(5, f1Var, y0Var, (l0.t0) this.f22659c);
            this.f22658b = 1;
            if (fVarW.collect(kVar, this) == aVar) {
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
        r5.u uVar = (r5.u) this.f22661e;
        s5.a0 a0Var = (s5.a0) this.f22660d;
        a6.r rVar = a0Var.f31961a;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22658b;
        if (i4 == 0) {
            n5.y(obj);
            Context context = a0Var.f31962b;
            b6.o oVar = (b6.o) this.f22659c;
            c6.c cVar = a0Var.f31965e;
            this.f22658b = 1;
            String str = b6.n.f2159a;
            boolean z2 = rVar.f237q;
            Object obj2 = vf.r.f34459a;
            if (z2 && Build.VERSION.SDK_INT < 31) {
                c6.b bVar = cVar.f2974d;
                kotlin.jvm.internal.m.e(bVar, "taskExecutor.mainThreadExecutor");
                Object objP = ug.e0.P(ug.e0.r(bVar), new af.k2(uVar, rVar, oVar, context, null, 7), this);
                if (objP == aVar) {
                    obj2 = objP;
                }
            }
            if (obj2 != aVar) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        String str2 = s5.b0.f31984a;
        r5.v.e().a(str2, "Starting work for " + rVar.f224c);
        ListenableFuture listenableFutureStartWork = uVar.startWork();
        kotlin.jvm.internal.m.e(listenableFutureStartWork, "worker.startWork()");
        this.f22658b = 2;
        Object objA = s5.b0.a(listenableFutureStartWork, uVar, this);
        return objA == aVar ? aVar : objA;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:6:0x0012, B:17:0x003b, B:19:0x0043, B:20:0x0051, B:28:0x0068, B:14:0x002e, B:30:0x006b, B:31:0x006f, B:32:0x0070, B:13:0x0028, B:21:0x0052, B:23:0x005e), top: B:46:0x0006, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #0 {, blocks: (B:21:0x0052, B:23:0x005e), top: B:44:0x0052, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:6:0x0012, B:17:0x003b, B:19:0x0043, B:20:0x0051, B:28:0x0068, B:14:0x002e, B:30:0x006b, B:31:0x006f, B:32:0x0070, B:13:0x0028, B:21:0x0052, B:23:0x005e), top: B:46:0x0006, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0038 -> B:17:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object n(java.lang.Object r8) {
        /*
            r7 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r7.f22658b
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r1 = r7.f22661e
            wg.c r1 = (wg.c) r1
            java.lang.Object r4 = r7.f22660d
            wg.w r4 = (wg.w) r4
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L16
            goto L3b
        L16:
            r8 = move-exception
            goto L77
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            cf.n5.y(r8)
            java.lang.Object r8 = r7.f22659c
            r4 = r8
            wg.h r4 = (wg.h) r4
            wg.c r8 = new wg.c     // Catch: java.lang.Throwable -> L16
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L16
            r1 = r8
        L2e:
            r7.f22660d = r4     // Catch: java.lang.Throwable -> L16
            r7.f22661e = r1     // Catch: java.lang.Throwable -> L16
            r7.f22658b = r3     // Catch: java.lang.Throwable -> L16
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L16
            if (r8 != r0) goto L3b
            return r0
        L3b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L16
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L16
            if (r8 == 0) goto L71
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L16
            vf.r r8 = (vf.r) r8     // Catch: java.lang.Throwable -> L16
            java.util.concurrent.atomic.AtomicBoolean r8 = t1.j1.f32593b     // Catch: java.lang.Throwable -> L16
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r8 = v0.m.f33947b     // Catch: java.lang.Throwable -> L16
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L16
            java.util.concurrent.atomic.AtomicReference r6 = v0.m.f33954i     // Catch: java.lang.Throwable -> L66
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L66
            v0.b r6 = (v0.b) r6     // Catch: java.lang.Throwable -> L66
            n0.b r6 = r6.f33904h     // Catch: java.lang.Throwable -> L66
            if (r6 == 0) goto L68
            boolean r6 = r6.e()     // Catch: java.lang.Throwable -> L66
            if (r6 != r3) goto L68
            r5 = r3
            goto L68
        L66:
            r0 = move-exception
            goto L6f
        L68:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L16
            if (r5 == 0) goto L2e
            v0.m.a()     // Catch: java.lang.Throwable -> L16
            goto L2e
        L6f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L16
            throw r0     // Catch: java.lang.Throwable -> L16
        L71:
            r4.cancel(r2)
            vf.r r8 = vf.r.f34459a
            return r8
        L77:
            throw r8     // Catch: java.lang.Throwable -> L78
        L78:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L80
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L80:
            if (r2 != 0) goto L8c
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            r2.<init>(r1)
            r2.initCause(r8)
        L8c:
            r4.cancel(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.m1.n(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v2, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22657a) {
            case 0:
                return new m1((xe.g) this.f22661e, (l2) this.f22659c, cVar, 0);
            case 1:
                m1 m1Var = new m1((l2) this.f22659c, (kg.c) this.f22661e, cVar);
                m1Var.f22660d = obj;
                return m1Var;
            case 2:
                return new m1((l2) this.f22659c, cVar, 2);
            case 3:
                m1 m1Var2 = new m1((l2) this.f22659c, cVar, 3);
                m1Var2.f22661e = obj;
                return m1Var2;
            case 4:
                return new m1((l2) this.f22659c, (xe.g) this.f22660d, cVar);
            case 5:
                m1 m1Var3 = new m1((l2) this.f22659c, cVar, 5);
                m1Var3.f22661e = obj;
                return m1Var3;
            case 6:
                return new m1((androidx.lifecycle.p) this.f22660d, (SharedPreferences) this.f22661e, (l0.t0) this.f22659c, cVar, 6);
            case 7:
                return new m1((i0.i) this.f22660d, (i0.b) this.f22661e, (w.m) this.f22659c, cVar, 7);
            case 8:
                m1 m1Var4 = new m1((w.k) this.f22661e, (ea.l) this.f22659c, cVar, 8);
                m1Var4.f22660d = obj;
                return m1Var4;
            case 9:
                return new m1((kg.e) this.f22660d, this.f22661e, (ug.c0) this.f22659c, cVar, 9);
            case 10:
                m1 m1Var5 = new m1((kg.a) this.f22661e, (kg.e) this.f22659c, cVar, 10);
                m1Var5.f22660d = obj;
                return m1Var5;
            case 11:
                m1 m1Var6 = new m1((kg.f) this.f22661e, (b70) this.f22659c, cVar, 11);
                m1Var6.f22660d = obj;
                return m1Var6;
            case 12:
                m1 m1Var7 = new m1((kg.g) this.f22661e, (b70) this.f22659c, cVar, 12);
                m1Var7.f22660d = obj;
                return m1Var7;
            case 13:
                m1 m1Var8 = new m1((w.k) this.f22661e, (j0.h2) this.f22659c, cVar, 13);
                m1Var8.f22660d = obj;
                return m1Var8;
            case 14:
                m1 m1Var9 = new m1((l0.l1) this.f22661e, (l0.p0) this.f22659c, cVar, 14);
                m1Var9.f22660d = obj;
                return m1Var9;
            case 15:
                m1 m1Var10 = new m1((m1) this.f22661e, (l0.t0) this.f22659c, cVar, 15);
                m1Var10.f22660d = obj;
                return m1Var10;
            case 16:
                m1 m1Var11 = new m1((ag.h) this.f22661e, (xg.g) this.f22659c, cVar, 16);
                m1Var11.f22660d = obj;
                return m1Var11;
            case 17:
                return new m1((File) this.f22660d, (f6) this.f22661e, (l0.x0) this.f22659c, cVar, 17);
            case 18:
                return new m1((kg.a) this.f22660d, (File) this.f22661e, (l0.x0) this.f22659c, cVar, 18);
            case 19:
                return new m1((Context) this.f22661e, (l0.t0) this.f22659c, cVar, 19);
            case 20:
                return new m1((List) this.f22660d, (y.v) this.f22661e, (l0.h2) this.f22659c, cVar, 20);
            case 21:
                return new m1((androidx.lifecycle.p) this.f22660d, (Context) this.f22661e, (l0.t0) this.f22659c, cVar, 21);
            case 22:
                return new m1((qf.i0) this.f22660d, (Activity) this.f22661e, (i3.n) this.f22659c, cVar, 22);
            case 23:
                m1 m1Var12 = new m1((kg.e) this.f22661e, (r2.h) this.f22659c, cVar);
                m1Var12.f22660d = obj;
                return m1Var12;
            case 24:
                return new m1((rb.b) this.f22660d, (a4.f) this.f22661e, this.f22659c, cVar, 24);
            case 25:
                return new m1((rb.b) this.f22660d, (a4.f) this.f22661e, (Long) this.f22659c, cVar, 25);
            case 26:
                m1 m1Var13 = new m1((t.y0) this.f22661e, (l0.t0) this.f22659c, cVar, 26);
                m1Var13.f22660d = obj;
                return m1Var13;
            case 27:
                return new m1((s5.a0) this.f22660d, (r5.u) this.f22661e, (b6.o) this.f22659c, cVar, 27);
            case 28:
                return new m1((wg.h) this.f22659c, cVar, 28);
            default:
                m1 m1Var14 = new m1((ue.c0) this.f22661e, (MainActivity) this.f22659c, cVar, 29);
                m1Var14.f22660d = obj;
                return m1Var14;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22657a) {
            case 0:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((m1) create((j0.y2) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((m1) create((vf.g) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((m1) create((l0.f1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 21:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 22:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 23:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 24:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 25:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 26:
                return ((m1) create((l0.f1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 27:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 28:
                return ((m1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((m1) create((vf.l) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:428:0x080b  */
    /* JADX WARN: Code duplicated, block: B:432:0x081f  */
    /* JADX WARN: Code duplicated, block: B:435:0x0828  */
    /* JADX WARN: Code duplicated, block: B:438:0x0843  */
    /* JADX WARN: Code duplicated, block: B:440:0x0849  */
    /* JADX WARN: Code duplicated, block: B:443:0x0859 A[PHI: r0
      0x0859: PHI (r0v55 ve.h) = (r0v53 ve.h), (r0v53 ve.h), (r0v53 ve.h), (r0v71 ve.h) binds: [B:439:0x0847, B:441:0x0856, B:436:0x0840, B:406:0x07a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:445:0x085f A[Catch: all -> 0x07a0, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x07a0, blocks: (B:402:0x079b, B:445:0x085f), top: B:550:0x078d }] */
    /* JADX WARN: Code duplicated, block: B:448:0x0878  */
    /* JADX WARN: Code duplicated, block: B:521:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:602:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0771, code lost:
    
        if (r0 == r15) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x07d9, code lost:
    
        if (r0.r(r2) == r8) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0818, code lost:
    
        if (r4 == r8) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0875, code lost:
    
        if (r3.u(r0, r2) == r8) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x091e, code lost:
    
        if (r6 == r7) goto L483;
     */
    /* JADX WARN: Type inference failed for: r3v19, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r4v87, types: [cg.i, kg.e] */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(l2 l2Var, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.f22657a = 4;
        this.f22659c = l2Var;
        this.f22660d = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22657a = i4;
        this.f22659c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22657a = i4;
        this.f22661e = obj;
        this.f22659c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22657a = i4;
        this.f22660d = obj;
        this.f22661e = obj2;
        this.f22659c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m1(kg.e eVar, r2.h hVar, ag.c cVar) {
        super(2, cVar);
        this.f22657a = 23;
        this.f22661e = (cg.i) eVar;
        this.f22659c = hVar;
    }
}
