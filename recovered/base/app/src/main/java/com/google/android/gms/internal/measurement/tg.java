package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tg implements sg, dh {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f17663i = new String();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Level f17664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xg f17666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ah f17667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ih f17668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f17669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f17670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m6 f17671h;

    public tg(m6 m6Var, Level level) {
        Objects.requireNonNull(m6Var);
        this.f17671h = m6Var;
        d.f17102a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f17666c = null;
        this.f17667d = null;
        this.f17668e = null;
        this.f17669f = null;
        this.f17670g = null;
        za.b(level, "level");
        this.f17664a = level;
        this.f17665b = nanos;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [com.google.android.gms.internal.measurement.ih] */
    /* JADX WARN: Type inference failed for: r10v22, types: [com.google.android.gms.internal.measurement.jh] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.google.android.gms.internal.measurement.tg] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [com.google.android.gms.internal.measurement.ih] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [com.google.android.gms.internal.measurement.ih] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v31 */
    @Override // com.google.android.gms.internal.measurement.dh
    public final void a(String str, Object[] objArr) {
        boolean z2;
        xg xgVar;
        StackTraceElement[] stackTraceElementArr;
        int iL;
        int i4;
        ?? ghVar;
        ?? r10;
        fh fhVar;
        ah ahVar = this.f17667d;
        yg ygVar = ah.f17055a;
        if (ahVar == null) {
            ((i) d.f17102a).getClass();
            i.f17295b.getClass();
            this.f17667d = ygVar;
        }
        bh khVar = this.f17667d;
        if (khVar != ygVar) {
            xg xgVar2 = this.f17666c;
            if (xgVar2 != null && xgVar2.f17804f > 0) {
                za.b(khVar, "logSiteKey");
                int i10 = xgVar2.f17804f;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (wg.f17772f.equals(xgVar2.h(i11))) {
                        khVar = new kh(khVar, xgVar2.i(i11));
                    }
                }
            }
        } else {
            khVar = null;
        }
        h hVarC = c();
        int iA = hVarC.a();
        for (int i12 = 0; i12 < iA; i12++) {
            if (hVarC.h(i12).f17158a == "eye3tag") {
                if (hVarC.j(wg.f17767a) != null) {
                    break;
                }
                eh ehVar = wg.f17775i;
                if (hVarC.j(ehVar) != null) {
                    break;
                }
                d(ehVar, lh.SMALL);
                break;
            }
        }
        xg xgVar3 = this.f17666c;
        int i13 = -1;
        fh fhVar2 = ih.f17342a;
        if (xgVar3 != null) {
            if (khVar != null) {
                int i14 = rg.f17618d;
                if (xgVar3.j(wg.f17770d) != null) {
                    throw new ClassCastException();
                }
                xg xgVar4 = this.f17666c;
                og ogVar = pg.f17554d;
                Integer num = (Integer) xgVar4.j(wg.f17768b);
                if (num == null) {
                    ghVar = 0;
                } else {
                    pg pgVar = (pg) pg.f17554d.c(khVar, xgVar4);
                    AtomicLong atomicLong = pgVar.f17555c;
                    ghVar = pgVar;
                    if (atomicLong.incrementAndGet() < num.intValue()) {
                        ghVar = fhVar2;
                    }
                }
                xg xgVar5 = this.f17666c;
                og ogVar2 = jh.f17372d;
                Integer num2 = (Integer) xgVar5.j(wg.f17769c);
                if (num2 == null || num2.intValue() <= 0) {
                    r10 = 0;
                } else {
                    r10 = (jh) jh.f17372d.c(khVar, xgVar5);
                    AtomicInteger atomicInteger = r10.f17374c;
                    if ((((Random) jh.f17373e.get()).nextInt(num2.intValue()) == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) <= 0) {
                        r10 = fhVar2;
                    }
                }
                if (ghVar == 0) {
                    ghVar = r10;
                } else if (r10 != 0 && ghVar != fhVar2 && r10 != (fhVar = ih.f17343b)) {
                    if (r10 == fhVar2 || ghVar == fhVar) {
                        ghVar = r10;
                    } else {
                        ghVar = new gh(ghVar, r10);
                    }
                }
                this.f17668e = ghVar;
                z2 = ghVar != fhVar2;
            }
            xg xgVar6 = this.f17666c;
            eh ehVar2 = wg.f17775i;
            lh lhVar = (lh) xgVar6.j(ehVar2);
            if (lhVar != null) {
                xg xgVar7 = this.f17666c;
                if (xgVar7 != null && (iL = xgVar7.l(ehVar2)) >= 0) {
                    int i15 = iL + iL;
                    int i16 = i15 + 2;
                    while (true) {
                        i4 = xgVar7.f17804f;
                        if (i16 >= i4 + i4) {
                            break;
                        }
                        Object obj = xgVar7.f17803e[i16];
                        if (!obj.equals(ehVar2)) {
                            Object[] objArr2 = xgVar7.f17803e;
                            objArr2[i15] = obj;
                            objArr2[i15 + 1] = objArr2[i16 + 1];
                            i15 += 2;
                        }
                        i16 += 2;
                    }
                    xgVar7.f17804f = i4 - ((i16 - i15) >> 1);
                    while (i15 < i16) {
                        xgVar7.f17803e[i15] = null;
                        i15++;
                    }
                }
                h hVarC2 = c();
                eh ehVar3 = wg.f17767a;
                Throwable th2 = (Throwable) hVarC2.j(ehVar3);
                int i17 = lhVar.f17434a;
                String[] strArr = d0.f17103a;
                if (i17 <= 0 && i17 != -1) {
                    throw new IllegalArgumentException("invalid maximum depth: 0");
                }
                d0.f17104b.getClass();
                if (!(i17 == -1 || i17 > 0)) {
                    throw new IllegalArgumentException("maxDepth must be > 0 or -1");
                }
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                String name = tg.class.getName();
                int i18 = 3;
                boolean z8 = false;
                while (true) {
                    if (i18 >= stackTrace.length) {
                        i18 = -1;
                        break;
                    }
                    if (!stackTrace[i18].getClassName().equals(name)) {
                        if (z8) {
                            break;
                        }
                    } else {
                        z8 = true;
                    }
                    i18++;
                }
                if (i18 == -1) {
                    stackTraceElementArr = new StackTraceElement[0];
                } else {
                    int length = stackTrace.length - i18;
                    if (i17 <= 0 || i17 >= length) {
                        i17 = length;
                    }
                    stackTraceElementArr = new StackTraceElement[i17];
                    System.arraycopy(stackTrace, i18, stackTraceElementArr, 0, i17);
                }
                ch chVar = new ch(lhVar.toString(), th2);
                chVar.setStackTrace(stackTraceElementArr);
                d(ehVar3, chVar);
            }
        }
        ih ihVar = this.f17668e;
        if (ihVar != null) {
            hh hhVar = (hh) hh.f17292c.c(khVar, this.f17666c);
            AtomicInteger atomicInteger2 = hhVar.f17294b;
            AtomicBoolean atomicBoolean = hhVar.f17293a;
            int iIncrementAndGet = atomicInteger2.incrementAndGet();
            if (ihVar != fhVar2 && atomicBoolean.compareAndSet(false, true)) {
                try {
                    ihVar.a();
                    atomicBoolean.set(false);
                    atomicInteger2.addAndGet(-iIncrementAndGet);
                    i13 = (-1) + iIncrementAndGet;
                } catch (Throwable th3) {
                    atomicBoolean.set(false);
                    throw th3;
                }
            }
            if (z2 && i13 > 0 && (xgVar = this.f17666c) != null) {
                xgVar.k(wg.f17771e, Integer.valueOf(i13));
            }
            z2 &= i13 >= 0;
        }
        if (z2) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            this.f17670g = objArrCopyOf;
            for (Object obj2 : objArrCopyOf) {
            }
            if (str != f17663i) {
                b0 b0Var = b0.f17060c;
                this.f17669f = new g(str);
            }
            ((i) d.f17102a).getClass();
            w wVarB = n.f17468b.b();
            if (!wVarB.f17742a.isEmpty()) {
                h hVarC3 = c();
                vg vgVar = wg.f17774h;
                w wVar = (w) hVarC3.j(vgVar);
                if (wVar != null) {
                    v vVar = wVar.f17742a;
                    if (!vVar.isEmpty()) {
                        v vVar2 = wVarB.f17742a;
                        if (!vVar2.isEmpty()) {
                            wVar = new w(new v(vVar2, vVar));
                        }
                        wVarB = wVar;
                    }
                }
                d(vgVar, wVarB);
            }
            u2 u2Var = (u2) this.f17671h.f17458b;
            try {
                e0 e0Var = (e0) e0.f17136b.get();
                int i19 = e0Var.f17137a + 1;
                e0Var.f17137a = i19;
                if (i19 == 0) {
                    throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
                }
                try {
                    if (i19 <= 100) {
                        u2Var.f(this);
                    } else {
                        m6.b("unbounded recursion in log statement", this);
                    }
                    e0Var.close();
                } catch (Throwable th4) {
                    try {
                        e0Var.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            } catch (RuntimeException e10) {
                try {
                    u2Var.i(e10, this);
                } catch (RuntimeException e11) {
                    String name2 = e11.getClass().getName();
                    String message = e11.getMessage();
                    StringBuilder sb2 = new StringBuilder(name2.length() + 2 + String.valueOf(message).length());
                    sb2.append(name2);
                    sb2.append(": ");
                    sb2.append(message);
                    m6.b(sb2.toString(), this);
                    try {
                        e11.printStackTrace(System.err);
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.dh
    public final dh b(Throwable th2) {
        eh ehVar = wg.f17767a;
        za.b(ehVar, "metadata key");
        if (th2 != null) {
            d(ehVar, th2);
        }
        return this;
    }

    public final h c() {
        xg xgVar = this.f17666c;
        return xgVar != null ? xgVar : sh.f17646e;
    }

    public final void d(eh ehVar, Object obj) {
        if (this.f17666c == null) {
            xg xgVar = new xg();
            xgVar.f17803e = new Object[8];
            xgVar.f17804f = 0;
            this.f17666c = xgVar;
        }
        this.f17666c.k(ehVar, obj);
    }

    @Override // com.google.android.gms.internal.measurement.dh
    public final dh zzn() {
        zg zgVar = new zg();
        zgVar.f17876b = 0;
        if (this.f17667d == null) {
            this.f17667d = zgVar;
        }
        return this;
    }
}
