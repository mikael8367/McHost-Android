package r4;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f31367b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(t tVar, int i4) {
        super(0);
        this.f31366a = i4;
        this.f31367b = tVar;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, vf.d] */
    @Override // kg.a
    public final Object invoke() {
        List list;
        switch (this.f31366a) {
            case 0:
                vf.g gVar = (vf.g) this.f31367b.f31379h.getValue();
                return (gVar == null || (list = (List) gVar.f34445a) == null) ? new ArrayList() : list;
            case 1:
                String str = this.f31367b.f31372a;
                if (Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb2 = new StringBuilder();
                kotlin.jvm.internal.m.c(fragment);
                t.a(fragment, arrayList, sb2);
                String string = sb2.toString();
                kotlin.jvm.internal.m.e(string, "fragRegex.toString()");
                return new vf.g(arrayList, string);
            case 2:
                String str2 = (String) this.f31367b.j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                vf.g gVar2 = (vf.g) this.f31367b.f31379h.getValue();
                if (gVar2 != null) {
                    return (String) gVar2.f34446b;
                }
                return null;
            case 4:
                String str3 = this.f31367b.f31372a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                return null;
            case 6:
                String str4 = this.f31367b.f31374c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                t tVar = this.f31367b;
                String str5 = tVar.f31372a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) tVar.f31376e.getValue()).booleanValue()) {
                    Uri uri = Uri.parse(str5);
                    for (String paramName : uri.getQueryParameterNames()) {
                        StringBuilder sb3 = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(paramName);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(l.c.j("Query parameter ", paramName, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String queryParam = (String) wf.m.m0(queryParameters);
                        if (queryParam == null) {
                            tVar.f31378g = true;
                            queryParam = paramName;
                        }
                        Matcher matcher = t.f31371n.matcher(queryParam);
                        q qVar = new q();
                        int iEnd = 0;
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            kotlin.jvm.internal.m.d(strGroup, "null cannot be cast to non-null type kotlin.String");
                            qVar.f31365b.add(strGroup);
                            kotlin.jvm.internal.m.e(queryParam, "queryParam");
                            String strSubstring = queryParam.substring(iEnd, matcher.start());
                            kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb3.append(Pattern.quote(strSubstring));
                            sb3.append("(.+?)?");
                            iEnd = matcher.end();
                        }
                        if (iEnd < queryParam.length()) {
                            String strSubstring2 = queryParam.substring(iEnd);
                            kotlin.jvm.internal.m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                            sb3.append(Pattern.quote(strSubstring2));
                        }
                        String string2 = sb3.toString();
                        kotlin.jvm.internal.m.e(string2, "argRegex.toString()");
                        qVar.f31364a = sg.r.V(string2, ".*", "\\E.*\\Q");
                        kotlin.jvm.internal.m.e(paramName, "paramName");
                        linkedHashMap.put(paramName, qVar);
                    }
                }
                return linkedHashMap;
        }
    }
}
