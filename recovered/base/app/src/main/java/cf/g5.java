package cf;

import java.util.Comparator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g5 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3759b;

    public /* synthetic */ g5(String str, int i4) {
        this.f3758a = i4;
        this.f3759b = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i4 = this.f3758a;
        String str = this.f3759b;
        switch (i4) {
            case 0:
                return jg.i(Integer.valueOf(d.d((jb) obj, str)), Integer.valueOf(d.d((jb) obj2, str)));
            case 1:
                JSONObject jSONObject = (JSONObject) obj2;
                String strOptString = jSONObject.optString("title");
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("slug");
                kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                Integer numValueOf = Integer.valueOf(v6.a.o(str, strOptString, strOptString2));
                JSONObject jSONObject2 = (JSONObject) obj;
                String strOptString3 = jSONObject2.optString("title");
                kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                String strOptString4 = jSONObject2.optString("slug");
                kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                return jg.i(numValueOf, Integer.valueOf(v6.a.o(str, strOptString3, strOptString4)));
            default:
                vf.g gVar = (vf.g) obj;
                List list = ui.f5034a;
                vf.g gVar2 = (vf.g) obj2;
                return jg.i(Integer.valueOf(ui.b((String) gVar.f34445a, (ni) gVar.f34446b, str)), Integer.valueOf(ui.b((String) gVar2.f34445a, (ni) gVar2.f34446b, str)));
        }
    }
}
