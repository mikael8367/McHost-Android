package r4;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.g1;
import bf.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static v a(x xVar) {
        kotlin.jvm.internal.m.f(xVar, "<this>");
        Iterator it = rg.l.E(b.D, xVar.g(xVar.F, true)).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (v) next;
    }

    public static String b(Context context, int i4) {
        String strValueOf;
        kotlin.jvm.internal.m.f(context, "context");
        if (i4 <= 16777215) {
            return String.valueOf(i4);
        }
        try {
            strValueOf = context.getResources().getResourceName(i4);
        } catch (Resources.NotFoundException unused) {
            strValueOf = String.valueOf(i4);
        }
        kotlin.jvm.internal.m.e(strValueOf, "try {\n                co….toString()\n            }");
        return strValueOf;
    }

    public static rg.j c(v vVar) {
        kotlin.jvm.internal.m.f(vVar, "<this>");
        return rg.l.E(b.C, vVar);
    }

    public static p d(g1 g1Var) {
        l4.a defaultCreationExtras = l4.a.f26537b;
        kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
        x0 x0Var = new x0(g1Var, p.f31362b, defaultCreationExtras);
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(p.class);
        String strB = fVarA.b();
        if (strB != null) {
            return (p) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public static String e(Class cls) {
        LinkedHashMap linkedHashMap = k0.f31344b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            i0 i0Var = (i0) cls.getAnnotation(i0.class);
            strValue = i0Var != null ? i0Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, strValue);
        }
        kotlin.jvm.internal.m.c(strValue);
        return strValue;
    }

    public static final ArrayList f(LinkedHashMap linkedHashMap, kg.c cVar) {
        kotlin.jvm.internal.m.f(linkedHashMap, "<this>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((f) entry.getValue()) != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) cVar.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final d0 g(kg.c cVar) {
        e0 e0Var = new e0();
        cVar.invoke(e0Var);
        boolean z2 = e0Var.f31319b;
        boolean z8 = e0Var.f31320c;
        String str = e0Var.f31322e;
        c0 c0Var = e0Var.f31318a;
        if (str != null) {
            boolean z10 = e0Var.f31323f;
            c0Var.f31308e = str;
            c0Var.f31305b = -1;
            c0Var.f31304a = z10;
        } else {
            int i4 = e0Var.f31321d;
            boolean z11 = e0Var.f31323f;
            c0Var.f31305b = i4;
            c0Var.f31308e = null;
            c0Var.f31304a = z11;
        }
        String str2 = (String) c0Var.f31308e;
        if (str2 == null) {
            return new d0(z2, z8, c0Var.f31305b, false, c0Var.f31304a, c0Var.f31306c, c0Var.f31307d);
        }
        boolean z12 = c0Var.f31304a;
        int i10 = c0Var.f31306c;
        int i11 = c0Var.f31307d;
        int i12 = v.D;
        d0 d0Var = new d0(z2, z8, "android-app://androidx.navigation/".concat(str2).hashCode(), false, z12, i10, i11);
        d0Var.f31316h = str2;
        return d0Var;
    }
}
