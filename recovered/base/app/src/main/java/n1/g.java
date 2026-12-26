package n1;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.f f28304a;

    public g(int i4) {
        switch (i4) {
            case 1:
                this.f28304a = new n0.f(new v.k[16]);
                break;
            case 2:
                this.f28304a = new n0.f(new z.m[16]);
                break;
            default:
                this.f28304a = new n0.f(new f[16]);
                break;
        }
    }

    public boolean a(q.j jVar, q1.r rVar, b1.p pVar, boolean z2) {
        n0.f fVar = this.f28304a;
        int i4 = fVar.f28283c;
        if (i4 <= 0) {
            return false;
        }
        Object[] objArr = fVar.f28281a;
        int i10 = 0;
        boolean z8 = false;
        do {
            z8 = ((f) objArr[i10]).a(jVar, rVar, pVar, z2) || z8;
            i10++;
        } while (i10 < i4);
        return z8;
    }

    public void b(CancellationException cancellationException) {
        n0.f fVar = this.f28304a;
        int i4 = fVar.f28283c;
        ug.l[] lVarArr = new ug.l[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            lVarArr[i10] = ((v.k) fVar.f28281a[i10]).f33749b;
        }
        for (int i11 = 0; i11 < i4; i11++) {
            lVarArr[i11].h(cancellationException);
        }
        if (!fVar.j()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public void c(b1.p pVar) {
        n0.f fVar = this.f28304a;
        int i4 = fVar.f28283c;
        while (true) {
            i4--;
            if (-1 >= i4) {
                return;
            }
            if (((f) fVar.f28281a[i4]).f28297c.f10610a == 0) {
                fVar.m(i4);
            }
        }
    }

    public void d() {
        int i4 = 0;
        while (true) {
            n0.f fVar = this.f28304a;
            if (i4 >= fVar.f28283c) {
                return;
            }
            f fVar2 = (f) fVar.f28281a[i4];
            if (fVar2.f28296b.I) {
                i4++;
                fVar2.d();
            } else {
                fVar.m(i4);
                fVar2.f();
            }
        }
    }

    public void e() {
        n0.f fVar = this.f28304a;
        int i4 = 0;
        int i10 = new pg.g(0, fVar.f28283c - 1, 1).f29948b;
        if (i10 >= 0) {
            while (true) {
                ((v.k) fVar.f28281a[i4]).f33749b.resumeWith(vf.r.f34459a);
                if (i4 == i10) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        fVar.f();
    }
}
