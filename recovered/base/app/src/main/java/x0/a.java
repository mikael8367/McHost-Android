package x0;

import d0.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f35282a = new d(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f35283b = new d(1.0f);

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final o b(o oVar, kg.f fVar) {
        return oVar.j(new j(fVar));
    }

    public static final o c(l0.o oVar, o oVar2) {
        if (oVar2.d(k.f35299a)) {
            return oVar2;
        }
        oVar.W(1219399079);
        o oVar3 = (o) oVar2.b(l.f35300a, new s(oVar, 19));
        oVar.s(false);
        return oVar3;
    }
}
