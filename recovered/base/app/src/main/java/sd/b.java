package sd;

import a8.g;
import com.google.android.gms.internal.ads.q3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b[] f32103h = {new b(1, 10, 10, 8, 8, new g(5, new q3(1, 3, 9))), new b(2, 12, 12, 10, 10, new g(7, new q3(1, 5, 9))), new b(3, 14, 14, 12, 12, new g(10, new q3(1, 8, 9))), new b(4, 16, 16, 14, 14, new g(12, new q3(1, 12, 9))), new b(5, 18, 18, 16, 16, new g(14, new q3(1, 18, 9))), new b(6, 20, 20, 18, 18, new g(18, new q3(1, 22, 9))), new b(7, 22, 22, 20, 20, new g(20, new q3(1, 30, 9))), new b(8, 24, 24, 22, 22, new g(24, new q3(1, 36, 9))), new b(9, 26, 26, 24, 24, new g(28, new q3(1, 44, 9))), new b(10, 32, 32, 14, 14, new g(36, new q3(1, 62, 9))), new b(11, 36, 36, 16, 16, new g(42, new q3(1, 86, 9))), new b(12, 40, 40, 18, 18, new g(48, new q3(1, 114, 9))), new b(13, 44, 44, 20, 20, new g(56, new q3(1, 144, 9))), new b(14, 48, 48, 22, 22, new g(68, new q3(1, 174, 9))), new b(15, 52, 52, 24, 24, new g(42, new q3(2, 102, 9))), new b(16, 64, 64, 14, 14, new g(56, new q3(2, 140, 9))), new b(17, 72, 72, 16, 16, new g(36, new q3(4, 92, 9))), new b(18, 80, 80, 18, 18, new g(48, new q3(4, 114, 9))), new b(19, 88, 88, 20, 20, new g(56, new q3(4, 144, 9))), new b(20, 96, 96, 22, 22, new g(68, new q3(4, 174, 9))), new b(21, 104, 104, 24, 24, new g(56, new q3(6, 136, 9))), new b(22, 120, 120, 18, 18, new g(68, new q3(6, 175, 9))), new b(23, 132, 132, 20, 20, new g(62, new q3(8, 163, 9))), new b(24, 144, 144, 22, 22, new g(new q3(8, 156, 9), new q3(2, 155, 9))), new b(25, 8, 18, 6, 16, new g(7, new q3(1, 5, 9))), new b(26, 8, 32, 6, 14, new g(11, new q3(1, 10, 9))), new b(27, 12, 26, 10, 24, new g(14, new q3(1, 16, 9))), new b(28, 12, 36, 10, 16, new g(18, new q3(1, 22, 9))), new b(29, 16, 36, 14, 16, new g(24, new q3(1, 32, 9))), new b(30, 16, 48, 14, 22, new g(28, new q3(1, 49, 9)))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f32109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32110g;

    public b(int i4, int i10, int i11, int i12, int i13, g gVar) {
        this.f32104a = i4;
        this.f32105b = i10;
        this.f32106c = i11;
        this.f32107d = i12;
        this.f32108e = i13;
        this.f32109f = gVar;
        int i14 = gVar.f295b;
        int i15 = 0;
        for (q3 q3Var : (q3[]) gVar.f296c) {
            i15 += (q3Var.f11888c + i14) * q3Var.f11887b;
        }
        this.f32110g = i15;
    }

    public final String toString() {
        return String.valueOf(this.f32104a);
    }
}
