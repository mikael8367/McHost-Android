package s;

import af.x2;
import android.os.Parcel;
import com.android.billingclient.api.BillingResult;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import org.json.JSONObject;
import sh.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f0 {
    public static ArrayList a(sh.e eVar) {
        o0 o0Var = new o0();
        ArrayList arrayList = eVar.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            sh.b bVar = (sh.b) obj;
            BitSet bitSet = (BitSet) o0Var.get(bVar);
            if (bitSet == null) {
                bitSet = new BitSet();
                o0Var.put(bVar, bitSet);
            }
            bitSet.set(bVar.f32214b);
        }
        return (ArrayList) o0Var.values();
    }

    public static /* synthetic */ long b(int i4) {
        if (i4 == 1) {
            return 1099511627776L;
        }
        if (i4 == 2) {
            return 1073741824L;
        }
        if (i4 == 3) {
            return 1048576L;
        }
        if (i4 == 4) {
            return 1024L;
        }
        if (i4 == 5) {
            return 1L;
        }
        throw null;
    }

    public static int c(float f10, float f11, float f12) {
        return x2.q((f10 + f11) * f12);
    }

    public static int d(float f10, int i4, int i10) {
        return (Float.hashCode(f10) + i4) * i10;
    }

    public static int e(int i4, int i10) {
        return String.valueOf(i4).length() + i10;
    }

    public static int f(int i4, int i10, boolean z2) {
        return (Boolean.hashCode(z2) + i4) * i10;
    }

    public static int g(int i4, long j, int i10) {
        return (Long.hashCode(j) + i4) * i10;
    }

    public static int h(int i4, String str) {
        return String.valueOf(str).length() + i4;
    }

    public static BillingResult i(int i4, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i4);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }

    public static e9.a j(Parcel parcel) {
        e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
        parcel.recycle();
        return aVarZ1;
    }

    public static ClassCastException k(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException l(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String m(int i4, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(i4);
        return sb2.toString();
    }

    public static String n(String str, int i4, String str2) {
        return str + i4 + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(StringBuilder sb2, long j, char c10) {
        sb2.append(j);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String q(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static StringBuilder r(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static l0.w s(zg.d dVar, l0.o oVar) {
        l0.w wVar = new l0.w(dVar);
        oVar.i0(wVar);
        return wVar;
    }

    public static JSONObject t(String str, String str2, String str3, String str4) {
        return new JSONObject().put(str, str2).put(str3, str4);
    }

    public static sf.c u(ue.f fVar, int i4) {
        return sf.a.a(new ue.e(fVar, i4));
    }

    public static w.k v(l0.o oVar) {
        w.k kVar = new w.k();
        oVar.i0(kVar);
        return kVar;
    }

    public static void w(long j, String str, StringBuilder sb2) {
        sb2.append((Object) d1.u.j(j));
        sb2.append(str);
    }

    public static void x(StringBuilder sb2, String str, long j, String str2) {
        sb2.append(str);
        sb2.append(j);
        sb2.append(str2);
    }

    public static /* synthetic */ String y(int i4) {
        if (i4 == 1) {
            return "Measuring";
        }
        if (i4 == 2) {
            return "LookaheadMeasuring";
        }
        if (i4 == 3) {
            return "LayingOut";
        }
        if (i4 != 4) {
            return i4 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }
}
