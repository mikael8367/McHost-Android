package of;

import cf.g1;
import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import j0.c7;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f2.l f28719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f28720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c7 f28721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a2.b0 f28722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c7 f28723e;

    static {
        f2.x xVarC = cf.f0.c(R.font.handjet_medium, f2.s.f21564e);
        f2.s sVar = f2.s.f21565f;
        f2.x xVarC2 = cf.f0.c(R.font.handjet_medium, sVar);
        f2.x xVarC3 = cf.f0.c(R.font.handjet_bold, f2.s.C);
        f2.s sVar2 = f2.s.D;
        f28719a = new f2.l(wf.l.r(new f2.x[]{xVarC, xVarC2, xVarC3, cf.f0.c(R.font.handjet_bold, sVar2), cf.f0.c(R.font.handjet_bold, f2.s.E), cf.f0.c(R.font.handjet_bold, f2.s.F)}));
        f28720b = wf.l.W(new String[]{"hi", "ja", "ko", "zh", "th", "el", "ar", "he", "fa"});
        a2.b0 b0VarB = b(17, 23, sVar2, 0.0d);
        a2.b0 b0VarB2 = b(15, 21, sVar2, 0.0d);
        a2.b0 b0VarC = c(16, 23, 12);
        a2.b0 b0VarC2 = c(15, 21, 12);
        a2.b0 b0VarC3 = c(13, 18, 4);
        a2.b0 b0VarB3 = b(15, 20, sVar2, 0.1d);
        a2.b0 b0VarB4 = b(13, 18, sVar, 0.15d);
        a2.b0 b0VarB5 = b(12, 16, sVar, 0.2d);
        a2.b0 b0Var = k0.e0.f25272d;
        a2.b0 b0Var2 = k0.e0.f25273e;
        a2.b0 b0Var3 = k0.e0.f25269a;
        a2.b0 b0Var4 = k0.e0.f25269a;
        a2.b0 b0Var5 = k0.e0.f25269a;
        a2.b0 b0Var6 = k0.e0.f25269a;
        a2.b0 b0Var7 = k0.e0.f25269a;
        if ((127 & 128) != 0) {
            b0VarB = k0.e0.f25281n;
        }
        a2.b0 b0Var8 = b0VarB;
        if ((127 & 256) != 0) {
            b0VarB2 = k0.e0.f25282o;
        }
        a2.b0 b0Var9 = b0VarB2;
        if ((127 & 512) != 0) {
            b0VarC = k0.e0.f25269a;
        }
        a2.b0 b0Var10 = b0VarC;
        if ((127 & 1024) != 0) {
            b0VarC2 = k0.e0.f25270b;
        }
        a2.b0 b0Var11 = b0VarC2;
        if ((127 & 2048) != 0) {
            b0VarC3 = k0.e0.f25271c;
        }
        a2.b0 b0Var12 = b0VarC3;
        if ((127 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
            b0VarB3 = k0.e0.j;
        }
        a2.b0 b0Var13 = b0VarB3;
        if ((127 & 8192) != 0) {
            b0VarB4 = k0.e0.f25278k;
        }
        a2.b0 b0Var14 = b0VarB4;
        if ((127 & 16384) != 0) {
            b0VarB5 = k0.e0.f25279l;
        }
        a2.b0 b0Var15 = b0VarB5;
        f28721c = new c7(b0Var, b0Var2, a(40, 44), a(36, 40), a(32, 36), a(30, 34), a(27, 31), b0Var8, b0Var9, b0Var10, b0Var11, b0Var12, b0Var13, b0Var14, b0Var15);
        f28722d = a(32, 36);
        f28723e = new c7(b0Var, b0Var2, b(34, 40, sVar2, 0.0d), b(30, 36, sVar2, 0.0d), b(27, 33, sVar2, 0.0d), b(25, 31, sVar2, 0.0d), b(22, 28, sVar2, 0.0d), b0Var8, b0Var9, b0Var10, b0Var11, b0Var12, b0Var13, b0Var14, b0Var15);
    }

    public static final a2.b0 a(int i4, int i10) {
        f2.s sVar = f2.s.D;
        long j = g1.j(i4);
        long j10 = g1.j(i10);
        return new a2.b0(0L, j, sVar, f28719a, g1.i(0.3d), j10, 16645977);
    }

    public static final a2.b0 b(int i4, int i10, f2.s sVar, double d10) {
        long j = g1.j(i4);
        long j10 = g1.j(i10);
        return new a2.b0(0L, j, sVar, f2.i.f21541a, g1.i(d10), j10, 16645977);
    }

    public static a2.b0 c(int i4, int i10, int i11) {
        return b(i4, i10, f2.s.f21564e, (i11 & 8) != 0 ? 0.1d : 0.15d);
    }
}
