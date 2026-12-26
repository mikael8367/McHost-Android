package xg;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 extends yg.b implements q0, g, yg.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36095f = AtomicReferenceFieldUpdater.newUpdater(h1.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36096e;

    public h1(Object obj) {
        this._state$volatile = obj;
    }

    @Override // yg.p
    public final g a(ag.h hVar, int i4, wg.a aVar) {
        return (((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != wg.a.f35066b) ? k.r(this, hVar, i4, aVar) : this;
    }

    @Override // xg.p0
    public final void b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0100 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:36:0x0096, B:38:0x009e, B:41:0x00a5, B:42:0x00a9, B:44:0x00ac, B:54:0x00cd, B:57:0x00dd, B:58:0x00f9, B:64:0x0109, B:61:0x0100, B:63:0x0106, B:46:0x00b2, B:50:0x00b9, B:21:0x0052, B:24:0x005d, B:35:0x0087), top: B:73:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:58:0x00f9->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00dc -> B:36:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // xg.g
    public final java.lang.Object collect(xg.h r18, ag.c r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xg.h1.collect(xg.h, ag.c):java.lang.Object");
    }

    @Override // yg.b
    public final yg.d d() {
        return new i1();
    }

    @Override // xg.p0
    public final boolean e(Object obj) {
        j(obj);
        return true;
    }

    @Override // xg.p0, xg.h
    public final Object emit(Object obj, ag.c cVar) {
        j(obj);
        return vf.r.f34459a;
    }

    @Override // yg.b
    public final yg.d[] f() {
        return new i1[2];
    }

    @Override // xg.f1
    public final Object getValue() {
        ea.r rVar = yg.c.f36620b;
        Object obj = f36095f.get(this);
        if (obj == rVar) {
            return null;
        }
        return obj;
    }

    public final boolean i(Object obj, Object obj2) {
        ea.r rVar = yg.c.f36620b;
        if (obj == null) {
            obj = rVar;
        }
        if (obj2 == null) {
            obj2 = rVar;
        }
        return k(obj, obj2);
    }

    public final void j(Object obj) {
        if (obj == null) {
            obj = yg.c.f36620b;
        }
        k(null, obj);
    }

    public final boolean k(Object obj, Object obj2) {
        int i4;
        yg.d[] dVarArr;
        ea.r rVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36095f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.m.a(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.m.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i10 = this.f36096e;
            if ((i10 & 1) != 0) {
                this.f36096e = i10 + 2;
                return true;
            }
            int i11 = i10 + 1;
            this.f36096e = i11;
            yg.d[] dVarArr2 = this.f36615a;
            while (true) {
                i1[] i1VarArr = (i1[]) dVarArr2;
                if (i1VarArr != null) {
                    for (i1 i1Var : i1VarArr) {
                        if (i1Var != null) {
                            AtomicReference atomicReference = i1Var.f36101a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (rVar = k.f36119d)) {
                                    break;
                                }
                                ea.r rVar2 = k.f36118c;
                                if (obj4 != rVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, rVar2)) {
                                            ((ug.m) obj4).resumeWith(vf.r.f34459a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, rVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i4 = this.f36096e;
                    if (i4 == i11) {
                        this.f36096e = i11 + 1;
                        return true;
                    }
                    dVarArr = this.f36615a;
                }
                dVarArr2 = dVarArr;
                i11 = i4;
            }
        }
    }
}
