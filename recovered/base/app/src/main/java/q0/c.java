package q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class c extends wf.f implements o0.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f30130c = new c(m.f30152e, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f30131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30132b;

    public c(m mVar, int i4) {
        this.f30131a = mVar;
        this.f30132b = i4;
    }

    @Override // o0.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e builder() {
        return new e(this);
    }

    public final c c(Object obj, r0.a aVar) {
        a8.g gVarU = this.f30131a.u(obj, obj != null ? obj.hashCode() : 0, 0, aVar);
        return gVarU == null ? this : new c((m) gVarU.f296c, this.f30132b + gVarU.f295b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f30131a.d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f30131a.g(obj != null ? obj.hashCode() : 0, obj, 0);
    }
}
