package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f26409a;

    public /* synthetic */ r1(o oVar) {
        this.f26409a = oVar;
    }

    public static final /* synthetic */ r1 a(o oVar) {
        return new r1(oVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r1) {
            return kotlin.jvm.internal.m.a(this.f26409a, ((r1) obj).f26409a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26409a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f26409a + ')';
    }
}
