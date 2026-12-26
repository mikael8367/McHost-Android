package ue;

import androidx.lifecycle.q0;
import com.google.android.gms.common.api.internal.j0;
import gf.c3;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f33477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f33478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f33479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f33480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f33481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f33482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f33483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f33484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f33485i;
    public final i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f33486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f33487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f33488m;

    public j(f fVar, b bVar, q0 q0Var) {
        this.f33477a = q0Var;
        this.f33478b = new i(fVar, this, 0);
        this.f33479c = new i(fVar, this, 1);
        this.f33480d = new i(fVar, this, 2);
        this.f33481e = new i(fVar, this, 3);
        this.f33482f = new i(fVar, this, 4);
        this.f33483g = new i(fVar, this, 5);
        this.f33484h = new i(fVar, this, 6);
        this.f33485i = new i(fVar, this, 7);
        this.j = new i(fVar, this, 8);
        this.f33486k = new i(fVar, this, 9);
        this.f33487l = new i(fVar, this, 10);
        this.f33488m = new i(fVar, this, 11);
    }

    @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
    public final Map getHiltViewModelAssistedMap() {
        return la.x.C;
    }

    @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
    public final Map getHiltViewModelMap() {
        ea.z.d(12, "expectedSize");
        j0 j0Var = new j0(12);
        int i4 = lf.x.P;
        j0Var.o("lf.j", this.f33478b);
        int i10 = c3.H;
        j0Var.o("gf.i", this.f33479c);
        int i11 = af.c.D;
        j0Var.o("af.n2", this.f33480d);
        int i12 = c3.H;
        j0Var.o("gf.l", this.f33481e);
        int i13 = bf.a.P;
        j0Var.o("bf.l0", this.f33482f);
        int i14 = c3.H;
        j0Var.o("gf.u", this.f33483g);
        int i15 = bf.a.P;
        j0Var.o("bf.p3", this.f33484h);
        int i16 = c3.H;
        j0Var.o("gf.v", this.f33485i);
        int i17 = c3.H;
        j0Var.o("gf.z", this.j);
        int i18 = c3.H;
        j0Var.o("gf.l2", this.f33486k);
        int i19 = ef.a.f20900v;
        j0Var.o("ef.z1", this.f33487l);
        int i20 = c3.H;
        j0Var.o("gf.h3", this.f33488m);
        return new sf.b(j0Var.d(true));
    }
}
