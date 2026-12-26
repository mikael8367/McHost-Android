package lf;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u7 implements kg.a {
    public final /* synthetic */ String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f27630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg.d f27631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0.u f27633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f27634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0.u f27635f;

    public u7(File file, zg.d dVar, l0.t0 t0Var, v0.u uVar, Context context, v0.u uVar2, String str) {
        this.f27630a = file;
        this.f27631b = dVar;
        this.f27632c = t0Var;
        this.f27633d = uVar;
        this.f27634e = context;
        this.f27635f = uVar2;
        this.C = str;
    }

    @Override // kg.a
    public final Object invoke() {
        this.f27632c.setValue(this.f27630a.getName());
        ug.e0.D(this.f27631b, null, null, new af.f1(this.f27633d, this.f27630a, this.f27634e, this.f27635f, this.C, this.f27632c, (ag.c) null), 3);
        return vf.r.f34459a;
    }
}
