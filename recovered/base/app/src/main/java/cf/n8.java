package cf;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4411a = new sg.i("[0-9]+(\\.[0-9]+)*");

    public static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return wf.t.f35060a;
        }
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArray.optString(it.nextInt()));
        }
        return arrayList;
    }
}
