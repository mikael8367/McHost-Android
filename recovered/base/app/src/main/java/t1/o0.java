package t1;

import android.view.ActionMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActionMode f32628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.n f32629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32630d;

    public o0(s sVar) {
        this.f32627a = sVar;
        s1.f0 f0Var = new s1.f0(this, 7);
        v7.n nVar = new v7.n();
        nVar.f34143a = f0Var;
        nVar.f34144b = c1.d.f2941e;
        nVar.f34145c = null;
        nVar.f34146d = null;
        nVar.f34147e = null;
        nVar.f34148f = null;
        this.f32629c = nVar;
        this.f32630d = 2;
    }

    public final void a(c1.d dVar, kg.a aVar, d0.h0 h0Var, d0.h0 h0Var2, d0.h0 h0Var3) {
        v7.n nVar = this.f32629c;
        nVar.f34144b = dVar;
        nVar.f34145c = aVar;
        nVar.f34147e = h0Var2;
        nVar.f34146d = h0Var;
        nVar.f34148f = h0Var3;
        ActionMode actionMode = this.f32628b;
        if (actionMode != null) {
            actionMode.invalidate();
            return;
        }
        this.f32630d = 1;
        this.f32628b = c2.f32547a.b(this.f32627a, new v1.a(nVar), 1);
    }
}
