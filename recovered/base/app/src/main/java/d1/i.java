package d1;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f19316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f19317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f19318c;

    public i(Path path) {
        this.f19316a = path;
    }

    public final void a(c1.d dVar) {
        float f10 = dVar.f2942a;
        float f11 = dVar.f2945d;
        float f12 = dVar.f2944c;
        float f13 = dVar.f2943b;
        if (Float.isNaN(f10)) {
            throw new IllegalStateException("Rect.left is NaN");
        }
        if (Float.isNaN(f13)) {
            throw new IllegalStateException("Rect.top is NaN");
        }
        if (Float.isNaN(f12)) {
            throw new IllegalStateException("Rect.right is NaN");
        }
        if (Float.isNaN(f11)) {
            throw new IllegalStateException("Rect.bottom is NaN");
        }
        if (this.f19317b == null) {
            this.f19317b = new RectF();
        }
        RectF rectF = this.f19317b;
        kotlin.jvm.internal.m.c(rectF);
        rectF.set(f10, f13, f12, f11);
        RectF rectF2 = this.f19317b;
        kotlin.jvm.internal.m.c(rectF2);
        this.f19316a.addRect(rectF2, Path.Direction.CCW);
    }

    public final void b(c1.e eVar) {
        if (this.f19317b == null) {
            this.f19317b = new RectF();
        }
        RectF rectF = this.f19317b;
        kotlin.jvm.internal.m.c(rectF);
        float f10 = eVar.f2946a;
        long j = eVar.f2953h;
        long j10 = eVar.f2952g;
        long j11 = eVar.f2951f;
        long j12 = eVar.f2950e;
        rectF.set(f10, eVar.f2947b, eVar.f2948c, eVar.f2949d);
        if (this.f19318c == null) {
            this.f19318c = new float[8];
        }
        float[] fArr = this.f19318c;
        kotlin.jvm.internal.m.c(fArr);
        fArr[0] = c1.a.b(j12);
        fArr[1] = c1.a.c(j12);
        fArr[2] = c1.a.b(j11);
        fArr[3] = c1.a.c(j11);
        fArr[4] = c1.a.b(j10);
        fArr[5] = c1.a.c(j10);
        fArr[6] = c1.a.b(j);
        fArr[7] = c1.a.c(j);
        RectF rectF2 = this.f19317b;
        kotlin.jvm.internal.m.c(rectF2);
        float[] fArr2 = this.f19318c;
        kotlin.jvm.internal.m.c(fArr2);
        this.f19316a.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final void c(float f10, float f11) {
        this.f19316a.lineTo(f10, f11);
    }

    public final boolean d(g0 g0Var, g0 g0Var2, int i4) {
        Path.Op op;
        if (i4 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i4 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i4 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i4 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(g0Var instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((i) g0Var).f19316a;
        if (g0Var2 instanceof i) {
            return this.f19316a.op(path, ((i) g0Var2).f19316a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.f19316a.reset();
    }

    public final void f(int i4) {
        this.f19316a.setFillType(i4 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
