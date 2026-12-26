package gf;

import af.m3;
import af.t3;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n2 f22672a = new n2();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(n4.a aVar, long j, m3 m3Var, cg.c cVar) {
        m2 m2Var;
        if (cVar instanceof m2) {
            m2Var = (m2) cVar;
            int i4 = m2Var.f22664c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m2Var.f22664c = i4 - Integer.MIN_VALUE;
            } else {
                m2Var = new m2(this, cVar);
            }
        } else {
            m2Var = new m2(this, cVar);
        }
        Object objR = m2Var.f22662a;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = m2Var.f22664c;
        if (i10 == 0) {
            n5.y(objR);
            ag.c cVar2 = null;
            t3 t3Var = new t3(ug.e0.g(aVar, null, new androidx.room.o0(m3Var, cVar2, 3), 3), cVar2, 14);
            m2Var.f22664c = 1;
            objR = ug.e0.R(j, t3Var, m2Var);
            if (objR == aVar2) {
                return aVar2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
        }
        return Boolean.valueOf(kotlin.jvm.internal.m.a(objR, Boolean.TRUE));
    }
}
