package rh;

import sh.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31643a = new d();

    public final c a(uh.f fVar, int i4, String str, int i10, int i11, int i12, int i13, int i14) {
        c cVar = new c();
        cVar.f31639c = -1;
        cVar.C = -1;
        cVar.f31641e = fVar;
        cVar.f31637a = i4;
        cVar.f31640d = i10;
        cVar.D = i11;
        cVar.E = i12;
        Object obj = fVar.f33640a;
        if (obj != null) {
            cVar.f31638b = ((u) ((h) ((r) obj)).f31674b).f32293f;
            cVar.f31639c = ((u) ((h) ((r) obj)).f31674b).f32294g;
        }
        cVar.f31638b = i13;
        cVar.f31639c = i14;
        if (str != null) {
            cVar.f31642f = str;
        }
        return cVar;
    }
}
