package b5;

import android.database.SQLException;
import androidx.room.b1;
import androidx.room.c1;
import cf.a5;
import cf.n5;
import cf.sj;
import cf.t5;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements c1, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.k f2098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5.a f2099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f2100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b1 f2101d;

    /* JADX WARN: Multi-variable type inference failed */
    public r(kg.e eVar, g5.a delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f2098a = (kotlin.jvm.internal.k) eVar;
        this.f2099b = delegate;
        this.f2100c = new AtomicInteger(0);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kg.e, kotlin.jvm.internal.k] */
    @Override // androidx.room.c1
    public final Object a(b1 b1Var, kg.e eVar, cg.i iVar) {
        Object objInvoke = this.f2098a.invoke(new q(this, b1Var, eVar, (ag.c) null), iVar);
        bg.a aVar = bg.a.f2840a;
        return objInvoke;
    }

    @Override // b5.e0
    public final g5.a b() {
        return this.f2099b;
    }

    @Override // androidx.room.c1
    public final Boolean c(ag.c cVar) {
        return Boolean.valueOf(this.f2101d != null || this.f2099b.g());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [kg.e, kotlin.jvm.internal.k] */
    @Override // androidx.room.x
    public final Object d(String str, kg.c cVar, cg.c cVar2) {
        o oVar;
        if (cVar2 instanceof o) {
            oVar = (o) cVar2;
            int i4 = oVar.f2088e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oVar.f2088e = i4 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar2);
            }
        } else {
            oVar = new o(this, cVar2);
        }
        Object objC = oVar.f2086c;
        Object obj = bg.a.f2840a;
        int i10 = oVar.f2088e;
        if (i10 == 0) {
            n5.y(objC);
            oVar.f2084a = str;
            oVar.f2085b = cVar;
            oVar.f2088e = 1;
            objC = c(oVar);
            if (objC != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objC);
            return objC;
        }
        cVar = oVar.f2085b;
        str = oVar.f2084a;
        n5.y(objC);
        if (((Boolean) objC).booleanValue()) {
            p pVar = new p(this, str, cVar, (ag.c) null);
            oVar.f2084a = null;
            oVar.f2085b = null;
            oVar.f2088e = 2;
            Object objInvoke = this.f2098a.invoke(pVar, oVar);
            return objInvoke == obj ? obj : objInvoke;
        }
        g5.c cVarJ0 = this.f2099b.j0(str);
        try {
            Object objInvoke2 = cVar.invoke(cVarJ0);
            t5.e(cVarJ0, null);
            return objInvoke2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(b1 b1Var, kg.e eVar, cg.c cVar) {
        n nVar;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i4 = nVar.f2083d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                nVar.f2083d = i4 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object objInvoke = nVar.f2081b;
        Object obj = bg.a.f2840a;
        int i10 = nVar.f2083d;
        AtomicInteger atomicInteger = this.f2100c;
        int i11 = 1;
        g5.a aVar = this.f2099b;
        try {
            if (i10 == 0) {
                n5.y(objInvoke);
                int iOrdinal = b1Var.ordinal();
                if (iOrdinal == 0) {
                    sj.f(aVar, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    sj.f(aVar, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    sj.f(aVar, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.f2101d = b1Var;
                }
                Object mVar = new m(this, 0);
                nVar.f2080a = 1;
                nVar.f2083d = 1;
                objInvoke = eVar.invoke(mVar, nVar);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = nVar.f2080a;
                n5.y(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.f2101d = null;
            }
            if (i11 != 0) {
                sj.f(aVar, "END TRANSACTION");
                return objInvoke;
            }
            sj.f(aVar, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.f2101d = null;
                    }
                    sj.f(aVar, "ROLLBACK TRANSACTION");
                } catch (SQLException e10) {
                    a5.f(th2, e10);
                }
                throw th3;
            }
        }
    }
}
