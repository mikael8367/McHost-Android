package y1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.e f36468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36469c;

    public t(String str, kg.e eVar) {
        this.f36467a = str;
        this.f36468b = eVar;
    }

    public final void a(j jVar, Object obj) {
        jVar.d(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f36467a;
    }

    public /* synthetic */ t(String str) {
        this(str, p.I);
    }

    public t(String str, boolean z2, kg.e eVar) {
        this(str, eVar);
        this.f36469c = z2;
    }
}
