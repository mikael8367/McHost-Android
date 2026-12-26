package j0;

import com.google.protobuf.CodedOutputStream;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.n implements kg.a {
    public static final j1 C;
    public static final j1 D;
    public static final j1 E;
    public static final j1 F;
    public static final j1 G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f24247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j1 f24248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j1 f24249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j1 f24250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j1 f24251f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24252a;

    static {
        int i4 = 0;
        f24247b = new j1(i4, 0);
        f24248c = new j1(i4, 1);
        f24249d = new j1(i4, 2);
        f24250e = new j1(i4, 3);
        f24251f = new j1(i4, 4);
        C = new j1(i4, 5);
        D = new j1(i4, 6);
        E = new j1(i4, 7);
        F = new j1(i4, 8);
        G = new j1(i4, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(int i4, int i10) {
        super(i4);
        this.f24252a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f24252a) {
            case 0:
                l0.i2 i2Var = k1.f24278a;
                long j = k0.c.f25246t;
                return new i1(j, k0.c.j, k0.c.f25247u, k0.c.f25237k, k0.c.f25232e, k0.c.f25249w, k0.c.f25238l, k0.c.f25250x, k0.c.f25239m, k0.c.H, k0.c.f25242p, k0.c.I, k0.c.f25243q, k0.c.f25228a, k0.c.f25234g, k0.c.f25251y, k0.c.f25240n, k0.c.G, k0.c.f25241o, j, k0.c.f25233f, k0.c.f25231d, k0.c.f25229b, k0.c.f25235h, k0.c.f25230c, k0.c.f25236i, k0.c.f25244r, k0.c.f25245s, k0.c.f25248v, k0.c.f25252z, k0.c.F, k0.c.A, k0.c.B, k0.c.C, k0.c.D, k0.c.E);
            case 1:
                return Boolean.TRUE;
            case 2:
                return new d1.u(d1.u.f19344b);
            case 3:
                return Boolean.TRUE;
            case 4:
                return UUID.randomUUID();
            case 5:
                return null;
            case 6:
                return new a5(z4.f24797a, z4.f24798b, z4.f24799c, z4.f24800d, z4.f24801e);
            case 7:
                return new m2.e(0);
            case 8:
                return k0.f0.f25288a;
            case 9:
                return new c7(k0.e0.f25272d, k0.e0.f25273e, k0.e0.f25274f, k0.e0.f25275g, k0.e0.f25276h, k0.e0.f25277i, k0.e0.f25280m, (32767 & 128) != 0 ? k0.e0.f25281n : null, (32767 & 256) != 0 ? k0.e0.f25282o : null, (32767 & 512) != 0 ? k0.e0.f25269a : null, (32767 & 1024) != 0 ? k0.e0.f25270b : null, (32767 & 2048) != 0 ? k0.e0.f25271c : null, (32767 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? k0.e0.j : null, (32767 & 8192) != 0 ? k0.e0.f25278k : null, (32767 & 16384) != 0 ? k0.e0.f25279l : null);
            default:
                return vf.r.f34459a;
        }
    }
}
