package t1;

import com.fatfrog.mchost.R;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 implements l0.q, androidx.lifecycle.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.t f32719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.p f32721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kg.e f32722e = a1.f32514a;

    public u2(s sVar, l0.t tVar) {
        this.f32718a = sVar;
        this.f32719b = tVar;
    }

    public final void a() {
        if (!this.f32720c) {
            this.f32720c = true;
            this.f32718a.getView().setTag(R.id.wrapped_composition_tag, null);
            androidx.lifecycle.p pVar = this.f32721d;
            if (pVar != null) {
                pVar.c(this);
            }
        }
        this.f32719b.l();
    }

    public final void b(kg.e eVar) {
        this.f32718a.setOnViewTreeOwnersAvailable(new p3(24, this, eVar));
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        if (nVar == androidx.lifecycle.n.ON_DESTROY) {
            a();
        } else {
            if (nVar != androidx.lifecycle.n.ON_CREATE || this.f32720c) {
                return;
            }
            b(this.f32722e);
        }
    }
}
