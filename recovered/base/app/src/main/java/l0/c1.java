package l0;

import android.view.Choreographer;
import cf.hj;
import cf.n5;
import cf.sj;
import java.util.ArrayList;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26243c;

    public c1(Choreographer choreographer, t1.q0 q0Var) {
        this.f26241a = 1;
        this.f26242b = choreographer;
        this.f26243c = q0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    @Override // l0.p0
    public final Object X(kg.c cVar, cg.c cVar2) {
        b1 b1Var;
        boolean z2;
        Object objR;
        c1 c1Var;
        switch (this.f26241a) {
            case 0:
                if (cVar2 instanceof b1) {
                    b1Var = (b1) cVar2;
                    int i4 = b1Var.f26239e;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        b1Var.f26239e = i4 - Integer.MIN_VALUE;
                    } else {
                        b1Var = new b1(this, cVar2);
                    }
                } else {
                    b1Var = new b1(this, cVar2);
                }
                Object obj = b1Var.f26237c;
                bg.a aVar = bg.a.f2840a;
                int i10 = b1Var.f26239e;
                if (i10 == 0) {
                    n5.y(obj);
                    com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) this.f26243c;
                    b1Var.f26235a = this;
                    b1Var.f26236b = cVar;
                    b1Var.f26239e = 1;
                    synchronized (zVar.f6057b) {
                        z2 = zVar.f6056a;
                    }
                    if (z2) {
                        objR = vf.r.f34459a;
                    } else {
                        ug.m mVar = new ug.m(1, hj.l(b1Var));
                        mVar.s();
                        synchronized (zVar.f6057b) {
                            ((ArrayList) zVar.f6058c).add(mVar);
                        }
                        mVar.u(new af.x1(21, zVar, mVar));
                        objR = mVar.r();
                        if (objR != aVar) {
                            objR = vf.r.f34459a;
                        }
                    }
                    if (objR != aVar) {
                        c1Var = this;
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                cVar = b1Var.f26236b;
                c1Var = b1Var.f26235a;
                n5.y(obj);
                p0 p0Var = (p0) c1Var.f26242b;
                b1Var.f26235a = null;
                b1Var.f26236b = null;
                b1Var.f26239e = 2;
                Object objX = p0Var.X(cVar, b1Var);
                if (objX != aVar) {
                    return objX;
                }
                return aVar;
            default:
                t1.q0 q0Var = (t1.q0) this.f26243c;
                ug.m mVar2 = new ug.m(1, hj.l(cVar2));
                mVar2.s();
                x xVar = new x(mVar2, this, cVar);
                if (kotlin.jvm.internal.m.a(q0Var.f32639b, (Choreographer) this.f26242b)) {
                    synchronized (q0Var.f32641d) {
                        q0Var.f32643f.add(xVar);
                        if (!q0Var.E) {
                            q0Var.E = true;
                            q0Var.f32639b.postFrameCallback(q0Var.F);
                        }
                        break;
                    }
                    mVar2.u(new p3(22, q0Var, xVar));
                } else {
                    ((Choreographer) this.f26242b).postFrameCallback(xVar);
                    mVar2.u(new p3(23, this, xVar));
                }
                Object objR2 = mVar2.r();
                bg.a aVar2 = bg.a.f2840a;
                return objR2;
        }
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        switch (this.f26241a) {
            case 0:
                break;
        }
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        switch (this.f26241a) {
            case 0:
                break;
        }
        return sj.h(this, gVar);
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        switch (this.f26241a) {
            case 0:
                break;
        }
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        switch (this.f26241a) {
            case 0:
                break;
        }
        return sj.q(this, hVar);
    }

    public c1(p0 p0Var) {
        this.f26241a = 0;
        this.f26242b = p0Var;
        this.f26243c = new com.google.android.gms.common.api.internal.z(10);
    }
}
