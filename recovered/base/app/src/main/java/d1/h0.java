package d1;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.os.Build;
import cf.nj;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zb.d f19312a = new zb.d(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f19313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f19314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f19315d;

    public static final d a(f fVar) {
        Canvas canvas = e.f19299a;
        d dVar = new d();
        dVar.f19295a = new Canvas(k(fVar));
        return dVar;
    }

    public static final long b(float f10, float f11, float f12, float f13, e1.c cVar) {
        float fB = cVar.b(0);
        if (f10 <= cVar.a(0) && fB <= f10) {
            float fB2 = cVar.b(1);
            if (f11 <= cVar.a(1) && fB2 <= f11) {
                float fB3 = cVar.b(2);
                if (f12 <= cVar.a(2) && fB3 <= f12 && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f13 && f13 <= 1.0f) {
                    if (cVar.c()) {
                        long j = (((long) ((((((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f13 * 255.0f) + 0.5f)) << 24)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((f12 * 255.0f) + 0.5f)))) & 4294967295L) << 32;
                        int i4 = u.f19350h;
                        return j;
                    }
                    long j10 = cVar.f20439b;
                    int i10 = e1.b.f20437e;
                    if (((int) (j10 >> 32)) != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int i11 = cVar.f20440c;
                    if (i11 == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    long jA = ((((long) y.a(f11)) & 65535) << 32) | ((((long) y.a(f10)) & 65535) << 48) | ((((long) y.a(f12)) & 65535) << 16) | ((((long) ((int) ((Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i11) & 63);
                    int i12 = u.f19350h;
                    return jA;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f10 + ", green = " + f11 + ", blue = " + f12 + ", alpha = " + f13 + " outside the range for " + cVar).toString());
    }

    public static final long c(int i4) {
        long j = ((long) i4) << 32;
        int i10 = u.f19350h;
        return j;
    }

    public static final long d(long j) {
        long j10 = (j & 4294967295L) << 32;
        int i4 = u.f19350h;
        return j10;
    }

    public static long e(int i4, int i10, int i11) {
        return c(((i4 & 255) << 16) | (-16777216) | ((i10 & 255) << 8) | (i11 & 255));
    }

    public static f f(int i4, int i10, int i11) {
        e1.p pVar = e1.d.f20443c;
        v(i11);
        return new f(l.b(i4, i10, i11, true, pVar));
    }

    public static final g g() {
        return new g(new Paint(7));
    }

    public static final i h() {
        return new i(new Path());
    }

    public static final long i(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = p0.f19339c;
        return jFloatToRawIntBits;
    }

    public static final float j(float[] fArr, int i4, float[] fArr2, int i10) {
        int i11 = i4 * 4;
        return (fArr[i11 + 3] * fArr2[12 + i10]) + (fArr[i11 + 2] * fArr2[8 + i10]) + (fArr[i11 + 1] * fArr2[4 + i10]) + (fArr[i11] * fArr2[i10]);
    }

    public static final Bitmap k(f fVar) {
        if (fVar instanceof f) {
            return fVar.f19301a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long l(long j, long j10) {
        float f10;
        float f11;
        long jB = u.b(j, u.g(j10));
        float fE = u.e(j10);
        float fE2 = u.e(jB);
        float f12 = 1.0f - fE2;
        float f13 = (fE * f12) + fE2;
        float fI = u.i(jB);
        float fI2 = u.i(j10);
        float f14 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f13 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f10 = 0.0f;
        } else {
            f10 = (((fI2 * fE) * f12) + (fI * fE2)) / f13;
        }
        float fH = u.h(jB);
        float fH2 = u.h(j10);
        if (f13 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f11 = 0.0f;
        } else {
            f11 = (((fH2 * fE) * f12) + (fH * fE2)) / f13;
        }
        float f15 = u.f(jB);
        float f16 = u.f(j10);
        if (f13 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f14 = (((f16 * fE) * f12) + (f15 * fE2)) / f13;
        }
        return b(f10, f11, f14, f13, u.g(j10));
    }

    public static void m(Canvas canvas, boolean z2) {
        Method method;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            t.f19343a.a(canvas, z2);
            return;
        }
        if (!f19315d) {
            try {
                if (i4 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f19313b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f19314c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f19313b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f19314c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f19313b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f19314c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f19315d = true;
        }
        if (z2) {
            try {
                Method method4 = f19313b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z2 || (method = f19314c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static long n() {
        return u.f19348f;
    }

    public static long o() {
        return u.f19345c;
    }

    public static final long p(float f10, long j, long j10) {
        e1.k kVar = e1.d.f20459t;
        long jB = u.b(j, kVar);
        long jB2 = u.b(j10, kVar);
        float fE = u.e(jB);
        float fI = u.i(jB);
        float fH = u.h(jB);
        float f11 = u.f(jB);
        float fE2 = u.e(jB2);
        float fI2 = u.i(jB2);
        float fH2 = u.h(jB2);
        float f12 = u.f(jB2);
        return u.b(b(nj.p(fI, fI2, f10), nj.p(fH, fH2, f10), nj.p(f11, f12, f10), nj.p(fE, fE2, f10), kVar), u.g(j10));
    }

    public static final float q(long j) {
        e1.c cVarG = u.g(j);
        if (!e1.b.a(cVarG.f20439b, e1.b.f20433a)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) e1.b.b(cVarG.f20439b))).toString());
        }
        e1.l lVar = ((e1.p) cVarG).f20500p;
        double d10 = lVar.d(u.i(j));
        float fD = (float) ((lVar.d(u.f(j)) * 0.0722d) + (lVar.d(u.h(j)) * 0.7152d) + (d10 * 0.2126d));
        if (fD <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (fD >= 1.0f) {
            return 1.0f;
        }
        return fD;
    }

    public static final void r(Matrix matrix, float[] fArr) {
        float f10 = fArr[2];
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f11 = fArr[6];
            if (f11 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[10] == 1.0f && fArr[14] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f12 = fArr[8];
                if (f12 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[9] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && fArr[11] == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float f13 = fArr[0];
                    float f14 = fArr[1];
                    float f15 = fArr[3];
                    float f16 = fArr[4];
                    float f17 = fArr[5];
                    float f18 = fArr[7];
                    float f19 = fArr[12];
                    float f20 = fArr[13];
                    float f21 = fArr[15];
                    fArr[0] = f13;
                    fArr[1] = f16;
                    fArr[2] = f19;
                    fArr[3] = f14;
                    fArr[4] = f17;
                    fArr[5] = f20;
                    fArr[6] = f15;
                    fArr[7] = f18;
                    fArr[8] = f21;
                    matrix.setValues(fArr);
                    fArr[0] = f13;
                    fArr[1] = f14;
                    fArr[2] = f10;
                    fArr[3] = f15;
                    fArr[4] = f16;
                    fArr[5] = f17;
                    fArr[6] = f11;
                    fArr[7] = f18;
                    fArr[8] = f12;
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Android does not support arbitrary transforms");
    }

    public static final void s(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        fArr[0] = f10;
        fArr[1] = f13;
        fArr[2] = 0.0f;
        fArr[3] = f16;
        fArr[4] = f11;
        fArr[5] = f14;
        fArr[6] = 0.0f;
        fArr[7] = f17;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f12;
        fArr[13] = f15;
        fArr[14] = 0.0f;
        fArr[15] = f18;
    }

    public static final BlendMode t(int i4) {
        if (i4 == 0) {
            return BlendMode.CLEAR;
        }
        if (i4 == 1) {
            return BlendMode.SRC;
        }
        if (i4 == 2) {
            return BlendMode.DST;
        }
        if (i4 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i4 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i4 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i4 == 6) {
            return BlendMode.DST_IN;
        }
        if (i4 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i4 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i4 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i4 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i4 == 11) {
            return BlendMode.XOR;
        }
        if (i4 == 12) {
            return BlendMode.PLUS;
        }
        if (i4 == 13) {
            return BlendMode.MODULATE;
        }
        if (i4 == 14) {
            return BlendMode.SCREEN;
        }
        if (i4 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i4 == 16) {
            return BlendMode.DARKEN;
        }
        if (i4 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i4 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i4 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i4 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i4 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i4 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i4 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i4 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i4 == 25) {
            return BlendMode.HUE;
        }
        if (i4 == 26) {
            return BlendMode.SATURATION;
        }
        if (i4 == 27) {
            return BlendMode.COLOR;
        }
        return i4 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final int u(long j) {
        float[] fArr = e1.d.f20441a;
        return (int) (u.b(j, e1.d.f20443c) >>> 32);
    }

    public static final Bitmap.Config v(int i4) {
        if (i4 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i4 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i4 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i4 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i4 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final PorterDuff.Mode w(int i4) {
        if (i4 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i4 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i4 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i4 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i4 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i4 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i4 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i4 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i4 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i4 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i4 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i4 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i4 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
