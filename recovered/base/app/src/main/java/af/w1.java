package af;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w1 implements l0.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f902d;

    public /* synthetic */ w1(int i4, Object obj, Object obj2, Object obj3) {
        this.f899a = i4;
        this.f900b = obj;
        this.f901c = obj2;
        this.f902d = obj3;
    }

    @Override // l0.c0
    public final void a() {
        switch (this.f899a) {
            case 0:
                n2 n2Var = (n2) this.f901c;
                p3 p3Var = (p3) this.f900b;
                if (p3Var != null) {
                    n2Var.f709a.j(p3Var, (o2) ((l0.t0) this.f902d).getValue());
                }
                n2Var.f712d.evictAll();
                n2Var.f713e = "";
                break;
            case 1:
                v0.r rVar = (v0.r) this.f900b;
                Object obj = this.f901c;
                rVar.remove(obj);
                ((s.l) this.f902d).f31732d.remove(obj);
                break;
            case 2:
                s4.l lVar = (s4.l) this.f900b;
                r4.k kVar = (r4.k) this.f901c;
                lVar.b().b(kVar);
                ((v0.r) this.f902d).remove(kVar);
                break;
            default:
                u0.f fVar = (u0.f) this.f900b;
                u0.g gVar = (u0.g) this.f901c;
                Map map = gVar.f33215a;
                Object obj2 = fVar.f33211a;
                if (fVar.f33212b) {
                    Map mapD = fVar.f33213c.d();
                    if (mapD.isEmpty()) {
                        map.remove(obj2);
                    } else {
                        map.put(obj2, mapD);
                    }
                }
                gVar.f33216b.remove(this.f902d);
                break;
        }
    }
}
