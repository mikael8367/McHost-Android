package ph;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f29973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c0 f29978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c0 f29979g;

    public c0() {
        this.f29973a = new byte[8192];
        this.f29977e = true;
        this.f29976d = false;
    }

    public final c0 a() {
        c0 c0Var = this.f29978f;
        if (c0Var == this) {
            c0Var = null;
        }
        c0 c0Var2 = this.f29979g;
        kotlin.jvm.internal.m.c(c0Var2);
        c0Var2.f29978f = this.f29978f;
        c0 c0Var3 = this.f29978f;
        kotlin.jvm.internal.m.c(c0Var3);
        c0Var3.f29979g = this.f29979g;
        this.f29978f = null;
        this.f29979g = null;
        return c0Var;
    }

    public final void b(c0 segment) {
        kotlin.jvm.internal.m.f(segment, "segment");
        segment.f29979g = this;
        segment.f29978f = this.f29978f;
        c0 c0Var = this.f29978f;
        kotlin.jvm.internal.m.c(c0Var);
        c0Var.f29979g = segment;
        this.f29978f = segment;
    }

    public final c0 c() {
        this.f29976d = true;
        return new c0(this.f29973a, this.f29974b, this.f29975c, true, false);
    }

    public final void d(c0 sink, int i4) {
        kotlin.jvm.internal.m.f(sink, "sink");
        byte[] bArr = sink.f29973a;
        if (!sink.f29977e) {
            throw new IllegalStateException("only owner can write");
        }
        int i10 = sink.f29975c;
        int i11 = i10 + i4;
        if (i11 > 8192) {
            if (sink.f29976d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f29974b;
            if (i11 - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            wf.l.w(0, i12, i10, bArr, bArr);
            sink.f29975c -= sink.f29974b;
            sink.f29974b = 0;
        }
        int i13 = sink.f29975c;
        int i14 = this.f29974b;
        wf.l.w(i13, i14, i14 + i4, this.f29973a, bArr);
        sink.f29975c += i4;
        this.f29974b += i4;
    }

    public c0(byte[] data, int i4, int i10, boolean z2, boolean z8) {
        kotlin.jvm.internal.m.f(data, "data");
        this.f29973a = data;
        this.f29974b = i4;
        this.f29975c = i10;
        this.f29976d = z2;
        this.f29977e = z8;
    }
}
