package x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface o {
    Object b(Object obj, kg.e eVar);

    boolean d(kg.c cVar);

    default o j(o oVar) {
        return oVar == l.f35300a ? this : new i(this, oVar);
    }
}
