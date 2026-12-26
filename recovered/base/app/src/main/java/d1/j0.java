package d1;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements m2.b {
    public long C;
    public float D;
    public long E;
    public m0 F;
    public boolean G;
    public m2.b H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f19323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19325f;

    public final void a(float f10) {
        if (this.f19323d == f10) {
            return;
        }
        this.f19320a |= 4;
        this.f19323d = f10;
    }

    @Override // m2.b
    public final float b() {
        return this.H.b();
    }

    public final void c(long j) {
        if (u.d(this.f19325f, j)) {
            return;
        }
        this.f19320a |= 64;
        this.f19325f = j;
    }

    public final void d(float f10) {
        if (this.f19321b == f10) {
            return;
        }
        this.f19320a |= 1;
        this.f19321b = f10;
    }

    public final void e(float f10) {
        if (this.f19322c == f10) {
            return;
        }
        this.f19320a |= 2;
        this.f19322c = f10;
    }

    public final void g(float f10) {
        if (this.f19324e == f10) {
            return;
        }
        this.f19320a |= 32;
        this.f19324e = f10;
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.H.getFontScale();
    }

    public final void h(m0 m0Var) {
        if (kotlin.jvm.internal.m.a(this.F, m0Var)) {
            return;
        }
        this.f19320a |= 8192;
        this.F = m0Var;
    }

    public final void i(long j) {
        if (u.d(this.C, j)) {
            return;
        }
        this.f19320a |= 128;
        this.C = j;
    }

    public final void k(long j) {
        long j10 = this.E;
        int i4 = p0.f19339c;
        if (j10 == j) {
            return;
        }
        this.f19320a |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        this.E = j;
    }
}
