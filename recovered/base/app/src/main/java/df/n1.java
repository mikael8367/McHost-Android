package df;

import android.content.Context;
import cf.n5;
import cf.xd;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerService;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n1 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20059a;

    public /* synthetic */ n1(int i4) {
        this.f20059a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:98:0x022b  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        String str;
        String str2;
        Object objI;
        String str3;
        Object objI2;
        String str4;
        Object objI3;
        String str5;
        Object objI4;
        switch (this.f20059a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return Boolean.valueOf(sg.k.e0(it, "Reloaded the whitelist", true));
            case 1:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return Boolean.valueOf(sg.k.e0(it2, "Whitelist is now turned on", true) || sg.k.e0(it2, "Whitelist is already turned on", true));
            case 2:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                return Boolean.valueOf(sg.k.e0(it3, "Whitelist is now turned off", true) || sg.k.e0(it3, "Whitelist is already turned off", true));
            case 3:
                File it4 = (File) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return Boolean.valueOf(it4.isFile());
            case 4:
                String absolutePath = ((File) obj).getAbsolutePath();
                kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            case 5:
                return Boolean.valueOf(f0.a((String) obj) != null);
            case 6:
                return Boolean.valueOf(f0.a((String) obj) != null);
            case 7:
                String str6 = (String) obj;
                return Boolean.valueOf(sg.k.e0(str6, "Automatic saving is now disabled", false) || sg.k.e0(str6, "Saving is already turned off", false));
            case 8:
                return Boolean.valueOf(f0.a((String) obj) != null);
            case 9:
                String absolutePath2 = ((File) obj).getAbsolutePath();
                kotlin.jvm.internal.m.e(absolutePath2, "getAbsolutePath(...)");
                return absolutePath2;
            case 10:
                List list = ServerService.f18777k0;
                kotlin.jvm.internal.m.f((qf.a) obj, "it");
                return vf.r.f34459a;
            case 11:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 12:
                xe.m mVar = (xe.m) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(mVar.f36010a.f36007b);
                sb2.append(' ');
                Integer num = mVar.f36012c;
                if (num != null) {
                    str = num.intValue() + " ms";
                    if (str == null) {
                        str = "unreachable";
                    }
                } else {
                    str = "unreachable";
                }
                sb2.append(str);
                return sb2.toString();
            case 13:
                Map.Entry it5 = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return ((String) it5.getKey()) + '=' + ((String) it5.getValue());
            case 14:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 15:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                a8.g gVar = ff.f.f21752a;
                ff.f.e(zBooleanValue, zBooleanValue);
                return vf.r.f34459a;
            case 16:
                String name = ((File) obj).getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                return Boolean.valueOf(sg.r.Y(name, ".mchost", false));
            case 17:
                File file = (File) obj;
                kotlin.jvm.internal.m.c(file);
                return new cf.i4(file, file.isDirectory(), file.length(), file.lastModified());
            case 18:
                cf.i4 it6 = (cf.i4) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return Boolean.valueOf(!it6.f3964b);
            case 19:
                cf.i4 it7 = (cf.i4) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                String name2 = it7.f3963a.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                String lowerCase = name2.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 20:
                gf.m it8 = (gf.m) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return gf.m.a(it8, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, true, false, null, null, null, null, null, xd.f5285c, 15990783);
            case 21:
                String it9 = (String) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return sg.k.T0(120, sg.r.U(it9, '\n', ' ')).concat("\n");
            case 22:
                y1.j clearAndSetSemantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return vf.r.f34459a;
            case 23:
                Long l10 = (Long) obj;
                l10.longValue();
                return l10;
            case 24:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_b6bd42e4e7);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "In progress";
                    }
                    break;
                } else {
                    str2 = "In progress";
                }
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36441b;
                qg.p pVar = y1.s.f36466a[0];
                tVar.a(semantics, str2);
                return vf.r.f34459a;
            case 25:
                y1.j semantics2 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics2, "$this$semantics");
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_d4b8ec0c9b);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str3 == null) {
                        str3 = "Loading results";
                    }
                    break;
                } else {
                    str3 = "Loading results";
                }
                qg.p[] pVarArr2 = y1.s.f36466a;
                y1.t tVar2 = y1.q.f36441b;
                qg.p pVar2 = y1.s.f36466a[0];
                tVar2.a(semantics2, str3);
                return vf.r.f34459a;
            case 26:
                r4.e0 navigate = (r4.e0) obj;
                kotlin.jvm.internal.m.f(navigate, "$this$navigate");
                r4.e0.a(navigate, kf.q0.f26040d.f26048a);
                navigate.f31319b = true;
                return vf.r.f34459a;
            case 27:
                r4.e0 navigate2 = (r4.e0) obj;
                kotlin.jvm.internal.m.f(navigate2, "$this$navigate");
                r4.e0.a(navigate2, kf.q0.f26040d.f26048a);
                navigate2.f31319b = true;
                return vf.r.f34459a;
            case 28:
                y1.j semantics3 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics3, "$this$semantics");
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.t_440d7d87c7);
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    str4 = (String) (objI3 instanceof vf.h ? null : objI3);
                    if (str4 == null) {
                        str4 = "Add Time";
                    }
                    break;
                } else {
                    str4 = "Add Time";
                }
                y1.s.d(semantics3, str4);
                return vf.r.f34459a;
            default:
                y1.j semantics4 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics4, "$this$semantics");
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.p109b_badge_open_shop);
                    } catch (Throwable th5) {
                        objI4 = n5.i(th5);
                    }
                    str5 = (String) (objI4 instanceof vf.h ? null : objI4);
                    if (str5 == null) {
                        str5 = "Free account. Open the Shop to see Premium";
                    }
                    break;
                } else {
                    str5 = "Free account. Open the Shop to see Premium";
                }
                y1.s.d(semantics4, str5);
                return vf.r.f34459a;
        }
    }
}
