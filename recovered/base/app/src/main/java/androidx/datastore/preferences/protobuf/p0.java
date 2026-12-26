package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f1367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f1368c;

    public p0(f1 f1Var, p pVar, a aVar) {
        this.f1367b = f1Var;
        pVar.getClass();
        this.f1368c = pVar;
        this.f1366a = aVar;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final void a(Object obj, Object obj2) {
        y0.k(this.f1367b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final void b(Object obj) {
        this.f1367b.getClass();
        e1 e1Var = ((w) obj).unknownFields;
        if (e1Var.f1288e) {
            e1Var.f1288e = false;
        }
        this.f1368c.getClass();
        com.google.android.recaptcha.internal.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final boolean c(Object obj) {
        this.f1368c.getClass();
        com.google.android.recaptcha.internal.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final w d() {
        a aVar = this.f1366a;
        return aVar instanceof w ? ((w) aVar).i() : ((u) ((w) aVar).c(5)).c();
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final void e(Object obj, g0 g0Var) {
        this.f1368c.getClass();
        com.google.android.recaptcha.internal.a.s(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final int f(w wVar) {
        this.f1367b.getClass();
        e1 e1Var = wVar.unknownFields;
        int i4 = e1Var.f1287d;
        if (i4 != -1) {
            return i4;
        }
        int iY = 0;
        for (int i10 = 0; i10 < e1Var.f1284a; i10++) {
            int i11 = e1Var.f1285b[i10] >>> 3;
            iY += m.y(3, (g) e1Var.f1286c[i10]) + m.B(i11) + m.A(2) + (m.A(1) * 2);
        }
        e1Var.f1287d = iY;
        return iY;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final int g(w wVar) {
        this.f1367b.getClass();
        return wVar.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final boolean h(w wVar, w wVar2) {
        this.f1367b.getClass();
        return wVar.unknownFields.equals(wVar2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final void i(Object obj, k kVar, o oVar) {
        this.f1367b.getClass();
        f1.a(obj);
        this.f1368c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
