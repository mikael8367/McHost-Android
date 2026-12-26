package u;

import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class h1 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f33089a;

    public h1(Magnifier magnifier) {
        this.f33089a = magnifier;
    }

    @Override // u.f1
    public void a(long j, long j10) {
        this.f33089a.show(c1.c.d(j), c1.c.e(j));
    }

    public final void b() {
        this.f33089a.dismiss();
    }

    public final long c() {
        return cf.e1.a(this.f33089a.getWidth(), this.f33089a.getHeight());
    }

    public final void d() {
        this.f33089a.update();
    }
}
