package se;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class k implements id.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final id.h f32142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f32143b = new ArrayList();

    public k(id.h hVar) {
        this.f32142a = hVar;
    }

    @Override // id.p
    public final void a(id.o oVar) {
        this.f32143b.add(oVar);
    }

    public id.b b(id.j jVar) {
        return new id.b(new od.e(jVar));
    }
}
