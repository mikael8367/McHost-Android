package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zk f3261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ne f3263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ne f3264d;

    public al(zk preset, String str, ne neVar, ne neVar2) {
        kotlin.jvm.internal.m.f(preset, "preset");
        this.f3261a = preset;
        this.f3262b = str;
        this.f3263c = neVar;
        this.f3264d = neVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al)) {
            return false;
        }
        al alVar = (al) obj;
        return this.f3261a == alVar.f3261a && kotlin.jvm.internal.m.a(this.f3262b, alVar.f3262b) && kotlin.jvm.internal.m.a(this.f3263c, alVar.f3263c) && kotlin.jvm.internal.m.a(this.f3264d, alVar.f3264d);
    }

    public final int hashCode() {
        return this.f3264d.hashCode() + ((this.f3263c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f3261a.hashCode() * 31, 31, this.f3262b)) * 31);
    }

    public final String toString() {
        return "WorldPresetPlan(preset=" + this.f3261a + ", minecraft=" + this.f3262b + ", core=" + this.f3263c + ", addon=" + this.f3264d + ')';
    }
}
