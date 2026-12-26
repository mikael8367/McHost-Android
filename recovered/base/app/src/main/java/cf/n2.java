package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n2 implements v8 {
    public final /* synthetic */ h0 C;
    public final /* synthetic */ j0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n6 f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n6 f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f4378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4379f;

    public n2(n6 n6Var, File file, v2 v2Var, w2 w2Var, boolean z2, h0 h0Var, j0 j0Var) {
        this.f4375b = n6Var;
        this.f4376c = file;
        this.f4377d = v2Var;
        this.f4378e = w2Var;
        this.f4379f = z2;
        this.C = h0Var;
        this.D = j0Var;
        this.f4374a = n6Var;
    }

    @Override // cf.v8, java.lang.AutoCloseable
    public final void close() {
        File file = this.f4376c;
        if (file != null) {
            file.delete();
        }
    }

    @Override // cf.v8
    public final n6 i() {
        return this.f4374a;
    }

    @Override // cf.v8
    public final Object s(File file, kg.h hVar, ag.c cVar) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new m2(this.f4379f, this.f4377d, file, this.C, hVar, this.D, this.f4375b, null), cVar);
    }

    @Override // cf.v8
    public final Object v(File file, kg.f fVar, ag.c cVar) throws Exception {
        File file2 = this.f4376c;
        if (file2 != null) {
            bh.e eVar = ug.p0.f33590a;
            Object objP = ug.e0.P(bh.d.f2868b, new af.k2(file2, file, fVar, this.f4375b, null, 11), cVar);
            if (objP == bg.a.f2840a) {
                return objP;
            }
        } else {
            t7 t7Var = t7.f4907a;
            Object objA = t7.f4907a.a(t7.f4908b, new af.l3(this.f4377d, this.f4378e, file, fVar, null, 5), cVar);
            if (objA == bg.a.f2840a) {
                return objA;
            }
        }
        return vf.r.f34459a;
    }
}
