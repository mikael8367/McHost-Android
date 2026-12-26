package hf;

import af.a2;
import bf.f3;
import java.util.List;
import l0.t0;
import lf.g4;
import lf.q;
import lf.u2;
import lf.x6;
import lf.y2;
import vf.r;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f23397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f23398c;

    public /* synthetic */ d(t0 t0Var, t0 t0Var2, int i4) {
        this.f23396a = i4;
        this.f23397b = t0Var;
        this.f23398c = t0Var2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f23396a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                if (it.length() <= 120) {
                    this.f23397b.setValue(it);
                    this.f23398c.setValue(Boolean.FALSE);
                }
                return r.f34459a;
            case 1:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                if (it2.length() <= 6000) {
                    this.f23397b.setValue(it2);
                    this.f23398c.setValue(Boolean.FALSE);
                }
                return r.f34459a;
            case 2:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                this.f23397b.setValue(it3);
                u2.h(this.f23398c);
                break;
            case 3:
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                y.f.a(LazyColumn, null, q.f27412t0, 3);
                List list = (List) this.f23397b.getValue();
                if (list == null) {
                    list = t.f35060a;
                }
                LazyColumn.b(list.size(), null, new a2(13, list), new t0.a(-632812321, new y2(list, this.f23398c, 0), true));
                break;
            case 4:
                y.f LazyColumn2 = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn2, "$this$LazyColumn");
                List list2 = g4.f26967a;
                LazyColumn2.b(list2.size(), null, new a2(21, list2), new t0.a(-632812321, new f3(list2, this.f23397b, (Object) this.f23398c, 2), true));
                break;
            case 5:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                this.f23397b.setValue(Boolean.FALSE);
                this.f23398c.setValue(it4);
                break;
            case 6:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                this.f23397b.setValue(Boolean.FALSE);
                this.f23398c.setValue(it5);
                break;
            default:
                String it6 = (String) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                x6.e(this.f23397b, false);
                this.f23398c.setValue(it6);
                break;
        }
        return r.f34459a;
    }
}
