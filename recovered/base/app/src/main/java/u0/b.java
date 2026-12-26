package u0;

import bf.x0;
import l0.n1;
import l0.o0;
import s1.f0;
import v0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements n1 {
    public final f0 C = new f0(this, 11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f33199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f33200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f33203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f33204f;

    public b(m mVar, j jVar, String str, Object obj, Object[] objArr) {
        this.f33199a = mVar;
        this.f33200b = jVar;
        this.f33201c = str;
        this.f33202d = obj;
        this.f33203e = objArr;
    }

    @Override // l0.n1
    public final void a() {
        i iVar = this.f33204f;
        if (iVar != null) {
            ((x0) iVar).z();
        }
    }

    public final void b() {
        String str;
        j jVar = this.f33200b;
        if (this.f33204f != null) {
            throw new IllegalArgumentException(("entry(" + this.f33204f + ") is not null").toString());
        }
        if (jVar != null) {
            f0 f0Var = this.C;
            Object objInvoke = f0Var.invoke();
            if (objInvoke == null || jVar.a(objInvoke)) {
                this.f33204f = jVar.c(this.f33201c, f0Var);
                return;
            }
            if (objInvoke instanceof o) {
                o oVar = (o) objInvoke;
                if (oVar.c() == o0.f26390c || oVar.c() == o0.f26392e || oVar.c() == o0.f26391d) {
                    str = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    str = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                str = objInvoke + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
            }
            throw new IllegalArgumentException(str);
        }
    }

    @Override // l0.n1
    public final void e() {
        i iVar = this.f33204f;
        if (iVar != null) {
            ((x0) iVar).z();
        }
    }

    @Override // l0.n1
    public final void g() {
        b();
    }
}
