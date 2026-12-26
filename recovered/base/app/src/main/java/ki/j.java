package ki;

import com.google.android.gms.internal.ads.ur;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f26099c = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f26101b;

    static {
        Collections.synchronizedMap(new WeakHashMap());
    }

    public j(h hVar, ArrayList arrayList) {
        this.f26100a = hVar;
        this.f26101b = arrayList;
    }

    public static j a(String str) throws ur {
        i iVar;
        h hVar = null;
        if (str == null) {
            return null;
        }
        Map map = f26099c;
        j jVar = (j) map.get(str);
        if (jVar != null) {
            return jVar;
        }
        ArrayList arrayList = new ArrayList();
        String strTrim = str;
        h hVar2 = null;
        h hVar3 = null;
        while (true) {
            if (!strTrim.startsWith("[") && !strTrim.startsWith("(")) {
                if (strTrim.length() > 0) {
                    if (arrayList.size() > 0) {
                        throw new ur("Only fully-qualified sets allowed in multiple set scenario: ".concat(str), 7);
                    }
                    hVar = new h(strTrim);
                    arrayList.add(i.f26094e);
                }
                j jVar2 = new j(hVar, arrayList);
                map.put(str, jVar2);
                return jVar2;
            }
            int iIndexOf = strTrim.indexOf(41);
            int iIndexOf2 = strTrim.indexOf(93);
            if ((iIndexOf2 >= 0 && iIndexOf >= iIndexOf2) || iIndexOf < 0) {
                iIndexOf = iIndexOf2;
            }
            if (iIndexOf < 0) {
                throw new ur("Unbounded range: ".concat(str), 7);
            }
            int i4 = iIndexOf + 1;
            String strSubstring = strTrim.substring(0, i4);
            boolean zStartsWith = strSubstring.startsWith("[");
            boolean zEndsWith = strSubstring.endsWith("]");
            String strTrim2 = strSubstring.substring(1, strSubstring.length() - 1).trim();
            int iIndexOf3 = strTrim2.indexOf(44);
            if (iIndexOf3 >= 0) {
                String strTrim3 = strTrim2.substring(0, iIndexOf3).trim();
                String strTrim4 = strTrim2.substring(iIndexOf3 + 1).trim();
                if (strTrim3.equals(strTrim4)) {
                    throw new ur("Range cannot have identical boundaries: ".concat(strSubstring), 7);
                }
                h hVar4 = strTrim3.length() > 0 ? new h(strTrim3) : null;
                h hVar5 = strTrim4.length() > 0 ? new h(strTrim4) : null;
                if (hVar5 != null && hVar4 != null && hVar5.compareTo(hVar4) < 0) {
                    throw new ur("Range defies version ordering: ".concat(strSubstring), 7);
                }
                iVar = new i(hVar4, zStartsWith, hVar5, zEndsWith);
            } else {
                if (!zStartsWith || !zEndsWith) {
                    throw new ur("Single version must be surrounded by []: ".concat(strSubstring), 7);
                }
                h hVar6 = new h(strTrim2);
                iVar = new i(hVar6, zStartsWith, hVar6, zEndsWith);
            }
            h hVar7 = iVar.f26095a;
            if (hVar2 == null) {
                hVar2 = hVar7;
            }
            if (hVar3 != null && (hVar7 == null || hVar7.compareTo(hVar3) < 0)) {
                throw new ur("Ranges overlap: ".concat(str), 7);
            }
            arrayList.add(iVar);
            strTrim = strTrim.substring(i4).trim();
            if (strTrim.length() > 0 && strTrim.startsWith(",")) {
                strTrim = strTrim.substring(1).trim();
            }
            hVar3 = iVar.f26097c;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Objects.equals(this.f26100a, jVar.f26100a) && this.f26101b.equals(jVar.f26101b);
    }

    public final int hashCode() {
        h hVar = this.f26100a;
        return this.f26101b.hashCode() + ((217 + (hVar == null ? 0 : hVar.hashCode())) * 31);
    }

    public final String toString() {
        h hVar = this.f26100a;
        if (hVar != null) {
            return hVar.f26093a.f26091a;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f26101b.iterator();
        while (it.hasNext()) {
            sb2.append(((i) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        return sb2.toString();
    }
}
