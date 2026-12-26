package s1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements q1.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f31878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f31879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f31880e;

    public n0(int i4, int i10, Map map, kg.c cVar, o0 o0Var) {
        this.f31876a = i4;
        this.f31877b = i10;
        this.f31878c = map;
        this.f31879d = cVar;
        this.f31880e = o0Var;
    }

    @Override // q1.i0
    public final Map a() {
        return this.f31878c;
    }

    @Override // q1.i0
    public final void b() {
        this.f31879d.invoke(this.f31880e.D);
    }

    @Override // q1.i0
    public final int getHeight() {
        return this.f31877b;
    }

    @Override // q1.i0
    public final int getWidth() {
        return this.f31876a;
    }
}
