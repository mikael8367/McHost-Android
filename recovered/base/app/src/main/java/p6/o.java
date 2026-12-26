package p6;

import android.graphics.drawable.Drawable;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f29719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f29720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6.f f29721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n6.b f29722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29725g;

    public o(Drawable drawable, i iVar, g6.f fVar, n6.b bVar, String str, boolean z2, boolean z8) {
        this.f29719a = drawable;
        this.f29720b = iVar;
        this.f29721c = fVar;
        this.f29722d = bVar;
        this.f29723e = str;
        this.f29724f = z2;
        this.f29725g = z8;
    }

    @Override // p6.j
    public final Drawable a() {
        return this.f29719a;
    }

    @Override // p6.j
    public final i b() {
        return this.f29720b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.m.a(this.f29719a, oVar.f29719a) && kotlin.jvm.internal.m.a(this.f29720b, oVar.f29720b) && this.f29721c == oVar.f29721c && kotlin.jvm.internal.m.a(this.f29722d, oVar.f29722d) && kotlin.jvm.internal.m.a(this.f29723e, oVar.f29723e) && this.f29724f == oVar.f29724f && this.f29725g == oVar.f29725g;
    }

    public final int hashCode() {
        int iHashCode = (this.f29721c.hashCode() + ((this.f29720b.hashCode() + (this.f29719a.hashCode() * 31)) * 31)) * 31;
        n6.b bVar = this.f29722d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f29723e;
        return Boolean.hashCode(this.f29725g) + f0.f((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f29724f);
    }
}
