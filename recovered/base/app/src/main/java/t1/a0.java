package t1;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y1.n f32511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1.j f32512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f32513c = new LinkedHashSet();

    public a0(y1.n nVar, Map map) {
        this.f32511a = nVar;
        this.f32512b = nVar.f36429d;
        List listG = nVar.g(false, true);
        int size = listG.size();
        for (int i4 = 0; i4 < size; i4++) {
            y1.n nVar2 = (y1.n) listG.get(i4);
            if (map.containsKey(Integer.valueOf(nVar2.f36432g))) {
                this.f32513c.add(Integer.valueOf(nVar2.f36432g));
            }
        }
    }
}
