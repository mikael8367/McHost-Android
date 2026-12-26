package t1;

import android.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final void a(f3.c cVar, y1.n nVar) {
        boolean zF = f0.f(nVar);
        LinkedHashMap linkedHashMap = nVar.f36429d.f36422a;
        if (zF) {
            Object obj = linkedHashMap.get(y1.i.f36418v);
            if (obj == null) {
                obj = null;
            }
            y1.a aVar = (y1.a) obj;
            if (aVar != null) {
                cVar.a(new f3.b(null, R.id.accessibilityActionPageUp, aVar.f36387a, null));
            }
            Object obj2 = linkedHashMap.get(y1.i.f36420x);
            if (obj2 == null) {
                obj2 = null;
            }
            y1.a aVar2 = (y1.a) obj2;
            if (aVar2 != null) {
                cVar.a(new f3.b(null, R.id.accessibilityActionPageDown, aVar2.f36387a, null));
            }
            Object obj3 = linkedHashMap.get(y1.i.f36419w);
            if (obj3 == null) {
                obj3 = null;
            }
            y1.a aVar3 = (y1.a) obj3;
            if (aVar3 != null) {
                cVar.a(new f3.b(null, R.id.accessibilityActionPageLeft, aVar3.f36387a, null));
            }
            Object obj4 = linkedHashMap.get(y1.i.f36421y);
            if (obj4 == null) {
                obj4 = null;
            }
            y1.a aVar4 = (y1.a) obj4;
            if (aVar4 != null) {
                cVar.a(new f3.b(null, R.id.accessibilityActionPageRight, aVar4.f36387a, null));
            }
        }
    }
}
