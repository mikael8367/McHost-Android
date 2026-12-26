package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.hc;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends c2 {
    private static final g1 zzb;
    private h2 zzd = a3.f17882e;

    static {
        g1 g1Var = new g1();
        zzb = g1Var;
        c2.f(g1.class, g1Var);
    }

    public static f1 q() {
        return (f1) zzb.k();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void r(g1 g1Var, ArrayList arrayList) {
        h2 h2Var = g1Var.zzd;
        if (!((p1) h2Var).f18070a) {
            int size = h2Var.size();
            g1Var.zzd = h2Var.zzd(size + size);
        }
        List list = g1Var.zzd;
        Charset charset = j2.f18014a;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof a3) {
            a3 a3Var = (a3) list;
            int i4 = a3Var.f17884c + size2;
            int length = a3Var.f17883b.length;
            if (i4 > length) {
                if (length != 0) {
                    while (length < i4) {
                        length = hc.r(length, 3, 2, 1, 10);
                    }
                    a3Var.f17883b = Arrays.copyOf(a3Var.f17883b, length);
                } else {
                    a3Var.f17883b = new Object[Math.max(i4, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i10 = 0; i10 < size4; i10++) {
            Object obj = arrayList.get(i10);
            if (obj == null) {
                String strN = s.f0.n("Element at index ", list.size() - size3, " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        throw new NullPointerException(strN);
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", e1.class});
        }
        if (i10 == 3) {
            return new g1();
        }
        if (i10 == 4) {
            return new f1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
