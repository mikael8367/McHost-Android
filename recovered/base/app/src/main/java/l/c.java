package l;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import cf.pj;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import l0.r1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ String A(int i4) {
        switch (i4) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String a(int i4) {
        if (i4 == 1) {
            return "account_selection_token";
        }
        if (i4 == 2) {
            return "account_selection_state";
        }
        throw null;
    }

    public static int b(int i4, int i10, int i11, int i12) {
        return i4 + i10 + i11 + i12;
    }

    public static int c(int i4, int i10, Map map) {
        return (map.hashCode() + i4) * i10;
    }

    public static Object d(int i4, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i4);
    }

    public static String e(int i4, String str) {
        return str + i4;
    }

    public static String f(int i4, String str, StringBuilder sb2) {
        sb2.append(i4);
        sb2.append(str);
        return sb2.toString();
    }

    public static String g(String str, float f10, String str2) {
        return str + f10 + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String k(StringBuilder sb2, float f10, char c10) {
        sb2.append(f10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, int i4, String str, String str2, String str3) {
        sb2.append(i4);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String m(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String n(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, boolean z2, char c10) {
        sb2.append(z2);
        sb2.append(c10);
        return sb2.toString();
    }

    public static StringBuilder p(String str, String str2) {
        kotlin.jvm.internal.m.e(str, str2);
        return new StringBuilder();
    }

    public static void q(int i4, int i10, int i11, int i12, int i13) {
        pj.e(i4);
        pj.e(i10);
        pj.e(i11);
        pj.e(i12);
        pj.e(i13);
    }

    public static void r(int i4, l0.o oVar, int i10, s1.h hVar) {
        oVar.i0(Integer.valueOf(i4));
        oVar.b(Integer.valueOf(i10), hVar);
    }

    public static void s(int i4, t0.a aVar, r1 r1Var, l0.o oVar, int i10) {
        aVar.invoke(r1Var, oVar, Integer.valueOf(i4));
        oVar.W(i10);
    }

    public static /* synthetic */ void t(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z2 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z2) {
                    executorService.shutdownNow();
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public static void u(StringBuilder sb2, int i4, String str, String str2, String str3) {
        sb2.append(i4);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    public static void v(l0.o oVar, t0.a aVar, l0.o oVar2, Integer num, int i4) {
        aVar.invoke(new r1(oVar), oVar2, num);
        oVar.W(i4);
    }

    public static void w(l0.o oVar, boolean z2, boolean z8, boolean z10, boolean z11) throws Throwable {
        oVar.s(z2);
        oVar.s(z8);
        oVar.s(z10);
        oVar.s(z11);
    }

    public static void x(vc.h hVar, pc.f fVar, pc.f fVar2) {
        fVar.i(hVar.b());
        rc.h.c(fVar2);
    }

    public static String y(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ String z(int i4) {
        switch (i4) {
            case 1:
                return "Alias";
            case 2:
                return "Anchor";
            case 3:
                return "BlockEnd";
            case 4:
                return "BlockEntry";
            case 5:
                return "BlockMappingStart";
            case 6:
                return "BlockSequenceStart";
            case 7:
                return "Directive";
            case 8:
                return "DocumentEnd";
            case 9:
                return "DocumentStart";
            case 10:
                return "FlowEntry";
            case 11:
                return "FlowMappingEnd";
            case 12:
                return "FlowMappingStart";
            case 13:
                return "FlowSequenceEnd";
            case 14:
                return "FlowSequenceStart";
            case 15:
                return "Key";
            case 16:
                return "Scalar";
            case 17:
                return "StreamEnd";
            case 18:
                return "StreamStart";
            case 19:
                return "Tag";
            case 20:
                return "Value";
            case 21:
                return "Whitespace";
            case 22:
                return "Comment";
            case 23:
                return "Error";
            default:
                return "null";
        }
    }
}
