package b5;

import com.google.android.gms.internal.ads.i0;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import x9.d1;
import x9.j1;
import x9.t0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2059h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2060i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d1 d1Var) {
        super(20);
        this.f2060i = d1Var;
    }

    @Override // com.google.android.gms.internal.ads.i0
    public Object a(Object obj) {
        LinkedHashMap linkedHashMap;
        switch (this.f2059h) {
            case 0:
                String key = (String) obj;
                kotlin.jvm.internal.m.f(key, "key");
                return ((i) this.f2060i).f2061a.j0(key);
            case 1:
            default:
                return super.a(obj);
            case 2:
                String str = (String) obj;
                w8.z.e(str);
                d1 d1Var = (d1) this.f2060i;
                d1Var.y();
                w8.z.e(str);
                x9.m mVar = d1Var.f35702b.f35878c;
                z3.T(mVar);
                k9.e eVarH0 = mVar.H0(str);
                if (eVarH0 == null) {
                    return null;
                }
                t0 t0Var = ((j1) d1Var.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.J.f(str, "Populate EES config from database on cache miss. appId");
                d1Var.G(str, d1Var.H(str, (byte[]) eVarH0.f25506b));
                h hVar = d1Var.G;
                synchronized (((kj.d) hVar.f8857g)) {
                    Set setEntrySet = ((r.b) hVar.f8856f).f31214a.entrySet();
                    kotlin.jvm.internal.m.e(setEntrySet, "<get-entries>(...)");
                    linkedHashMap = new LinkedHashMap(setEntrySet.size());
                    Set<Map.Entry> setEntrySet2 = ((r.b) hVar.f8856f).f31214a.entrySet();
                    kotlin.jvm.internal.m.e(setEntrySet2, "<get-entries>(...)");
                    for (Map.Entry entry : setEntrySet2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return (n6) linkedHashMap.get(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.i0
    public void b(boolean z2, Object obj, Object obj2, Object obj3) throws Exception {
        switch (this.f2059h) {
            case 0:
                Object key = (String) obj;
                g5.c oldValue = (g5.c) obj2;
                kotlin.jvm.internal.m.f(key, "key");
                kotlin.jvm.internal.m.f(oldValue, "oldValue");
                oldValue.close();
                super.b(z2, key, oldValue, (g5.c) obj3);
                break;
            case 1:
                n6.f fVar = (n6.f) obj2;
                ((a8.g) ((j7) this.f2060i).f16542b).i((n6.b) obj, fVar.f28403a, fVar.f28404b, fVar.f28405c);
                break;
            default:
                super.b(z2, obj, obj2, obj3);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.i0
    public int g(Object obj, Object obj2) {
        switch (this.f2059h) {
            case 1:
                return ((n6.f) obj2).f28405c;
            default:
                return super.g(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i4, j7 j7Var) {
        super(i4);
        this.f2060i = j7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(25);
        this.f2060i = iVar;
    }
}
