package s6;

import f6.m;
import p6.j;
import p6.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f32057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f32058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32059c;

    public b(m mVar, j jVar, int i4) {
        this.f32057a = mVar;
        this.f32058b = jVar;
        this.f32059c = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // s6.f
    public final void a() {
        this.f32057a.getClass();
        j jVar = this.f32058b;
        new i6.a(jVar.a(), jVar.b().f29698w, this.f32059c, ((jVar instanceof o) && ((o) jVar).f29725g) ? false : true);
    }
}
