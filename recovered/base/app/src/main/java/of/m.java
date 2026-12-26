package of;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import h1.l0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f28750a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f28751b = new HashMap();

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public static d1.f a(h1.f vector) {
        d1.f fVar;
        kotlin.jvm.internal.m.f(vector, "vector");
        HashMap map = f28750a;
        synchronized (map) {
            try {
                String str = vector.f22958a;
                Object objB = map.get(str);
                if (objB == null) {
                    String str2 = vector.f22958a;
                    String str3 = (String) n.f28752a.get(sg.k.M0('.', str2, str2));
                    if (str3 != null) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                        kotlin.jvm.internal.m.e(bitmapCreateBitmap, "createBitmap(...)");
                        int length = str3.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            if (str3.charAt(i4) == '#') {
                                bitmapCreateBitmap.setPixel(i4 % 16, i4 / 16, -1);
                            }
                        }
                        objB = new d1.f(bitmapCreateBitmap);
                    } else {
                        objB = b(vector);
                    }
                    map.put(str, objB);
                }
                fVar = (d1.f) objB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public static d1.f b(h1.f fVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ALPHA_8);
        kotlin.jvm.internal.m.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f10 = 64;
        canvas.scale(f10 / fVar.f22961d, f10 / fVar.f22962e);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        c(canvas, paint, fVar.f22963f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.m.e(bitmapCreateBitmap2, "createBitmap(...)");
        for (int i4 = 0; i4 < 16; i4++) {
            for (int i10 = 0; i10 < 16; i10++) {
                int iAlpha = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    for (int i12 = 0; i12 < 4; i12++) {
                        iAlpha += Color.alpha(bitmapCreateBitmap.getPixel((i10 * 4) + i12, (i4 * 4) + i11));
                    }
                }
                if (iAlpha / 16 >= 110) {
                    bitmapCreateBitmap2.setPixel(i10, i4, -1);
                }
            }
        }
        bitmapCreateBitmap.recycle();
        return new d1.f(bitmapCreateBitmap2);
    }

    public static final void c(Canvas canvas, Paint paint, h1.h0 h0Var) {
        List list = h0Var.F;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            h1.j0 j0Var = (h1.j0) list.get(i4);
            if (j0Var instanceof h1.h0) {
                c(canvas, paint, (h1.h0) j0Var);
            } else {
                if (!(j0Var instanceof l0)) {
                    throw new bb.m(false);
                }
                ArrayList arrayList = new ArrayList();
                l0 l0Var = (l0) j0Var;
                arrayList.addAll(l0Var.f23025b);
                d1.i iVarC = h1.b.c(arrayList, d1.h0.h());
                iVarC.f(l0Var.f23026c != 1 ? 0 : 1);
                canvas.drawPath(iVarC.f19316a, paint);
            }
        }
    }

    public static final int d(int i4, int i10, float f10, int i11) {
        int i12 = (i4 >> i11) & 255;
        return Math.round(((((i10 >> i11) & 255) - i12) * f10) + i12);
    }

    public static d1.f e(d1.f fVar, int i4) {
        Bitmap bitmapCopy;
        boolean z2;
        int[] iArr = new int[256];
        Bitmap bitmapK = d1.h0.k(fVar);
        if (bitmapK.getConfig() != Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapK;
            z2 = false;
        } else {
            bitmapCopy = bitmapK.copy(Bitmap.Config.ARGB_8888, false);
            z2 = true;
        }
        bitmapCopy.getPixels(iArr, 0, 16, 0, 0, 16, 16);
        if (z2) {
            bitmapCopy.recycle();
        }
        int iD = d(i4, 16777215, 0.45f, 0) | (d(i4, 16777215, 0.45f, 16) << 16) | (-16777216) | (d(i4, 16777215, 0.45f, 8) << 8);
        int iD2 = d(i4, 0, 0.42f, 0) | (d(i4, 0, 0.42f, 16) << 16) | (-16777216) | (d(i4, 0, 0.42f, 8) << 8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.m.e(bitmapCreateBitmap, "createBitmap(...)");
        for (int i10 = 0; i10 < 16; i10++) {
            for (int i11 = 0; i11 < 16; i11++) {
                if (f(i11, i10, iArr)) {
                    boolean z8 = (f(i11, i10 + (-1), iArr) && f(i11 + (-1), i10, iArr)) ? false : true;
                    bitmapCreateBitmap.setPixel(i11, i10, z8 == ((f(i11, i10 + 1, iArr) && f(i11 + 1, i10, iArr)) ? false : true) ? i4 : z8 ? iD : iD2);
                }
            }
        }
        return new d1.f(bitmapCreateBitmap);
    }

    public static final boolean f(int i4, int i10, int[] iArr) {
        return i4 >= 0 && i4 < 16 && i10 >= 0 && i10 < 16 && (iArr[(i10 * 16) + i4] >>> 24) != 0;
    }
}
