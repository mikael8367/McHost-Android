package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f4209a = th.F("fabric", "forge", "neoforge", "quilt");

    public static String a(d0 sort, u8 u8Var, String text) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        kotlin.jvm.internal.m.f(sort, "sort");
        kotlin.jvm.internal.m.f(text, "text");
        int iOrdinal = sort.ordinal();
        if (iOrdinal == 0) {
            if (sg.k.s0(text) || u8Var == u8.f4991a) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.fl_popular);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    String str = (String) (objI instanceof vf.h ? null : objI);
                    if (str != null) {
                        return str;
                    }
                }
                return "Popularity";
            }
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.rz_relevance);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 != null) {
                    return str2;
                }
            }
            return "Most relevant";
        }
        if (iOrdinal == 1) {
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI3 = context3.getString(R.string.fl_downloads);
                } catch (Throwable th4) {
                    objI3 = n5.i(th4);
                }
                String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                if (str3 != null) {
                    return str3;
                }
            }
            return "Downloads";
        }
        if (iOrdinal == 2) {
            Context context4 = qf.c.f30553c;
            if (context4 != null) {
                try {
                    objI4 = context4.getString(R.string.rz_newest);
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                if (str4 != null) {
                    return str4;
                }
            }
            return "Newest";
        }
        if (iOrdinal != 3) {
            throw new bb.m(false);
        }
        Context context5 = qf.c.f30553c;
        if (context5 != null) {
            try {
                objI5 = context5.getString(R.string.rz_updated);
            } catch (Throwable th6) {
                objI5 = n5.i(th6);
            }
            String str5 = (String) (objI5 instanceof vf.h ? null : objI5);
            if (str5 != null) {
                return str5;
            }
        }
        return "Recently updated";
    }

    public static String b(u8 u8Var) {
        Object objI;
        Object objI2;
        Object objI3;
        int i4 = u8Var == null ? -1 : k6.f4126a[u8Var.ordinal()];
        if (i4 == 1) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.cf_source);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str = (String) (objI instanceof vf.h ? null : objI);
                if (str != null) {
                    return str;
                }
            }
            return "CurseForge";
        }
        if (i4 != 2) {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI3 = context2.getString(R.string.t_6a72085653);
                } catch (Throwable th3) {
                    objI3 = n5.i(th3);
                }
                String str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                if (str2 != null) {
                    return str2;
                }
            }
            return "All";
        }
        Context context3 = qf.c.f30553c;
        if (context3 != null) {
            try {
                objI2 = context3.getString(R.string.fl_verified);
            } catch (Throwable th4) {
                objI2 = n5.i(th4);
            }
            String str3 = (String) (objI2 instanceof vf.h ? null : objI2);
            if (str3 != null) {
                return str3;
            }
        }
        return "Verified by McHost";
    }

    public static String c(String loader) {
        kotlin.jvm.internal.m.f(loader, "loader");
        if (loader.equals("neoforge")) {
            return "NeoForge";
        }
        if (loader.length() <= 0) {
            return loader;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(loader.charAt(0));
        kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        sb2.append((Object) upperCase);
        String strSubstring = loader.substring(1);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static List d(Collection versions) {
        kotlin.jvm.internal.m.f(versions, "versions");
        ArrayList arrayList = new ArrayList();
        for (Object obj : versions) {
            String str = (String) obj;
            if (x8.b.g("[0-9]+(\\.[0-9]+){1,2}", "compile(...)", str, "input", str)) {
                arrayList.add(obj);
            }
        }
        return wf.m.H0(wf.m.f0(arrayList), new j6(new bf.b(4), 0));
    }
}
