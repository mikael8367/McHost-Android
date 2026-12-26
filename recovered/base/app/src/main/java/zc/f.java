package zc;

import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f37181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37182f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f37183a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f37184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f37185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f37186d;

    static {
        Charset.forName("UTF-8");
        f37181e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f37182f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public f(Executor executor, b bVar, b bVar2) {
        this.f37184b = executor;
        this.f37185c = bVar;
        this.f37186d = bVar2;
    }

    public static HashSet a(b bVar) {
        HashSet hashSet = new HashSet();
        c cVarC = bVar.c();
        if (cVarC != null) {
            Iterator<String> itKeys = cVarC.f37163b.keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }
}
