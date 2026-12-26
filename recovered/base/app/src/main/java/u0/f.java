package u0;

import java.util.Map;
import l0.i2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33212b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f33213c;

    public f(g gVar, Object obj) {
        this.f33211a = obj;
        Map map = (Map) gVar.f33215a.get(obj);
        u.c cVar = new u.c(gVar, 6);
        i2 i2Var = l.f33224a;
        this.f33213c = new k(map, cVar);
    }
}
