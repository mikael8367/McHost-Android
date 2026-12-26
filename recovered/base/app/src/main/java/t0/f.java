package t0;

import java.util.ArrayList;
import kotlin.jvm.internal.m;
import l0.i1;
import l0.k;
import l0.o;
import l0.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f32504a = new e(0, new long[0], new Object[0]);

    public static final int a(int i4, int i10) {
        return i4 << (((i10 % 10) * 3) + 1);
    }

    public static final a b(o oVar, int i4, vf.a aVar) throws Throwable {
        a aVar2;
        oVar.W(Integer.rotateLeft(i4, 1));
        Object objM = oVar.M();
        if (objM == k.f26310a) {
            aVar2 = new a(i4, aVar, true);
            oVar.i0(aVar2);
        } else {
            m.d(objM, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            aVar2 = (a) objM;
            if (!m.a(aVar2.f32496c, aVar)) {
                boolean z2 = aVar2.f32496c == null;
                aVar2.f32496c = aVar;
                if (!z2 && aVar2.f32495b) {
                    i1 i1Var = aVar2.f32497d;
                    if (i1Var != null) {
                        t tVar = i1Var.f26294b;
                        if (tVar != null) {
                            tVar.p(i1Var, null);
                        }
                        aVar2.f32497d = null;
                    }
                    ArrayList arrayList = aVar2.f32498e;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            i1 i1Var2 = (i1) arrayList.get(i10);
                            t tVar2 = i1Var2.f26294b;
                            if (tVar2 != null) {
                                tVar2.p(i1Var2, null);
                            }
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        oVar.s(false);
        return aVar2;
    }

    public static final boolean c(i1 i1Var, i1 i1Var2) {
        if (i1Var == null) {
            return true;
        }
        if (i1Var instanceof i1) {
            return !i1Var.a() || i1Var.equals(i1Var2) || m.a(i1Var.f26295c, i1Var2.f26295c);
        }
        return false;
    }
}
