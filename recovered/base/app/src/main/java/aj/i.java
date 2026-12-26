package aj;

import bb.m;
import cf.ie;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import q5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f1013p = new f(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f1014q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[][] f1015r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f1016s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f1017t;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f1018o;

    static {
        HashMap map = new HashMap();
        f1014q = map;
        Boolean bool = Boolean.TRUE;
        map.put("yes", bool);
        Boolean bool2 = Boolean.FALSE;
        map.put("no", bool2);
        map.put(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE, bool);
        map.put("false", bool2);
        map.put("on", bool);
        map.put("off", bool2);
        f1015r = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 17, 2);
        int[] iArr = {2, 8, 10, 16};
        for (int i4 = 0; i4 < 4; i4++) {
            int i10 = iArr[i4];
            f1015r[i10] = new int[]{Integer.toString(Integer.MAX_VALUE, i10).length(), Long.toString(Long.MAX_VALUE, i10).length()};
        }
        f1016s = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)(?:(?:[Tt]|[ \t]+)([0-9][0-9]?):([0-9][0-9]):([0-9][0-9])(?:\\.([0-9]*))?(?:[ \t]*(?:Z|([-+][0-9][0-9]?)(?::([0-9][0-9])?)?))?)?$");
        f1017t = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)$");
    }

    public static Number d(ie ieVar, int i4, String str, int i10) {
        int length = str != null ? str.length() : 0;
        if (i4 < 0) {
            str = l.c.h("-", str);
        }
        int[][] iArr = f1015r;
        int[] iArr2 = i10 < iArr.length ? iArr[i10] : null;
        if (iArr2 == null || length <= iArr2[0]) {
            try {
                try {
                    return Integer.valueOf(str, i10);
                } catch (NumberFormatException unused) {
                    return new BigInteger(str, i10);
                }
            } catch (NumberFormatException unused2) {
                return Long.valueOf(str, i10);
            }
        }
        if (length > iArr2[1]) {
            return new BigInteger(str, i10);
        }
        try {
            return Long.valueOf(str, i10);
        } catch (NumberFormatException unused3) {
            return new BigInteger(str, i10);
        }
    }

    public final void e(hj.c cVar, Map map) {
        g(cVar);
        for (hj.f fVar : cVar.j) {
            hj.d dVar = fVar.f23491a;
            hj.d dVar2 = fVar.f23492b;
            Object objA = a(dVar);
            if (objA != null) {
                try {
                    objA.hashCode();
                } catch (Exception e10) {
                    throw new d("while constructing a mapping", cVar.f23478b, "found unacceptable key " + objA, fVar.f23491a.f23478b, e10);
                }
            }
            Object objA2 = a(dVar2);
            if (dVar.f23481e) {
                this.f1003m.getClass();
                throw new m("Recursive key for mapping is detected but it is not configured to be allowed.", 1);
            }
            map.put(objA, objA2);
        }
    }

    public final void f(hj.c cVar, Set set) {
        g(cVar);
        for (hj.f fVar : cVar.j) {
            hj.d dVar = fVar.f23491a;
            Object objA = a(dVar);
            if (objA != null) {
                try {
                    objA.hashCode();
                } catch (Exception e10) {
                    throw new d("while constructing a Set", cVar.f23478b, "found unacceptable key " + objA, fVar.f23491a.f23478b, e10);
                }
            }
            if (dVar.f23481e) {
                this.f998g.add(0, new oj.b(set, objA));
            } else {
                set.add(objA);
            }
        }
    }

    public final void g(hj.c cVar) {
        j jVar = this.f1018o;
        List<hj.f> list = cVar.j;
        HashMap map = new HashMap(list.size());
        TreeSet treeSet = new TreeSet();
        int i4 = 0;
        for (hj.f fVar : list) {
            hj.d dVar = fVar.f23491a;
            if (!dVar.f23477a.equals(hj.i.f23494d)) {
                Object objA = a(dVar);
                if (objA != null && dVar.f23481e) {
                    this.f1003m.getClass();
                    throw new m("Recursive key for mapping is detected but it is not configured to be allowed.", 1);
                }
                Integer num = (Integer) map.put(objA, Integer.valueOf(i4));
                if (num == null) {
                    continue;
                } else {
                    if (!this.j) {
                        throw new e("while constructing a mapping", cVar.f23478b, "found duplicate key " + objA, fVar.f23491a.f23478b, null);
                    }
                    if (this.f1001k) {
                        fj.a aVar = fj.a.WARNING;
                        if (((Logger) jVar.f30337b).isLoggable(aVar.f21786a)) {
                            ((Logger) jVar.f30337b).log(aVar.f21786a, String.format("duplicate keys found : %s", objA));
                        }
                    }
                    treeSet.add(num);
                }
            }
            i4++;
        }
        Iterator itDescendingIterator = treeSet.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            list.remove(((Integer) itDescendingIterator.next()).intValue());
        }
        if (cVar.f23476k) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            h(cVar, true, map2, arrayList);
            cVar.j = arrayList;
        }
    }

    public final void h(hj.c cVar, boolean z2, HashMap map, ArrayList arrayList) {
        List list = cVar.j;
        bj.a aVar = cVar.f23478b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hj.f fVar = (hj.f) it.next();
            hj.d dVar = fVar.f23491a;
            hj.d dVar2 = fVar.f23492b;
            if (dVar.f23477a.equals(hj.i.f23494d)) {
                it.remove();
                int iOrdinal = dVar2.a().ordinal();
                if (iOrdinal == 1) {
                    ArrayList arrayList2 = ((hj.h) dVar2).j;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        hj.d dVar3 = (hj.d) obj;
                        if (!(dVar3 instanceof hj.c)) {
                            throw new d("while constructing a mapping", aVar, "expected a mapping for merging, but found " + dVar3.a(), dVar3.f23478b, null);
                        }
                        h((hj.c) dVar3, false, map, arrayList);
                    }
                } else {
                    if (iOrdinal != 2) {
                        throw new d("while constructing a mapping", aVar, "expected a mapping or list of mappings for merging, but found " + dVar2.a(), dVar2.f23478b, null);
                    }
                    h((hj.c) dVar2, false, map, arrayList);
                }
            } else {
                Object objA = a(dVar);
                if (!map.containsKey(objA)) {
                    arrayList.add(fVar);
                    map.put(objA, Integer.valueOf(arrayList.size() - 1));
                } else if (z2) {
                    arrayList.set(((Integer) map.get(objA)).intValue(), fVar);
                }
            }
        }
    }
}
