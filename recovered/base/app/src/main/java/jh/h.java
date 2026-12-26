package jh;

import com.google.android.gms.internal.ads.ba0;
import d0.g1;
import java.util.LinkedHashMap;
import java.util.Map;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements fh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fh.a f25091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f25092b;

    public h(fh.a aVar) {
        p pVar = p.f25115a;
        this.f25091a = aVar;
        this.f25092b = new g(p.f25116b, aVar.i());
    }

    @Override // fh.a
    public Object a(ba0 decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        kotlin.jvm.internal.m.f(decoder, "decoder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.jvm.internal.m.f(linkedHashMap, "<this>");
        int size = linkedHashMap.size() * 2;
        ba0 ba0VarB = decoder.b(i());
        while (true) {
            int iC = ba0VarB.c(i());
            if (iC == -1) {
                ba0VarB.n(i());
                kotlin.jvm.internal.m.f(linkedHashMap, "<this>");
                return linkedHashMap;
            }
            int i4 = iC + size;
            LinkedHashMap builder = linkedHashMap;
            kotlin.jvm.internal.m.f(builder, "builder");
            p pVar = p.f25115a;
            g gVar = this.f25092b;
            Object objJ = ba0VarB.j(gVar, i4, pVar, null);
            int iC2 = ba0VarB.c(gVar);
            if (iC2 != i4 + 1) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Value must follow key in a map, index for key: ", i4, iC2, ", returned index for value: ").toString());
            }
            boolean zContainsKey = builder.containsKey(objJ);
            fh.a aVar = this.f25091a;
            builder.put(objJ, (!zContainsKey || (aVar.i().getKind() instanceof hh.c)) ? ba0VarB.j(gVar, iC2, aVar, null) : ba0VarB.j(gVar, iC2, aVar, z.m0(objJ, builder)));
        }
    }

    @Override // fh.a
    public final void c(g1 g1Var, Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.m.f(map, "<this>");
        map.size();
        g descriptor = this.f25092b;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        g1 g1VarA = g1Var.a(descriptor);
        Map map2 = (Map) obj;
        kotlin.jvm.internal.m.f(map2, "<this>");
        int i4 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i10 = i4 + 1;
            g1VarA.h(descriptor, i4, p.f25115a, key);
            i4 += 2;
            g1VarA.h(descriptor, i10, this.f25091a, value);
        }
        g1VarA.l(descriptor);
    }

    @Override // fh.a
    public final hh.d i() {
        return this.f25092b;
    }
}
