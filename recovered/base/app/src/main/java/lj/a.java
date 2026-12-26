package lj;

import hj.e;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f27850b = Pattern.compile("^(?:yes|Yes|YES|no|No|NO|true|True|TRUE|false|False|FALSE|on|On|ON|off|Off|OFF)$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f27851c = Pattern.compile("^([-+]?(?:[0-9][0-9_]*)\\.[0-9_]*(?:[eE][-+]?[0-9]+)?|[-+]?(?:[0-9][0-9_]*)(?:[eE][-+]?[0-9]+)|[-+]?\\.[0-9_]+(?:[eE][-+]?[0-9]+)?|[-+]?[0-9][0-9_]*(?::[0-5]?[0-9])+\\.[0-9_]*|[-+]?\\.(?:inf|Inf|INF)|\\.(?:nan|NaN|NAN))$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f27852d = Pattern.compile("^(?:[-+]?0b_*[0-1][0-1_]*|[-+]?0_*[0-7][0-7_]*|[-+]?(?:0|[1-9][0-9_]*)|[-+]?0x_*[0-9a-fA-F][0-9a-fA-F_]*|[-+]?[1-9][0-9_]*(?::[0-5]?[0-9])+)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f27853e = Pattern.compile("^(?:<<)$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f27854f = Pattern.compile("^(?:~|null|Null|NULL| )$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f27855g = Pattern.compile("^$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f27856h = Pattern.compile("^(?:[0-9][0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9]|[0-9][0-9][0-9][0-9]-[0-9][0-9]?-[0-9][0-9]?(?:[Tt]|[ \t]+)[0-9][0-9]?:[0-9][0-9]:[0-9][0-9](?:\\.[0-9]*)?(?:[ \t]*(?:Z|[-+][0-9][0-9]?(?::[0-9][0-9])?))?)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f27857i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f27858a;

    static {
        Pattern.compile("^(?:=)$");
        f27857i = Pattern.compile("^(?:!|&|\\*)$");
    }

    public final void a(i iVar, Pattern pattern, String str, int i4) {
        HashMap map = this.f27858a;
        if (pattern == null) {
            throw new IllegalStateException("No pattern provided for Tag=" + iVar);
        }
        if (str == null) {
            List arrayList = (List) map.get(null);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(null, arrayList);
            }
            arrayList.add(new b(iVar, pattern, i4));
            return;
        }
        for (char c10 : str.toCharArray()) {
            Character chValueOf = Character.valueOf(c10);
            if (c10 == 0) {
                chValueOf = null;
            }
            List arrayList2 = (List) map.get(chValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(chValueOf, arrayList2);
            }
            arrayList2.add(new b(iVar, pattern, i4));
        }
    }

    public final i b(e eVar, String str, boolean z2) {
        HashMap map = this.f27858a;
        if (eVar == e.f23486a && z2) {
            List<b> list = str.isEmpty() ? (List) map.get((char) 0) : (List) map.get(Character.valueOf(str.charAt(0)));
            if (list != null) {
                for (b bVar : list) {
                    i iVar = bVar.f27859a;
                    Pattern pattern = bVar.f27860b;
                    if (str.length() <= bVar.f27861c && pattern.matcher(str).matches()) {
                        return iVar;
                    }
                }
            }
            if (map.containsKey(null)) {
                for (b bVar2 : (List) map.get(null)) {
                    i iVar2 = bVar2.f27859a;
                    Pattern pattern2 = bVar2.f27860b;
                    if (str.length() <= bVar2.f27861c && pattern2.matcher(str).matches()) {
                        return iVar2;
                    }
                }
            }
        }
        int iOrdinal = eVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? i.f23505p : i.f23504o;
        }
        return i.f23503n;
    }
}
