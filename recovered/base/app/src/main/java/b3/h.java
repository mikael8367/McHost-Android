package b3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import cf.j5;
import cf.v;
import com.google.android.gms.internal.ads.i0;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f1933a = new i0(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f1934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f1936d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new k());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f1934b = threadPoolExecutor;
        f1935c = new Object();
        f1936d = new u(0);
    }

    public static String a(int i4, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((d) list.get(i10)).f1923e);
            sb2.append("-");
            sb2.append(i4);
            if (i10 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    public static g b(String str, Context context, List list, int i4) {
        int i10;
        Typeface typefaceQ;
        i0 i0Var = f1933a;
        Trace.beginSection(j5.D("getFontSync"));
        try {
            Typeface typeface = (Typeface) i0Var.c(str);
            if (typeface != null) {
                g gVar = new g(typeface);
                Trace.endSection();
                return gVar;
            }
            try {
                a8.g gVarA = c.a(context, list);
                List list2 = (List) gVarA.f296c;
                int i11 = gVarA.f295b;
                if (i11 == 0) {
                    i[] iVarArr = (i[]) list2.get(0);
                    if (iVarArr == null || iVarArr.length == 0) {
                        i10 = 1;
                    } else {
                        int length = iVarArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length) {
                                i10 = 0;
                                break;
                            }
                            int i13 = iVarArr[i12].f1941e;
                            if (i13 != 0) {
                                if (i13 >= 0) {
                                    i10 = i13;
                                    break;
                                }
                                i10 = -3;
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        i10 = -3;
                        break;
                    }
                    i10 = -2;
                }
                if (i10 != 0) {
                    g gVar2 = new g(i10);
                    Trace.endSection();
                    return gVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    i[] iVarArr2 = (i[]) list2.get(0);
                    v vVar = x2.e.f35319a;
                    Trace.beginSection(j5.D("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceQ = x2.e.f35319a.q(context, iVarArr2, i4);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } else {
                    v vVar2 = x2.e.f35319a;
                    Trace.beginSection(j5.D("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceQ = x2.e.f35319a.r(context, list2, i4);
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                if (typefaceQ == null) {
                    g gVar3 = new g(-3);
                    Trace.endSection();
                    return gVar3;
                }
                i0Var.d(str, typefaceQ);
                g gVar4 = new g(typefaceQ);
                Trace.endSection();
                return gVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                g gVar5 = new g(-1);
                Trace.endSection();
                return gVar5;
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
