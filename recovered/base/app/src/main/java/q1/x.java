package q1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f30232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f30233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f30234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f30235f;

    public x(int i4, int i10, Map map, y yVar, d0 d0Var, kg.c cVar) {
        this.f30230a = i4;
        this.f30231b = i10;
        this.f30232c = map;
        this.f30233d = yVar;
        this.f30234e = d0Var;
        this.f30235f = cVar;
    }

    @Override // q1.i0
    public final Map a() {
        return this.f30232c;
    }

    @Override // q1.i0
    public final void b() {
        s1.t tVar;
        androidx.compose.ui.node.a aVar = this.f30234e.f30171a;
        boolean zV = this.f30233d.V();
        kg.c cVar = this.f30235f;
        if (!zV || (tVar = ((s1.u) aVar.S.f6747c).f31907d0) == null) {
            cVar.invoke(((s1.u) aVar.S.f6747c).D);
        } else {
            cVar.invoke(tVar.D);
        }
    }

    @Override // q1.i0
    public final int getHeight() {
        return this.f30231b;
    }

    @Override // q1.i0
    public final int getWidth() {
        return this.f30230a;
    }
}
