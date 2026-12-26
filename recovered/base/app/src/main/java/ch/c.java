package ch;

import cg.i;
import ug.r0;
import zg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.f f5472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.f f5473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f5474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.f f5475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5477g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f5478h;

    public c(e eVar, Object obj, kg.f fVar, kg.f fVar2, i iVar, kg.f fVar3) {
        this.f5478h = eVar;
        this.f5471a = obj;
        this.f5472b = fVar;
        this.f5473c = fVar2;
        this.f5474d = iVar;
        this.f5475e = fVar3;
    }

    public final void a() {
        Object obj = this.f5476f;
        if (obj instanceof r) {
            ((r) obj).h(this.f5477g, this.f5478h.f5484a);
            return;
        }
        r0 r0Var = obj instanceof r0 ? (r0) obj : null;
        if (r0Var != null) {
            r0Var.a();
        }
    }
}
