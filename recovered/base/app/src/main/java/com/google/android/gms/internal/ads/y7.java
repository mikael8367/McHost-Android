package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.RemoteException;
import android.util.SparseArray;
import android.webkit.WebView;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y7 implements q7 {
    public static final byte[] D = {0, 7, 8, 15};
    public static final byte[] E = {0, 119, -120, -1};
    public static final byte[] F = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f14788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f14789f;

    public y7(Context context, zr zrVar, a8.a aVar, Executor executor) {
        this.f14784a = new Object();
        this.f14789f = new AtomicBoolean(false);
        this.f14785b = context.getApplicationContext();
        this.f14788e = aVar;
        this.f14787d = zrVar;
        this.C = executor;
    }

    public static s7 c(gl0 gl0Var, int i4) {
        int[] iArr;
        int iH;
        int iH2;
        int iH3;
        int iH4;
        int i10 = 8;
        int iH5 = gl0Var.h(8);
        gl0Var.f(8);
        int i11 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrG = g();
        int[] iArrJ = j();
        int i12 = i4 - 2;
        while (i12 > 0) {
            int iH6 = gl0Var.h(i10);
            int iH7 = gl0Var.h(i10);
            if ((iH7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrG : iArrJ;
            }
            if ((iH7 & 1) != 0) {
                iH3 = gl0Var.h(i10);
                iH4 = gl0Var.h(i10);
                iH = gl0Var.h(i10);
                iH2 = gl0Var.h(i10);
                i12 -= 6;
            } else {
                int iH8 = gl0Var.h(6) << 2;
                int iH9 = gl0Var.h(4) << 4;
                i12 -= 4;
                iH = gl0Var.h(4) << 4;
                iH2 = gl0Var.h(2) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
            }
            if (iH3 == 0) {
                iH = i11;
            }
            if (iH3 == 0) {
                iH4 = i11;
            }
            int i13 = i10;
            double d10 = iH3;
            String str = zr0.f15760a;
            double d11 = iH4 - 128;
            double d12 = iH - 128;
            iArr[iH6] = Math.max(0, Math.min((int) ((d12 * 1.772d) + d10), 255)) | (Math.max(0, Math.min((int) ((1.402d * d11) + d10), 255)) << 16) | (((byte) (255 - (iH2 & 255))) << 24) | (Math.max(0, Math.min((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 255)) << i13);
            i11 = 0;
            i10 = i13;
            iH5 = iH5;
            iArrJ = iArrJ;
        }
        return new s7(iH5, iArr2, iArrG, iArrJ);
    }

    public static u7 d(gl0 gl0Var) {
        byte[] bArr;
        int iH = gl0Var.h(16);
        gl0Var.f(4);
        int iH2 = gl0Var.h(2);
        boolean zG = gl0Var.g();
        gl0Var.f(1);
        byte[] bArr2 = zr0.f15761b;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = gl0Var.h(16);
                int iH4 = gl0Var.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    iz.N(gl0Var.f8316c == 0);
                    System.arraycopy(gl0Var.f8314a, gl0Var.f8315b, bArr2, 0, iH3);
                    gl0Var.f8315b += iH3;
                    gl0Var.m();
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    iz.N(gl0Var.f8316c == 0);
                    System.arraycopy(gl0Var.f8314a, gl0Var.f8315b, bArr, 0, iH4);
                    gl0Var.f8315b += iH4;
                    gl0Var.m();
                }
            }
            return new u7(iH, zG, bArr2, bArr);
        }
        gl0Var.f(gl0Var.h(8) * 16);
        bArr = bArr2;
        return new u7(iH, zG, bArr2, bArr);
    }

    public static JSONObject f(Context context, a8.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) cn.f6931f.o()).booleanValue()) {
                jSONObject.put("package_name", context.getPackageName());
            }
            jSONObject.put("js", aVar.f274a);
            jSONObject.put("mf", cn.f6932g.o());
            jSONObject.put("cl", "982601081");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451001);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", f9.d.d(context, ModuleDescriptor.MODULE_ID, false));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i4 = 1; i4 < 16; i4++) {
            int i10 = i4 & 4;
            int i11 = i4 & 2;
            int i12 = i4 & 1;
            if (i4 < 8) {
                iArr[i4] = ((1 != i12 ? 0 : 255) << 16) | (-16777216) | ((i11 != 0 ? 255 : 0) << 8) | (i10 == 0 ? 0 : 255);
            } else {
                iArr[i4] = ((1 != i12 ? 0 : 127) << 16) | (-16777216) | ((i11 != 0 ? 127 : 0) << 8) | (i10 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            if (i4 < 8) {
                iArr[i4] = (((i4 & 2) != 0 ? 255 : 0) << 8) | ((1 != (i4 & 1) ? 0 : 255) << 16) | 1056964608 | ((i4 & 4) == 0 ? 0 : 255);
            } else {
                int i10 = i4 & 136;
                if (i10 == 0) {
                    iArr[i4] = ((((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i4 & 1) ? 0 : 85) + ((i4 & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i4 & 4) == 0 ? 0 : 85) + ((i4 & 64) == 0 ? 0 : 170));
                } else if (i10 == 8) {
                    iArr[i4] = ((((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i4 & 1) ? 0 : 85) + ((i4 & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i4 & 4) == 0 ? 0 : 85) + ((i4 & 64) == 0 ? 0 : 170));
                } else if (i10 == 128) {
                    iArr[i4] = (((((i4 & 2) != 0 ? 43 : 0) + 127) + ((i4 & 32) != 0 ? 85 : 0)) << 8) | ((((1 != (i4 & 1) ? 0 : 43) + 127) + ((i4 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i4 & 4) == 0 ? 0 : 43) + 127 + ((i4 & 64) == 0 ? 0 : 85));
                } else if (i10 == 136) {
                    iArr[i4] = ((((i4 & 2) != 0 ? 43 : 0) + ((i4 & 32) != 0 ? 85 : 0)) << 8) | (((1 != (i4 & 1) ? 0 : 43) + ((i4 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i4 & 4) == 0 ? 0 : 43) + ((i4 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0201 A[LOOP:3: B:89:0x0163->B:122:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x01fa A[SYNTHETIC] */
    public static void k(byte[] bArr, int[] iArr, int i4, int i10, int i11, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        char c10;
        int iH;
        int iH2;
        int iH3;
        int i12;
        int iH4;
        int iH5;
        int i13;
        int i14;
        int iH6;
        int i15;
        Paint paint2 = paint;
        gl0 gl0Var = new gl0(bArr, bArr.length);
        int i16 = i10;
        int i17 = i11;
        byte[] bArrL = null;
        byte[] bArrL2 = null;
        byte[] bArrL3 = null;
        while (gl0Var.b() != 0) {
            int iH7 = gl0Var.h(8);
            if (iH7 != 240) {
                int i18 = 4;
                int i19 = 1;
                int i20 = 2;
                switch (iH7) {
                    case 16:
                        int i21 = 1;
                        if (i4 == 3) {
                            if (bArrL == null) {
                                bArr3 = E;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrL;
                            }
                        } else if (i4 != 2) {
                            bArr2 = null;
                        } else if (bArrL3 == null) {
                            bArr3 = D;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrL3;
                        }
                        int i22 = 0;
                        while (true) {
                            int iH8 = gl0Var.h(2);
                            if (iH8 != 0) {
                                iH2 = i21;
                                iH = iH8;
                            } else {
                                if (gl0Var.g()) {
                                    iH3 = gl0Var.h(3) + 3;
                                    iH = gl0Var.h(2);
                                } else {
                                    if (gl0Var.g()) {
                                        iH2 = i21;
                                        iH = 0;
                                    } else {
                                        int iH9 = gl0Var.h(2);
                                        if (iH9 == 0) {
                                            c10 = 4;
                                            i22 = i21;
                                            iH = 0;
                                            iH2 = 0;
                                        } else if (iH9 == i21) {
                                            c10 = 4;
                                            i22 = i22;
                                            iH2 = 2;
                                            iH = 0;
                                        } else if (iH9 == 2) {
                                            c10 = 4;
                                            i22 = i22;
                                            iH2 = gl0Var.h(4) + 12;
                                            iH = gl0Var.h(2);
                                        } else if (iH9 != 3) {
                                            iH = 0;
                                            iH2 = 0;
                                        } else {
                                            iH3 = gl0Var.h(8) + 29;
                                            iH = gl0Var.h(2);
                                        }
                                        if (iH2 == 0 && paint2 != null) {
                                            int i23 = i17 + 1;
                                            float f10 = i17;
                                            if (bArr2 != 0) {
                                                iH = bArr2[iH];
                                            }
                                            paint2.setColor(iArr[iH]);
                                            canvas.drawRect(i16, f10, i16 + iH2, i23, paint2);
                                        }
                                        i16 += iH2;
                                        if (i22 != 0) {
                                            gl0Var.k();
                                        } else {
                                            paint2 = paint;
                                            i22 = i22;
                                            i21 = 1;
                                        }
                                    }
                                    c10 = 4;
                                    if (iH2 == 0) {
                                    }
                                    i16 += iH2;
                                    if (i22 != 0) {
                                        gl0Var.k();
                                    } else {
                                        paint2 = paint;
                                        i22 = i22;
                                        i21 = 1;
                                    }
                                }
                                iH2 = iH3;
                            }
                            c10 = 4;
                            if (iH2 == 0) {
                            }
                            i16 += iH2;
                            if (i22 != 0) {
                                gl0Var.k();
                            } else {
                                paint2 = paint;
                                i22 = i22;
                                i21 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i4 == 3 ? bArrL2 == null ? F : bArrL2 : null;
                        boolean z2 = false;
                        while (true) {
                            int iH10 = gl0Var.h(i18);
                            if (iH10 != 0) {
                                i12 = 1;
                                z2 = z2;
                            } else if (gl0Var.g()) {
                                if (gl0Var.g()) {
                                    int iH11 = gl0Var.h(i20);
                                    if (iH11 == 0) {
                                        i12 = 1;
                                    } else if (iH11 == 1) {
                                        i12 = i20;
                                    } else if (iH11 == i20) {
                                        iH4 = gl0Var.h(i18) + 9;
                                        iH5 = gl0Var.h(i18);
                                    } else if (iH11 != 3) {
                                        z2 = z2;
                                        iH10 = 0;
                                        i12 = 0;
                                    } else {
                                        iH4 = gl0Var.h(8) + 25;
                                        iH5 = gl0Var.h(i18);
                                    }
                                    iH10 = 0;
                                } else {
                                    iH4 = gl0Var.h(i20) + i18;
                                    iH5 = gl0Var.h(i18);
                                }
                                i12 = iH4;
                                z2 = z2;
                                iH10 = iH5;
                            } else {
                                int iH12 = gl0Var.h(3);
                                if (iH12 != 0) {
                                    i12 = iH12 + 2;
                                    iH10 = 0;
                                } else {
                                    z2 = true;
                                    iH10 = 0;
                                    i12 = 0;
                                }
                            }
                            if (i12 == 0 || paint2 == null) {
                                i13 = i20;
                            } else {
                                int i24 = i17 + 1;
                                float f11 = i17;
                                if (bArr4 != 0) {
                                    iH10 = bArr4[iH10];
                                }
                                paint2.setColor(iArr[iH10]);
                                i13 = 2;
                                canvas.drawRect(i16, f11, i16 + i12, i24, paint2);
                            }
                            i16 += i12;
                            if (z2) {
                                gl0Var.k();
                                continue;
                            } else {
                                i20 = i13;
                                z2 = z2;
                                i18 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i25 = i16;
                        int i26 = 0;
                        while (true) {
                            int iH13 = gl0Var.h(8);
                            if (iH13 != 0) {
                                i14 = i26;
                                iH6 = i19;
                            } else if (gl0Var.g()) {
                                i14 = i26;
                                iH6 = gl0Var.h(7);
                                iH13 = gl0Var.h(8);
                            } else {
                                int iH14 = gl0Var.h(7);
                                if (iH14 != 0) {
                                    i14 = i26;
                                    iH6 = iH14;
                                    iH13 = 0;
                                } else {
                                    i14 = i19;
                                    iH13 = 0;
                                    iH6 = 0;
                                }
                            }
                            if (iH6 == 0 || paint2 == null) {
                                i15 = i19;
                            } else {
                                paint2.setColor(iArr[iH13]);
                                i15 = i19;
                                canvas.drawRect(i25, i17, i25 + iH6, i17 + 1, paint2);
                            }
                            i25 += iH6;
                            if (i14 != 0) {
                                i16 = i25;
                                continue;
                            } else {
                                i19 = i15;
                                i26 = i14;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iH7) {
                            case 32:
                                bArrL3 = l(4, 4, gl0Var);
                                break;
                            case 33:
                                bArrL = l(4, 8, gl0Var);
                                break;
                            case 34:
                                bArrL2 = l(16, 8, gl0Var);
                                break;
                            default:
                                continue;
                        }
                        break;
                }
            } else {
                i17 += 2;
                i16 = i10;
            }
            paint2 = paint;
        }
    }

    public static byte[] l(int i4, int i10, gl0 gl0Var) {
        byte[] bArr = new byte[i4];
        for (int i11 = 0; i11 < i4; i11++) {
            bArr[i11] = (byte) gl0Var.h(i10);
        }
        return bArr;
    }

    public ListenableFuture a() {
        synchronized (this.f14784a) {
            try {
                if (((SharedPreferences) this.f14786c) == null) {
                    this.f14786c = ((Context) this.f14785b).getSharedPreferences("google_ads_flags_meta", 0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        SharedPreferences sharedPreferences = (SharedPreferences) this.f14786c;
        long j = sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L;
        u7.k.C.f33316k.getClass();
        if (System.currentTimeMillis() - j < ((Long) cn.f6933h.o()).longValue()) {
            return na1.f10830b;
        }
        return r41.V(((zr) this.f14787d).a(f((Context) this.f14785b, (a8.a) this.f14788e)), new pv(this, 0), ((Boolean) cn.f6937m.o()).booleanValue() ? (Executor) this.C : ky.f9970h);
    }

    public void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            v7.e3 e3VarF = v7.e3.f();
            v7.n nVar = v7.p.f34156g.f34158b;
            Context context = (Context) this.f14785b;
            String str = (String) this.f14786c;
            is isVar = (is) this.f14789f;
            nVar.getClass();
            v7.k0 k0Var = (v7.k0) new v7.h(nVar, context, e3VarF, str, isVar).d(context, false);
            this.f14784a = k0Var;
            if (k0Var != null) {
                v7.e2 e2Var = (v7.e2) this.f14787d;
                e2Var.f34064n = jCurrentTimeMillis;
                k0Var.g2(new vi((jg0) this.f14788e, str));
                v7.k0 k0Var2 = (v7.k0) this.f14784a;
                ((v7.d3) this.C).getClass();
                k0Var2.P1(v7.d3.a(context, e2Var));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.q7
    public void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        boolean z2;
        l7 l7Var;
        char c10;
        char c11;
        char c12;
        int i11;
        int i12;
        w7 w7Var;
        int i13;
        w7 w7Var2;
        int iH;
        int iH2;
        int i14;
        int iH3;
        Canvas canvas = (Canvas) this.f14786c;
        sh.a aVar = (sh.a) this.f14789f;
        gl0 gl0Var = new gl0(bArr, i4 + i10);
        gl0Var.d(i4);
        while (true) {
            z2 = true;
            if (gl0Var.b() >= 48 && gl0Var.h(8) == 15) {
                int iH4 = gl0Var.h(8);
                int i15 = 16;
                int iH5 = gl0Var.h(16);
                int iH6 = gl0Var.h(16);
                int iC = gl0Var.c() + iH6;
                if (iH6 * 8 > gl0Var.b()) {
                    yv0.A("DvbParser", "Data field length exceeds limit");
                    gl0Var.f(gl0Var.b());
                } else {
                    switch (iH4) {
                        case 16:
                            if (iH5 == aVar.f32202a) {
                                t5 t5Var = (t5) aVar.f32210i;
                                gl0Var.h(8);
                                int iH7 = gl0Var.h(4);
                                int iH8 = gl0Var.h(2);
                                gl0Var.f(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i16 = iH6 - 2; i16 > 0; i16 -= 6) {
                                    int iH9 = gl0Var.h(8);
                                    gl0Var.f(8);
                                    sparseArray.put(iH9, new v7(gl0Var.h(16), gl0Var.h(16)));
                                }
                                t5 t5Var2 = new t5(iH7, sparseArray, iH8);
                                if (iH8 != 0) {
                                    aVar.f32210i = t5Var2;
                                    ((SparseArray) aVar.f32204c).clear();
                                    ((SparseArray) aVar.f32205d).clear();
                                    ((SparseArray) aVar.f32206e).clear();
                                } else if (t5Var != null && t5Var.f13112a != iH7) {
                                    aVar.f32210i = t5Var2;
                                }
                            }
                            break;
                        case 17:
                            t5 t5Var3 = (t5) aVar.f32210i;
                            SparseArray sparseArray2 = (SparseArray) aVar.f32204c;
                            if (iH5 == aVar.f32202a && t5Var3 != null) {
                                int iH10 = gl0Var.h(8);
                                gl0Var.f(4);
                                boolean zG = gl0Var.g();
                                gl0Var.f(3);
                                int iH11 = gl0Var.h(16);
                                int iH12 = gl0Var.h(16);
                                gl0Var.h(3);
                                int iH13 = gl0Var.h(3);
                                gl0Var.f(2);
                                int iH14 = gl0Var.h(8);
                                int iH15 = gl0Var.h(8);
                                int iH16 = gl0Var.h(4);
                                int iH17 = gl0Var.h(2);
                                gl0Var.f(2);
                                int i17 = iH6 - 10;
                                SparseArray sparseArray3 = new SparseArray();
                                while (i17 > 0) {
                                    int iH18 = gl0Var.h(i15);
                                    int iH19 = gl0Var.h(2);
                                    gl0Var.h(2);
                                    int iH20 = gl0Var.h(12);
                                    gl0Var.f(4);
                                    int iH21 = gl0Var.h(12);
                                    int i18 = i17 - 6;
                                    if (iH19 == 1 || iH19 == 2) {
                                        gl0Var.h(8);
                                        gl0Var.h(8);
                                        i17 -= 8;
                                    } else {
                                        i17 = i18;
                                    }
                                    sparseArray3.put(iH18, new x7(iH20, iH21));
                                    i15 = 16;
                                }
                                w7 w7Var3 = new w7(iH10, zG, iH11, iH12, iH13, iH14, iH15, iH16, iH17, sparseArray3);
                                if (t5Var3.f13113b == 0 && (w7Var2 = (w7) sparseArray2.get(iH10)) != null) {
                                    int i19 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = w7Var2.j;
                                        if (i19 < sparseArray4.size()) {
                                            w7Var3.j.put(sparseArray4.keyAt(i19), (x7) sparseArray4.valueAt(i19));
                                            i19++;
                                        }
                                    }
                                }
                                sparseArray2.put(w7Var3.f14120a, w7Var3);
                            }
                            break;
                        case 18:
                            if (iH5 == aVar.f32202a) {
                                s7 s7VarC = c(gl0Var, iH6);
                                ((SparseArray) aVar.f32205d).put(s7VarC.f12698a, s7VarC);
                            } else if (iH5 == aVar.f32203b) {
                                s7 s7VarC2 = c(gl0Var, iH6);
                                ((SparseArray) aVar.f32207f).put(s7VarC2.f12698a, s7VarC2);
                            }
                            break;
                        case 19:
                            if (iH5 == aVar.f32202a) {
                                u7 u7VarD = d(gl0Var);
                                ((SparseArray) aVar.f32206e).put(u7VarD.f13499a, u7VarD);
                            } else if (iH5 == aVar.f32203b) {
                                u7 u7VarD2 = d(gl0Var);
                                ((SparseArray) aVar.f32208g).put(u7VarD2.f13499a, u7VarD2);
                            }
                            break;
                        case 20:
                            if (iH5 == aVar.f32202a) {
                                gl0Var.f(4);
                                boolean zG2 = gl0Var.g();
                                gl0Var.f(3);
                                int iH22 = gl0Var.h(16);
                                int iH23 = gl0Var.h(16);
                                if (zG2) {
                                    int iH24 = gl0Var.h(16);
                                    iH = gl0Var.h(16);
                                    iH3 = gl0Var.h(16);
                                    iH2 = gl0Var.h(16);
                                    i14 = iH24;
                                } else {
                                    iH = iH22;
                                    iH2 = iH23;
                                    i14 = 0;
                                    iH3 = 0;
                                }
                                aVar.f32209h = new t7(iH22, iH23, i14, iH, iH3, iH2);
                            }
                            break;
                    }
                    gl0Var.l(iC - gl0Var.c());
                }
            }
        }
        t5 t5Var4 = (t5) aVar.f32210i;
        if (t5Var4 == null) {
            s61 s61Var = v61.f13811b;
            l7Var = new l7(r71.f12346e, -9223372036854775807L, -9223372036854775807L);
        } else {
            t7 t7Var = (t7) aVar.f32209h;
            if (t7Var == null) {
                t7Var = (t7) this.f14787d;
            }
            t7 t7Var2 = t7Var;
            Bitmap bitmap = (Bitmap) this.C;
            if (bitmap == null || t7Var2.f13146a + 1 != bitmap.getWidth() || t7Var2.f13147b + 1 != ((Bitmap) this.C).getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(t7Var2.f13146a + 1, t7Var2.f13147b + 1, Bitmap.Config.ARGB_8888);
                this.C = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray5 = (SparseArray) t5Var4.f13114c;
            int i20 = 0;
            while (i20 < sparseArray5.size()) {
                canvas.save();
                v7 v7Var = (v7) sparseArray5.valueAt(i20);
                w7 w7Var4 = (w7) ((SparseArray) aVar.f32204c).get(sparseArray5.keyAt(i20));
                int i21 = v7Var.f13812a + t7Var2.f13148c;
                int i22 = v7Var.f13813b + t7Var2.f13150e;
                int i23 = w7Var4.f14122c;
                int i24 = i21 + i23;
                int iMin = Math.min(i24, t7Var2.f13149d);
                boolean z8 = z2;
                int i25 = w7Var4.f14123d;
                int i26 = i22 + i25;
                canvas.clipRect(i21, i22, iMin, Math.min(i26, t7Var2.f13151f));
                int i27 = w7Var4.f14125f;
                s7 s7Var = (s7) ((SparseArray) aVar.f32205d).get(i27);
                if (s7Var == null && (s7Var = (s7) ((SparseArray) aVar.f32207f).get(i27)) == null) {
                    s7Var = (s7) this.f14788e;
                }
                SparseArray sparseArray6 = w7Var4.j;
                SparseArray sparseArray7 = sparseArray5;
                int i28 = i22;
                int i29 = 0;
                while (i29 < sparseArray6.size()) {
                    int iKeyAt = sparseArray6.keyAt(i29);
                    int i30 = i29;
                    x7 x7Var = (x7) sparseArray6.valueAt(i29);
                    int i31 = i21;
                    u7 u7Var = (u7) ((SparseArray) aVar.f32206e).get(iKeyAt);
                    if (u7Var == null) {
                        u7Var = (u7) ((SparseArray) aVar.f32208g).get(iKeyAt);
                    }
                    u7 u7Var2 = u7Var;
                    if (u7Var2 != null) {
                        Paint paint = u7Var2.f13500b ? null : (Paint) this.f14784a;
                        int i32 = w7Var4.f14124e;
                        w7 w7Var5 = w7Var4;
                        int i33 = i31 + x7Var.f14470a;
                        int i34 = i28 + x7Var.f14471b;
                        int[] iArr = i32 == 3 ? s7Var.f12701d : i32 == 2 ? s7Var.f12700c : s7Var.f12699b;
                        w7Var = w7Var5;
                        Paint paint2 = paint;
                        i13 = i25;
                        i12 = i28;
                        k(u7Var2.f13501c, iArr, i32, i33, i34, paint2, canvas);
                        k(u7Var2.f13502d, iArr, i32, i33, i34 + 1, paint2, canvas);
                    } else {
                        i12 = i28;
                        w7Var = w7Var4;
                        i13 = i25;
                    }
                    i28 = i12;
                    i20 = i20;
                    w7Var4 = w7Var;
                    i21 = i31;
                    i29 = i30 + 1;
                    i24 = i24;
                    i23 = i23;
                    arrayList = arrayList;
                    aVar = aVar;
                    t7Var2 = t7Var2;
                    sparseArray6 = sparseArray6;
                    i25 = i13;
                }
                int i35 = i28;
                int i36 = i20;
                sh.a aVar2 = aVar;
                w7 w7Var6 = w7Var4;
                int i37 = i21;
                t7 t7Var3 = t7Var2;
                int i38 = i25;
                ArrayList arrayList2 = arrayList;
                int i39 = i23;
                int i40 = i24;
                float f10 = i35;
                float f11 = i37;
                if (w7Var6.f14121b) {
                    int i41 = w7Var6.f14124e;
                    c11 = 3;
                    if (i41 == 3) {
                        i11 = s7Var.f12701d[w7Var6.f14126g];
                        c12 = 2;
                    } else {
                        c12 = 2;
                        i11 = i41 == 2 ? s7Var.f12700c[w7Var6.f14127h] : s7Var.f12699b[w7Var6.f14128i];
                    }
                    Paint paint3 = (Paint) this.f14785b;
                    paint3.setColor(i11);
                    c10 = c12;
                    canvas.drawRect(f11, f10, i40, i26, paint3);
                } else {
                    c10 = 2;
                    c11 = 3;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) this.C, i37, i35, i39, i38);
                float f12 = t7Var3.f13146a;
                float f13 = f11 / f12;
                float f14 = t7Var3.f13147b;
                f50 f50Var = new f50(null, null, null, bitmapCreateBitmap2, f10 / f14, 0, 0, f13, 0, Integer.MIN_VALUE, -3.4028235E38f, i39 / f12, i38 / f14, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                arrayList = arrayList2;
                arrayList.add(f50Var);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i20 = i36 + 1;
                t7Var2 = t7Var3;
                sparseArray5 = sparseArray7;
                aVar = aVar2;
                z2 = z8;
            }
            l7Var = new l7(arrayList, -9223372036854775807L, -9223372036854775807L);
        }
        cVar.mo33zza(l7Var);
    }

    public sl1 h() throws GeneralSecurityException {
        tk0 tk0Var;
        tk0 tk0Var2;
        tl1 tl1Var = (tl1) this.f14784a;
        if (tl1Var == null) {
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }
        tk0 tk0Var3 = (tk0) this.f14786c;
        if (tk0Var3 == null || (tk0Var = (tk0) this.f14787d) == null) {
            throw new GeneralSecurityException("Cannot build without prime factors");
        }
        tk0 tk0Var4 = (tk0) this.f14785b;
        if (tk0Var4 == null) {
            throw new GeneralSecurityException("Cannot build without private exponent");
        }
        tk0 tk0Var5 = (tk0) this.f14788e;
        if (tk0Var5 == null || (tk0Var2 = (tk0) this.f14789f) == null) {
            throw new GeneralSecurityException("Cannot build without prime exponents");
        }
        tk0 tk0Var6 = (tk0) this.C;
        if (tk0Var6 == null) {
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        }
        BigInteger bigInteger = tl1Var.N.f12442b;
        BigInteger bigInteger2 = tl1Var.O;
        BigInteger bigInteger3 = (BigInteger) tk0Var3.f13270b;
        BigInteger bigInteger4 = (BigInteger) tk0Var.f13270b;
        BigInteger bigInteger5 = (BigInteger) tk0Var4.f13270b;
        BigInteger bigInteger6 = (BigInteger) tk0Var5.f13270b;
        BigInteger bigInteger7 = (BigInteger) tk0Var2.f13270b;
        BigInteger bigInteger8 = (BigInteger) tk0Var6.f13270b;
        if (!bigInteger3.isProbablePrime(10)) {
            throw new GeneralSecurityException("p is not a prime");
        }
        if (!bigInteger4.isProbablePrime(10)) {
            throw new GeneralSecurityException("q is not a prime");
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger9);
        BigInteger bigIntegerSubtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger9)) {
            throw new GeneralSecurityException("D is invalid.");
        }
        if (!bigInteger.multiply(bigInteger6).mod(bigIntegerSubtract).equals(bigInteger9)) {
            throw new GeneralSecurityException("dP is invalid.");
        }
        if (!bigInteger.multiply(bigInteger7).mod(bigIntegerSubtract2).equals(bigInteger9)) {
            throw new GeneralSecurityException("dQ is invalid.");
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new sl1((tl1) this.f14784a, (tk0) this.f14786c, (tk0) this.f14787d, (tk0) this.f14785b, (tk0) this.f14788e, (tk0) this.f14789f, (tk0) this.C);
        }
        throw new GeneralSecurityException("qInv is invalid.");
    }

    public zl1 i() throws GeneralSecurityException {
        tk0 tk0Var;
        tk0 tk0Var2;
        am1 am1Var = (am1) this.f14784a;
        if (am1Var == null) {
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }
        tk0 tk0Var3 = (tk0) this.f14786c;
        if (tk0Var3 == null || (tk0Var = (tk0) this.f14787d) == null) {
            throw new GeneralSecurityException("Cannot build without prime factors");
        }
        tk0 tk0Var4 = (tk0) this.f14785b;
        if (tk0Var4 == null) {
            throw new GeneralSecurityException("Cannot build without private exponent");
        }
        tk0 tk0Var5 = (tk0) this.f14788e;
        if (tk0Var5 == null || (tk0Var2 = (tk0) this.f14789f) == null) {
            throw new GeneralSecurityException("Cannot build without prime exponents");
        }
        tk0 tk0Var6 = (tk0) this.C;
        if (tk0Var6 == null) {
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        }
        BigInteger bigInteger = am1Var.N.f15324b;
        BigInteger bigInteger2 = am1Var.O;
        BigInteger bigInteger3 = (BigInteger) tk0Var3.f13270b;
        BigInteger bigInteger4 = (BigInteger) tk0Var.f13270b;
        BigInteger bigInteger5 = (BigInteger) tk0Var4.f13270b;
        BigInteger bigInteger6 = (BigInteger) tk0Var5.f13270b;
        BigInteger bigInteger7 = (BigInteger) tk0Var2.f13270b;
        BigInteger bigInteger8 = (BigInteger) tk0Var6.f13270b;
        if (!bigInteger3.isProbablePrime(10)) {
            throw new GeneralSecurityException("p is not a prime");
        }
        if (!bigInteger4.isProbablePrime(10)) {
            throw new GeneralSecurityException("q is not a prime");
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger9);
        BigInteger bigIntegerSubtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger9)) {
            throw new GeneralSecurityException("D is invalid.");
        }
        if (!bigInteger.multiply(bigInteger6).mod(bigIntegerSubtract).equals(bigInteger9)) {
            throw new GeneralSecurityException("dP is invalid.");
        }
        if (!bigInteger.multiply(bigInteger7).mod(bigIntegerSubtract2).equals(bigInteger9)) {
            throw new GeneralSecurityException("dQ is invalid.");
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new zl1((am1) this.f14784a, (tk0) this.f14786c, (tk0) this.f14787d, (tk0) this.f14785b, (tk0) this.f14788e, (tk0) this.f14789f, (tk0) this.C);
        }
        throw new GeneralSecurityException("qInv is invalid.");
    }

    public /* synthetic */ y7(boolean z2) {
        this.f14784a = null;
        this.f14785b = null;
        this.f14786c = null;
        this.f14787d = null;
        this.f14788e = null;
        this.f14789f = null;
        this.C = null;
    }

    public y7() {
        this.f14789f = new q.u(0);
        this.C = new q.u(0);
    }

    public y7(Context context, String str, v7.e2 e2Var, jg0 jg0Var) {
        this.f14789f = new is();
        this.f14785b = context;
        this.f14786c = str;
        this.f14787d = e2Var;
        this.f14788e = jg0Var;
        this.C = v7.d3.f34049a;
    }

    public y7(cm cmVar, WebView webView, String str, String str2, tu0 tu0Var) {
        this.f14786c = new ArrayList();
        this.f14787d = new HashMap();
        this.f14784a = cmVar;
        this.f14785b = webView;
        this.C = tu0Var;
        this.f14789f = str;
        this.f14788e = str2;
    }
}
