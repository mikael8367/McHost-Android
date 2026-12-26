package cf;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s3 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4808b;

    public /* synthetic */ s3(Object obj, int i4) {
        this.f4807a = i4;
        this.f4808b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z2;
        switch (this.f4807a) {
            case 0:
                int iCompare = ((r3) this.f4808b).compare(obj, obj2);
                return iCompare != 0 ? iCompare : jg.i(((q3) obj2).f4661c, ((q3) obj).f4661c);
            case 1:
                int iCompare2 = ((b) this.f4808b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : jg.i(((yj) obj).f5387b, ((yj) obj2).f5387b);
            case 2:
                Map map = (Map) this.f4808b;
                Integer num = (Integer) map.get((String) obj2);
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = (Integer) map.get((String) obj);
                return jg.i(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 3:
                int iCompare3 = ((b) this.f4808b).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                wd wdVar = ((ge) obj2).f3807i;
                wd wdVar2 = wd.f5199b;
                return jg.i(Boolean.valueOf(wdVar == wdVar2), Boolean.valueOf(((ge) obj).f3807i == wdVar2));
            case 4:
                int iCompare4 = ((s3) this.f4808b).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                wd wdVar3 = ((ge) obj2).f3807i;
                wd wdVar4 = wd.f5200c;
                return jg.i(Boolean.valueOf(wdVar3 == wdVar4), Boolean.valueOf(((ge) obj).f3807i == wdVar4));
            case 5:
                List list = (List) this.f4808b;
                int iIndexOf = list.indexOf(((ge) obj).f3799a);
                if (iIndexOf < 0) {
                    iIndexOf = Integer.MAX_VALUE;
                }
                Integer numValueOf2 = Integer.valueOf(iIndexOf);
                int iIndexOf2 = list.indexOf(((ge) obj2).f3799a);
                return jg.i(numValueOf2, Integer.valueOf(iIndexOf2 >= 0 ? iIndexOf2 : Integer.MAX_VALUE));
            case 6:
                int iCompare5 = ((b) this.f4808b).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : jg.i(((JSONObject) obj).getString("id"), ((JSONObject) obj2).getString("id"));
            case 7:
                jb jbVar = (jb) obj2;
                Set set = (Set) this.f4808b;
                boolean z8 = set instanceof Collection;
                boolean z10 = true;
                if (z8 && set.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                        } else if (ud.a(jbVar, (String) it.next())) {
                            z2 = true;
                        }
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                jb jbVar2 = (jb) obj;
                if (z8 && set.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (ud.a(jbVar2, (String) it2.next())) {
                        }
                    }
                    z10 = false;
                }
                return jg.i(boolValueOf, Boolean.valueOf(z10));
            case 8:
                int iCompare6 = ((g5) this.f4808b).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : jg.i(Long.valueOf(((JSONObject) obj2).optLong("downloads")), Long.valueOf(((JSONObject) obj).optLong("downloads")));
            case 9:
                ci ciVar = (ci) obj2;
                String str = ((c0) this.f4808b).f3338a;
                ci ciVar2 = (ci) obj;
                return jg.i(Integer.valueOf(v6.a.o(str, ciVar.f3437i, ciVar.j)), Integer.valueOf(v6.a.o(str, ciVar2.f3437i, ciVar2.j)));
            case 10:
                int iCompare7 = ((s3) this.f4808b).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : jg.i(Long.valueOf(((ci) obj2).f3440m), Long.valueOf(((ci) obj).f3440m));
            default:
                int iCompare8 = ((g5) this.f4808b).compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : jg.i(Integer.valueOf(-((String) ((vf.g) obj).f34445a).length()), Integer.valueOf(-((String) ((vf.g) obj2).f34445a).length()));
        }
    }
}
