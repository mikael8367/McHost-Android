package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 implements f5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1488b;

    public /* synthetic */ p0(Object obj, int i4) {
        this.f1487a = i4;
        this.f1488b = obj;
    }

    @Override // f5.e
    public final Bundle a() {
        switch (this.f1487a) {
            case 0:
                return q0.a((q0) this.f1488b);
            case 1:
                return d.o.g((d.o) this.f1488b);
            case 2:
                g4.p pVar = (g4.p) this.f1488b;
                while (g4.p.i(pVar.h())) {
                }
                pVar.f22039b.f(n.ON_STOP);
                return new Bundle();
            case 3:
                return ((g4.c0) this.f1488b).S();
            default:
                Map mapD = ((u0.k) this.f1488b).d();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) mapD).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
        }
    }
}
