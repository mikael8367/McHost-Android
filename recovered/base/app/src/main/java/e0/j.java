package e0;

import a2.y;
import q1.r;
import s1.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f20416c = new j(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f20417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f20418b;

    public j(r rVar, y yVar) {
        this.f20417a = rVar;
        this.f20418b = yVar;
    }

    public static j a(j jVar, w0 w0Var, y yVar, int i4) {
        r rVar = w0Var;
        if ((i4 & 1) != 0) {
            rVar = jVar.f20417a;
        }
        if ((i4 & 2) != 0) {
            yVar = jVar.f20418b;
        }
        return new j(rVar, yVar);
    }
}
