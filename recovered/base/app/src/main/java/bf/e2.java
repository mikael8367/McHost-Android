package bf;

import android.net.Uri;
import cf.n5;
import cf.th;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg.h1 f2422a = xg.k.c(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xg.h1 f2423b = xg.k.c(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xg.h1 f2424c = xg.k.c(null);

    public static xg.h1 a() {
        return f2422a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    public static String b(String raw) {
        Object objI;
        String rawQuery;
        String strA;
        vf.g gVar;
        Object objI2;
        kotlin.jvm.internal.m.f(raw, "raw");
        if (raw.length() > 300) {
            return null;
        }
        if (!sg.k.e0(raw, "://", false)) {
            String string = sg.k.V0(raw).toString();
            if (x8.b.g("[A-Za-z0-9_ -]{10,128}", "compile(...)", string, "input", string)) {
                return string;
            }
            return null;
        }
        sg.i iVar = h.f2464a;
        try {
            objI = new URI(sg.k.V0(raw).toString());
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        URI uri = (URI) objI;
        if (uri != null && kotlin.jvm.internal.m.a(uri.getScheme(), HttpRequest.DEFAULT_SCHEME) && kotlin.jvm.internal.m.a(uri.getHost(), "play.google.com") && th.F(-1, 443).contains(Integer.valueOf(uri.getPort())) && (rawQuery = uri.getRawQuery()) != null) {
            List listG0 = sg.k.G0(rawQuery, new char[]{'&'}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                List listG1 = sg.k.G0((String) it.next(), new char[]{'='}, 2);
                if (listG1.size() != 2) {
                    listG1 = null;
                }
                if (listG1 != null) {
                    Object obj = listG1.get(0);
                    sg.i iVar2 = h.f2464a;
                    try {
                        objI2 = URLDecoder.decode((String) listG1.get(1), "UTF-8");
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    gVar = new vf.g(obj, (String) objI2);
                } else {
                    gVar = null;
                }
                if (gVar != null) {
                    arrayList.add(gVar);
                }
            }
            Map mapX0 = wf.z.x0(arrayList);
            if (kotlin.jvm.internal.m.a(mapX0.get("id"), "com.fatfrog.mchost")) {
                strA = h.a((String) mapX0.get("referrer"));
            } else {
                strA = null;
            }
        } else {
            strA = null;
        }
        if (strA != null) {
            return strA;
        }
        Uri uri2 = Uri.parse(raw);
        if (!kotlin.jvm.internal.m.a(uri2.getScheme(), HttpRequest.DEFAULT_SCHEME) || !kotlin.jvm.internal.m.a(uri2.getHost(), "mchostapp.com") || !th.F(-1, 443).contains(Integer.valueOf(uri2.getPort())) || uri2.getUserInfo() != null || uri2.getQuery() != null || uri2.getFragment() != null) {
            return null;
        }
        List<String> pathSegments = uri2.getPathSegments();
        kotlin.jvm.internal.m.c(pathSegments);
        String str = (String) wf.m.n0(1, pathSegments);
        if (str != null && pathSegments.size() == 2 && kotlin.jvm.internal.m.a(pathSegments.get(0), ServiceProvider.NAMED_REMOTE) && x8.b.f("[A-Za-z0-9_-]{43}", "compile(...)", str)) {
            return str;
        }
        return null;
    }
}
