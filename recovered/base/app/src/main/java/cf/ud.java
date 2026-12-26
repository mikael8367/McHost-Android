package cf;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f5020a = wf.a0.k0(new vf.g("c189d5a1105c780aae7b6d5b3db858bb3a6908d3a9d6d2a97968fc9a598c9982771f0b5946434b6dc46d0322764fa5d96c2b610a3c6ba5644a76536a13eb5b07", wf.l.W(new String[]{"cardinal-components-base", "cardinal-components-entity", "cardinal-components-block", "cardinal-components-item"})));

    public static boolean a(jb file, String id2) {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(id2, "id");
        String lowerCase = file.f4058c.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        Set set = (Set) f5020a.get(lowerCase);
        if (set == null) {
            set = wf.v.f35062a;
        }
        return set.contains(id2);
    }
}
