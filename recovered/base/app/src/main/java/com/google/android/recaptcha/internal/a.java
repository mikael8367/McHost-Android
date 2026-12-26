package com.google.android.recaptcha.internal;

import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import d1.o0;
import h1.e;
import h1.g;
import h1.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import l0.o;
import tg.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ int a(int i4) {
        int i10 = 1;
        if (i4 != 1) {
            i10 = 2;
            if (i4 != 2) {
                i10 = 3;
                if (i4 != 3) {
                    if (i4 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i10;
    }

    public static double b(long j) {
        return TimeExtensionsKt.elapsedMillis(new f(j));
    }

    public static int c(int i4, int i10, int i11) {
        return zzln.zzA(i4) + i10 + i11;
    }

    public static int d(int i4, int i10, String str) {
        return (str.hashCode() + i4) * i10;
    }

    public static int e(List list, int i4, int i10) {
        return (list.hashCode() + i4) * i10;
    }

    public static h1.f f(ArrayList arrayList, k kVar, e eVar, ArrayList arrayList2, o0 o0Var) {
        arrayList.add(kVar);
        e.a(eVar, arrayList2, o0Var);
        return eVar.b();
    }

    public static g g(float f10, float f11) {
        g gVar = new g(0);
        gVar.j(f10, f11);
        return gVar;
    }

    public static Object h(int i4, o oVar, boolean z2) throws Throwable {
        oVar.s(z2);
        oVar.W(i4);
        return oVar.M();
    }

    public static String i(int i4, int i10, String str, String str2, String str3) {
        return str + i4 + str2 + i10 + str3;
    }

    public static String j(long j, String str) {
        return str + j;
    }

    public static String k(String str, int i4, int i10, String str2) {
        return str + i4 + str2 + i10;
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String m(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    public static String n(StringBuilder sb2, int i4, char c10) {
        sb2.append(i4);
        sb2.append(c10);
        return sb2.toString();
    }

    public static StringBuilder o(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static HashMap p(Class cls, xb.a aVar) {
        HashMap map = new HashMap();
        map.put(cls, aVar);
        return map;
    }

    public static Map q(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static /* synthetic */ void r(int i4, String str) {
        if (i4 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(m.h(str));
        m.j(nullPointerException, m.class.getName());
        throw nullPointerException;
    }

    public static /* synthetic */ void s(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void t(o oVar, boolean z2, boolean z8, boolean z10) throws Throwable {
        oVar.s(z2);
        oVar.s(z8);
        oVar.s(z10);
    }

    public static int u(int i4, int i10, int i11) {
        return (Integer.hashCode(i4) + i10) * i11;
    }

    public static /* synthetic */ String v(int i4) {
        if (i4 == 1) {
            return "CROSSED";
        }
        if (i4 != 2) {
            return i4 != 3 ? "null" : "COLLAPSED";
        }
        return "NOT_CROSSED";
    }
}
