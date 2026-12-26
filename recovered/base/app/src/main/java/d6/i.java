package d6;

import a6.r;
import cf.n5;
import kotlin.jvm.internal.m;
import r5.v;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19424a;

    static {
        String strG = v.g("ConstraintTrkngWrkr");
        m.e(strG, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        f19424a = strG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(h1.g gVar, r rVar, cg.c cVar) {
        g gVar2;
        if (cVar instanceof g) {
            gVar2 = (g) cVar;
            int i4 = gVar2.f19421b;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gVar2.f19421b = i4 - Integer.MIN_VALUE;
            } else {
                gVar2 = new g(cVar);
            }
        } else {
            gVar2 = new g(cVar);
        }
        Object objO = gVar2.f19420a;
        bg.a aVar = bg.a.f2840a;
        int i10 = gVar2.f19421b;
        if (i10 == 0) {
            n5.y(objO);
            f fVar = new f(new androidx.room.m(6, gVar.m(rVar), new h(rVar, null, 0)), 0);
            gVar2.f19421b = 1;
            objO = k.o(fVar, gVar2);
            if (objO == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objO);
        }
        return new Integer(((w5.b) objO).f34720a);
    }
}
