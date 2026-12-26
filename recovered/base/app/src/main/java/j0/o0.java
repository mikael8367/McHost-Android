package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0.r f24424b;

    public /* synthetic */ o0(v0.r rVar, int i4) {
        this.f24423a = i4;
        this.f24424b = rVar;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        switch (this.f24423a) {
            case 0:
                w.j jVar = (w.j) obj;
                boolean z2 = jVar instanceof w.h;
                v0.r rVar = this.f24424b;
                if (z2) {
                    rVar.add(jVar);
                } else if (jVar instanceof w.i) {
                    rVar.remove(((w.i) jVar).f34481a);
                } else if (jVar instanceof w.d) {
                    rVar.add(jVar);
                } else if (jVar instanceof w.e) {
                    rVar.remove(((w.e) jVar).f34473a);
                } else if (jVar instanceof w.m) {
                    rVar.add(jVar);
                } else if (jVar instanceof w.n) {
                    rVar.remove(((w.n) jVar).f34485a);
                } else if (jVar instanceof w.l) {
                    rVar.remove(((w.l) jVar).f34483a);
                }
                break;
            case 1:
                w.j jVar2 = (w.j) obj;
                boolean z8 = jVar2 instanceof w.h;
                v0.r rVar2 = this.f24424b;
                if (z8) {
                    rVar2.add(jVar2);
                } else if (jVar2 instanceof w.i) {
                    rVar2.remove(((w.i) jVar2).f34481a);
                } else if (jVar2 instanceof w.d) {
                    rVar2.add(jVar2);
                } else if (jVar2 instanceof w.e) {
                    rVar2.remove(((w.e) jVar2).f34473a);
                } else if (jVar2 instanceof w.m) {
                    rVar2.add(jVar2);
                } else if (jVar2 instanceof w.n) {
                    rVar2.remove(((w.n) jVar2).f34485a);
                } else if (jVar2 instanceof w.l) {
                    rVar2.remove(((w.l) jVar2).f34483a);
                } else if (jVar2 instanceof w.b) {
                    rVar2.add(jVar2);
                } else if (jVar2 instanceof w.c) {
                    rVar2.remove(((w.c) jVar2).f34472a);
                } else if (jVar2 instanceof w.a) {
                    rVar2.remove(((w.a) jVar2).f34471a);
                }
                break;
            default:
                w.j jVar3 = (w.j) obj;
                boolean z10 = jVar3 instanceof w.h;
                v0.r rVar3 = this.f24424b;
                if (z10) {
                    rVar3.add(jVar3);
                } else if (jVar3 instanceof w.i) {
                    rVar3.remove(((w.i) jVar3).f34481a);
                } else if (jVar3 instanceof w.d) {
                    rVar3.add(jVar3);
                } else if (jVar3 instanceof w.e) {
                    rVar3.remove(((w.e) jVar3).f34473a);
                } else if (jVar3 instanceof w.m) {
                    rVar3.add(jVar3);
                } else if (jVar3 instanceof w.n) {
                    rVar3.remove(((w.n) jVar3).f34485a);
                } else if (jVar3 instanceof w.l) {
                    rVar3.remove(((w.l) jVar3).f34483a);
                } else if (jVar3 instanceof w.b) {
                    rVar3.add(jVar3);
                } else if (jVar3 instanceof w.c) {
                    rVar3.remove(((w.c) jVar3).f34472a);
                } else if (jVar3 instanceof w.a) {
                    rVar3.remove(((w.a) jVar3).f34471a);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
