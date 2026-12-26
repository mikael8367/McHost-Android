package p6;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f29656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f29657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f29658c;

    public e(Drawable drawable, i iVar, Throwable th2) {
        this.f29656a = drawable;
        this.f29657b = iVar;
        this.f29658c = th2;
    }

    @Override // p6.j
    public final Drawable a() {
        return this.f29656a;
    }

    @Override // p6.j
    public final i b() {
        return this.f29657b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.m.a(this.f29656a, eVar.f29656a) && kotlin.jvm.internal.m.a(this.f29657b, eVar.f29657b) && kotlin.jvm.internal.m.a(this.f29658c, eVar.f29658c);
    }

    public final int hashCode() {
        Drawable drawable = this.f29656a;
        return this.f29658c.hashCode() + ((this.f29657b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
