package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.room.p0;
import cf.e1;
import cf.th;
import com.google.android.gms.internal.play_billing.i1;
import com.google.android.gms.internal.play_billing.j1;
import com.google.android.gms.internal.play_billing.x;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import d1.o0;
import d1.q;
import d1.u;
import h1.d;
import h1.f;
import h1.i0;
import h1.l0;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kb.a2;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.m;
import l.c;
import l0.g1;
import m0.a0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r4.e;
import r4.g;
import r4.k0;
import r4.y;
import s4.h;
import s4.i;
import sg.k;
import sg.r;
import t1.c1;
import t1.n0;
import wf.n;
import wf.t;
import x0.o;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f1a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f f2b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f3c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f f4d;

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final o b(o oVar, float f10) {
        return f10 == 1.0f ? oVar : androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, true, 126971);
    }

    public static void c(y yVar, String str, List list, t0.a aVar, int i4) {
        Object obj;
        String str2;
        String str3;
        if ((i4 & 2) != 0) {
            list = t.f35060a;
        }
        k0 k0Var = yVar.f31402f;
        k0Var.getClass();
        h hVar = new h((i) k0Var.b(g.e(i.class)), aVar);
        int i10 = 0;
        if (str == null) {
            hVar.f31393f = 0;
        } else {
            if (k.s0(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strConcat = "android-app://androidx.navigation/".concat(str);
            hVar.f31393f = strConcat.hashCode();
            hVar.a(new r4.t(strConcat));
        }
        ArrayList arrayList = hVar.f31390c;
        int size = arrayList.size();
        do {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            str2 = ((r4.t) obj).f31372a;
            str3 = hVar.C;
        } while (!str2.equals(str3 != null ? "android-app://androidx.navigation/".concat(str3) : ""));
        f0.a(arrayList).remove(obj);
        hVar.C = str;
        for (e eVar : list) {
            eVar.getClass();
            hVar.f31392e.put("serverId", eVar.f31317a);
        }
        yVar.f31404h.add(hVar);
    }

    public static String d(String name, List list) {
        m.f(name, "name");
        if (k.s0(name) || name.length() > 128) {
            return null;
        }
        String strF = a4.a.f(']', "[", name);
        List listJ0 = wf.m.J0(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ0) {
            if (k.e0((String) obj, strF, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Locale locale = Locale.ROOT;
            arrayList2.add(b.c(locale, "ROOT", (String) obj2, locale, "toLowerCase(...)"));
        }
        Pattern patternCompile = Pattern.compile("not found|missing|no .*detected|requires|could not find");
        m.e(patternCompile, "compile(...)");
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                String str = (String) obj3;
                if (k.e0(str, "economy", false) && patternCompile.matcher(str).find()) {
                    return "An economy provider is required; Vault alone is not enough.";
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj4 = arrayList2.get(i11);
                i11++;
                String str2 = (String) obj4;
                if (k.e0(str2, "dependency", false) || k.e0(str2, "dependenc", false)) {
                    if (patternCompile.matcher(str2).find()) {
                        return "A required dependency is missing. Check the server console.";
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size4 = arrayList2.size();
            int i12 = 0;
            while (i12 < size4) {
                Object obj5 = arrayList2.get(i12);
                i12++;
                String str3 = (String) obj5;
                if (k.e0(str3, "unsupportedclassversionerror", false) || k.e0(str3, "requires java", false)) {
                    return "This plugin needs a different Java version.";
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        int size5 = arrayList2.size();
        int i13 = 0;
        while (i13 < size5) {
            Object obj6 = arrayList2.get(i13);
            i13++;
            String str4 = (String) obj6;
            if (k.e0(str4, "unsatisfiedlinkerror", false)) {
                return "A native component could not load on this device.";
            }
            if (k.e0(str4, "native library", false) && k.e0(str4, "failed", false)) {
                return "A native component could not load on this device.";
            }
        }
        return null;
    }

    public static final f e() {
        f fVar = f2b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Extension", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.5f, 11.0f);
        gVar.f(19.0f);
        gVar.n(7.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.g(-4.0f);
        gVar.n(3.5f);
        gVar.d(13.0f, 2.12f, 11.88f, 1.0f, 10.5f, 1.0f);
        gVar.k(8.0f, 2.12f, 8.0f, 3.5f);
        gVar.n(5.0f);
        gVar.f(4.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
        gVar.o(3.8f);
        gVar.f(3.5f);
        gVar.e(1.49f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.7f, 1.21f, 2.7f, 2.7f);
        gVar.l(-1.21f, 2.7f, -2.7f, 2.7f);
        gVar.f(2.0f);
        gVar.n(20.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(3.8f);
        gVar.o(-1.5f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.49f, 1.21f, -2.7f, 2.7f, -2.7f);
        gVar.e(1.49f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.7f, 1.21f, 2.7f, 2.7f);
        gVar.n(22.0f);
        gVar.f(17.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.o(-4.0f);
        gVar.g(1.5f);
        gVar.e(1.38f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.5f, -1.12f, 2.5f, -2.5f);
        gVar.k(21.88f, 11.0f, 20.5f, 11.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        f fVarB = eVar.b();
        f2b = fVarB;
        return fVarB;
    }

    public static final int f(String str) {
        int iP0;
        char c10 = File.separatorChar;
        int iP1 = k.p0(str, c10, 0, 4);
        if (iP1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iP0 = k.p0(str, c10, 2, 4)) < 0) {
                return 1;
            }
            int iP2 = k.p0(str, c10, iP0 + 1, 4);
            return iP2 >= 0 ? iP2 + 1 : str.length();
        }
        if (iP1 > 0 && str.charAt(iP1 - 1) == ':') {
            return iP1 + 1;
        }
        if (iP1 == -1 && k.j0(str, ':')) {
            return str.length();
        }
        return 0;
    }

    public static final f g() {
        f fVar = f4d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        o0 o0Var = new o0(u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(15.5f, 14.0f);
        gVar.g(-0.79f);
        gVar.i(-0.28f, -0.27f);
        gVar.d(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        gVar.d(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        gVar.k(3.0f, 5.91f, 3.0f, 9.5f);
        gVar.k(5.91f, 16.0f, 9.5f, 16.0f);
        gVar.e(1.61f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.09f, -0.59f, 4.23f, -1.57f);
        gVar.i(0.27f, 0.28f);
        gVar.o(0.79f);
        gVar.i(5.0f, 4.99f);
        gVar.h(20.49f, 19.0f);
        gVar.i(-4.99f, -5.0f);
        gVar.c();
        gVar.j(9.5f, 14.0f);
        gVar.d(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        gVar.k(7.01f, 5.0f, 9.5f, 5.0f);
        gVar.k(14.0f, 7.01f, 14.0f, 9.5f);
        gVar.k(11.99f, 14.0f, 9.5f, 14.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        f fVarB = eVar.b();
        f4d = fVarB;
        return fVarB;
    }

    public static boolean h(String str, String id2) throws IOException {
        CharSequence charSequenceSubSequence;
        List listE;
        m.f(id2, "id");
        int length = str.length();
        if (1 <= length && length < 257 && b.f("[a-z0-9_-]{1,64}", "compile(...)", id2)) {
            String strI = i(str);
            String strI2 = i(id2);
            if (strI2.length() <= 0 || !r.Y(strI, strI2, false)) {
                int length2 = strI2.length() - 1;
                if (length2 < 0) {
                    charSequenceSubSequence = "";
                    break;
                }
                while (true) {
                    int i4 = length2 - 1;
                    if (!Character.isDigit(strI2.charAt(length2))) {
                        charSequenceSubSequence = strI2.subSequence(0, length2 + 1);
                        break;
                    }
                    if (i4 < 0) {
                        charSequenceSubSequence = "";
                        break;
                    }
                    length2 = i4;
                }
                String string = charSequenceSubSequence.toString();
                if (string.length() < 4 || string.length() >= strI2.length() || !r.Y(strI, string, false)) {
                    Pattern patternCompile = Pattern.compile("[-_]");
                    m.e(patternCompile, "compile(...)");
                    k.E0(0);
                    Matcher matcher = patternCompile.matcher(id2);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList.add(id2.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList.add(id2.subSequence(iEnd, id2.length()).toString());
                        listE = arrayList;
                    } else {
                        listE = th.E(id2.toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listE) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    if (arrayList2.size() >= 3) {
                        String strI3 = i(wf.m.s0(wf.m.h0(1, arrayList2), "-", null, null, null, 62));
                        if (strI3.length() < 8 || !r.Y(strI, strI3, false)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final String i(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbP = c.p(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbP.append(cCharAt);
            }
        }
        return sbP.toString();
    }

    /* JADX WARN: Code duplicated, block: B:136:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:140:0x03be  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:147:0x040e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0413  */
    /* JADX WARN: Code duplicated, block: B:154:0x042f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0431  */
    /* JADX WARN: Code duplicated, block: B:157:0x0439  */
    /* JADX WARN: Code duplicated, block: B:164:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0454  */
    /* JADX WARN: Code duplicated, block: B:167:0x045c  */
    /* JADX WARN: Code duplicated, block: B:170:0x046c  */
    /* JADX WARN: Code duplicated, block: B:171:0x046f  */
    /* JADX WARN: Code duplicated, block: B:65:0x019e  */
    public static final g1.b j(int i4, l0.o oVar) throws Throwable {
        boolean z2;
        g1.b bVar;
        Object obj;
        long jC;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        a8.g gVarA;
        int i16;
        Shader shader;
        q o0Var;
        q qVar;
        Shader shader2;
        q o0Var2;
        q qVar2;
        int i17;
        ColorStateList colorStateListA;
        oVar.W(473971343);
        g1 g1Var = n0.f32617b;
        Context context = (Context) oVar.l(g1Var);
        oVar.l(n0.f32616a);
        Resources resources = ((Context) oVar.l(g1Var)).getResources();
        oVar.W(-492369756);
        Object objM = oVar.M();
        Object obj2 = l0.k.f26310a;
        if (objM == obj2) {
            objM = new TypedValue();
            oVar.i0(objM);
        }
        oVar.s(false);
        TypedValue typedValue = (TypedValue) objM;
        int i18 = 1;
        resources.getValue(i4, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !k.i0(charSequence, ".xml")) {
            oVar.W(-738265172);
            Object objValueOf = Integer.valueOf(i4);
            Object theme = context.getTheme();
            oVar.W(1618982084);
            boolean zG = oVar.g(theme) | oVar.g(objValueOf) | oVar.g(charSequence);
            Object objM2 = oVar.M();
            if (zG || objM2 == obj2) {
                try {
                    Drawable drawable = resources.getDrawable(i4, null);
                    m.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    objM2 = new d1.f(((BitmapDrawable) drawable).getBitmap());
                    oVar.i0(objM2);
                } catch (Exception e10) {
                    throw new bb.m(21, "Error attempting to load resource: " + ((Object) charSequence), e10);
                }
            }
            z2 = false;
            oVar.s(false);
            d1.f fVar = (d1.f) objM2;
            g1.a aVar = new g1.a(fVar, m2.i.f28110b, e1.a(fVar.f19301a.getWidth(), fVar.f19301a.getHeight()));
            oVar.s(false);
            bVar = aVar;
        } else {
            oVar.W(-738265327);
            Resources.Theme theme2 = context.getTheme();
            int i19 = typedValue.changingConfigurations;
            oVar.W(21855625);
            x1.c cVar = (x1.c) oVar.l(n0.f32618c);
            x1.b bVar2 = new x1.b(theme2, i4);
            WeakReference weakReference = (WeakReference) cVar.f35311a.get(bVar2);
            x1.a aVar2 = weakReference != null ? (x1.a) weakReference.get() : null;
            if (aVar2 == null) {
                XmlResourceParser xml = resources.getXml(i4);
                int next = xml.next();
                while (next != 2 && next != 1) {
                    next = xml.next();
                }
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!m.a(xml.getName(), "vector")) {
                    throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                i1.a aVar3 = new i1.a(xml);
                TypedArray typedArrayE = w2.b.e(resources, theme2, attributeSetAsAttributeSet, i1.b.f23597a);
                aVar3.b(typedArrayE.getChangingConfigurations());
                boolean z8 = !w2.b.b(xml, "autoMirrored") ? false : typedArrayE.getBoolean(5, false);
                aVar3.b(typedArrayE.getChangingConfigurations());
                float fA = aVar3.a(typedArrayE, "viewportWidth", 7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                float fA2 = aVar3.a(typedArrayE, "viewportHeight", 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (fA <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                }
                if (fA2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                }
                float dimension = typedArrayE.getDimension(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                aVar3.b(typedArrayE.getChangingConfigurations());
                float dimension2 = typedArrayE.getDimension(2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                aVar3.b(typedArrayE.getChangingConfigurations());
                if (typedArrayE.hasValue(1)) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayE.getValue(1, typedValue2);
                    if (typedValue2.type == 2) {
                        jC = u.f19349g;
                    } else {
                        if (w2.b.b(xml, "tint")) {
                            TypedValue typedValue3 = new TypedValue();
                            typedArrayE.getValue(1, typedValue3);
                            int i20 = typedValue3.type;
                            if (i20 == 2) {
                                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                            }
                            if (i20 < 28 || i20 > 31) {
                                Resources resources2 = typedArrayE.getResources();
                                int resourceId = typedArrayE.getResourceId(1, 0);
                                ThreadLocal threadLocal = w2.c.f34499a;
                                try {
                                    colorStateListA = w2.c.a(resources2, resources2.getXml(resourceId), theme2);
                                } catch (Exception e11) {
                                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e11);
                                    colorStateListA = null;
                                }
                            } else {
                                colorStateListA = ColorStateList.valueOf(typedValue3.data);
                            }
                        } else {
                            colorStateListA = null;
                        }
                        aVar3.b(typedArrayE.getChangingConfigurations());
                        jC = colorStateListA != null ? h0.c(colorStateListA.getDefaultColor()) : u.f19349g;
                    }
                } else {
                    jC = u.f19349g;
                }
                long j = jC;
                int i21 = typedArrayE.getInt(6, -1);
                aVar3.b(typedArrayE.getChangingConfigurations());
                if (i21 == -1) {
                    i10 = 5;
                } else if (i21 == 3) {
                    i10 = 3;
                } else if (i21 == 5) {
                    i10 = 5;
                } else if (i21 != 9) {
                    switch (i21) {
                        case 14:
                            i10 = 13;
                            break;
                        case 15:
                            i10 = 14;
                            break;
                        case 16:
                            i10 = 12;
                            break;
                        default:
                            i10 = 5;
                            break;
                    }
                } else {
                    i10 = 9;
                }
                float f10 = dimension / resources.getDisplayMetrics().density;
                float f11 = dimension2 / resources.getDisplayMetrics().density;
                typedArrayE.recycle();
                h1.e eVar = new h1.e(null, f10, f11, fA, fA2, j, i10, z8, 1);
                int i22 = 0;
                for (int i23 = 3; xml.getEventType() != i18 && (xml.getDepth() >= i18 || xml.getEventType() != i23); i23 = 3) {
                    XmlPullParser xmlPullParser = aVar3.f23595a;
                    int eventType = xmlPullParser.getEventType();
                    int i24 = i18;
                    ArrayList arrayList = eVar.f22952i;
                    h1.e eVar2 = eVar;
                    XmlResourceParser xmlResourceParser = xml;
                    if (eventType != 2) {
                        if (eventType != i23) {
                            obj2 = obj2;
                            i11 = i22;
                            i12 = i24;
                        } else {
                            if ("group".equals(xmlPullParser.getName())) {
                                int i25 = i22 + 1;
                                int i26 = 0;
                                while (i26 < i25) {
                                    eVar2.c();
                                    d dVar = (d) arrayList.remove(arrayList.size() - 1);
                                    ((d) c.d(i24, arrayList)).j.add(new h1.h0(dVar.f22934a, dVar.f22935b, dVar.f22936c, dVar.f22937d, dVar.f22938e, dVar.f22939f, dVar.f22940g, dVar.f22941h, dVar.f22942i, dVar.j));
                                    i26++;
                                    i24 = 1;
                                }
                                i12 = 1;
                                i22 = 0;
                            }
                            i11 = i22;
                            i12 = 1;
                        }
                        i22 = i11;
                    } else {
                        String name = xmlPullParser.getName();
                        if (name != null) {
                            int iHashCode = name.hashCode();
                            if (iHashCode != -1649314686) {
                                i11 = i22;
                                if (iHashCode != 3433509) {
                                    if (iHashCode == 98629247 && name.equals("group")) {
                                        TypedArray typedArrayE2 = w2.b.e(resources, theme2, attributeSetAsAttributeSet, i1.b.f23598b);
                                        aVar3.b(typedArrayE2.getChangingConfigurations());
                                        float fA3 = aVar3.a(typedArrayE2, "rotation", 5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        float f12 = typedArrayE2.getFloat(1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        aVar3.b(typedArrayE2.getChangingConfigurations());
                                        float f13 = typedArrayE2.getFloat(2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        aVar3.b(typedArrayE2.getChangingConfigurations());
                                        float fA4 = aVar3.a(typedArrayE2, "scaleX", 3, 1.0f);
                                        float fA5 = aVar3.a(typedArrayE2, "scaleY", 4, 1.0f);
                                        float fA6 = aVar3.a(typedArrayE2, "translateX", 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        float fA7 = aVar3.a(typedArrayE2, "translateY", 7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        String string = typedArrayE2.getString(0);
                                        aVar3.b(typedArrayE2.getChangingConfigurations());
                                        String str = string == null ? "" : string;
                                        typedArrayE2.recycle();
                                        int i27 = i0.f23008a;
                                        eVar2.c();
                                        arrayList.add(new d(str, fA3, f12, f13, fA4, fA5, fA6, fA7, t.f35060a, 512));
                                        i22 = i11;
                                        i12 = 1;
                                    }
                                } else if (name.equals("path")) {
                                    TypedArray typedArrayE3 = w2.b.e(resources, theme2, attributeSetAsAttributeSet, i1.b.f23599c);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                        throw new IllegalArgumentException("No path data available");
                                    }
                                    String string2 = typedArrayE3.getString(0);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    String str2 = string2 == null ? "" : string2;
                                    String string3 = typedArrayE3.getString(2);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    List listA = i0.a(string3);
                                    a8.g gVarA2 = w2.b.a(typedArrayE3, xmlPullParser, theme2, "fillColor", 1);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    float fA8 = aVar3.a(typedArrayE3, "fillAlpha", 12, 1.0f);
                                    int i28 = !w2.b.b(xmlPullParser, "strokeLineCap") ? -1 : typedArrayE3.getInt(8, -1);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    if (i28 != 0) {
                                        if (i28 == 1) {
                                            i13 = 1;
                                        } else if (i28 == 2) {
                                            i13 = 2;
                                        }
                                        if (w2.b.b(xmlPullParser, "strokeLineJoin")) {
                                            i14 = typedArrayE3.getInt(9, -1);
                                        } else {
                                            i14 = -1;
                                        }
                                        aVar3.b(typedArrayE3.getChangingConfigurations());
                                        if (i14 != 0) {
                                            i15 = 0;
                                        } else if (i14 != 1) {
                                            i15 = 2;
                                        } else {
                                            i15 = 1;
                                        }
                                        float fA9 = aVar3.a(typedArrayE3, "strokeMiterLimit", 10, 1.0f);
                                        gVarA = w2.b.a(typedArrayE3, xmlPullParser, theme2, "strokeColor", 3);
                                        aVar3.b(typedArrayE3.getChangingConfigurations());
                                        obj2 = obj2;
                                        float fA10 = aVar3.a(typedArrayE3, "strokeAlpha", 11, 1.0f);
                                        float fA11 = aVar3.a(typedArrayE3, "strokeWidth", 4, 1.0f);
                                        float fA12 = aVar3.a(typedArrayE3, "trimPathEnd", 6, 1.0f);
                                        float fA13 = aVar3.a(typedArrayE3, "trimPathOffset", 7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        float fA14 = aVar3.a(typedArrayE3, "trimPathStart", 5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                        if (w2.b.b(xmlPullParser, "fillType")) {
                                            i16 = typedArrayE3.getInt(13, 0);
                                        } else {
                                            i16 = 0;
                                        }
                                        aVar3.b(typedArrayE3.getChangingConfigurations());
                                        typedArrayE3.recycle();
                                        shader = (Shader) gVarA2.f296c;
                                        if (shader != null && gVarA2.f295b == 0) {
                                            qVar = null;
                                        } else {
                                            if (shader != null) {
                                                o0Var = new d1.r(shader);
                                            } else {
                                                o0Var = new o0(h0.c(gVarA2.f295b));
                                            }
                                            qVar = o0Var;
                                        }
                                        shader2 = (Shader) gVarA.f296c;
                                        if (shader2 != null && gVarA.f295b == 0) {
                                            qVar2 = null;
                                        } else {
                                            if (shader2 != null) {
                                                o0Var2 = new d1.r(shader2);
                                            } else {
                                                o0Var2 = new o0(h0.c(gVarA.f295b));
                                            }
                                            qVar2 = o0Var2;
                                        }
                                        if (i16 == 0) {
                                            i17 = 0;
                                        } else {
                                            i17 = 1;
                                        }
                                        eVar2.c();
                                        ((d) arrayList.get(arrayList.size() - 1)).j.add(new l0(str2, listA, i17, qVar, fA8, qVar2, fA10, fA11, i13, i15, fA9, fA14, fA12, fA13));
                                        i22 = i11;
                                        i12 = 1;
                                    }
                                    i13 = 0;
                                    if (w2.b.b(xmlPullParser, "strokeLineJoin")) {
                                        i14 = -1;
                                    } else {
                                        i14 = typedArrayE3.getInt(9, -1);
                                    }
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    if (i14 != 0) {
                                        i15 = 0;
                                    } else if (i14 != 1) {
                                        i15 = 2;
                                    } else {
                                        i15 = 1;
                                    }
                                    float fA15 = aVar3.a(typedArrayE3, "strokeMiterLimit", 10, 1.0f);
                                    gVarA = w2.b.a(typedArrayE3, xmlPullParser, theme2, "strokeColor", 3);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    obj2 = obj2;
                                    float fA16 = aVar3.a(typedArrayE3, "strokeAlpha", 11, 1.0f);
                                    float fA17 = aVar3.a(typedArrayE3, "strokeWidth", 4, 1.0f);
                                    float fA18 = aVar3.a(typedArrayE3, "trimPathEnd", 6, 1.0f);
                                    float fA19 = aVar3.a(typedArrayE3, "trimPathOffset", 7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                    float fA110 = aVar3.a(typedArrayE3, "trimPathStart", 5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                    if (w2.b.b(xmlPullParser, "fillType")) {
                                        i16 = 0;
                                    } else {
                                        i16 = typedArrayE3.getInt(13, 0);
                                    }
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    typedArrayE3.recycle();
                                    shader = (Shader) gVarA2.f296c;
                                    if (shader != null) {
                                        if (shader != null) {
                                            o0Var = new d1.r(shader);
                                        } else {
                                            o0Var = new o0(h0.c(gVarA2.f295b));
                                        }
                                        qVar = o0Var;
                                    } else {
                                        qVar = null;
                                    }
                                    shader2 = (Shader) gVarA.f296c;
                                    if (shader2 != null) {
                                        if (shader2 != null) {
                                            o0Var2 = new d1.r(shader2);
                                        } else {
                                            o0Var2 = new o0(h0.c(gVarA.f295b));
                                        }
                                        qVar2 = o0Var2;
                                    } else {
                                        qVar2 = null;
                                    }
                                    if (i16 == 0) {
                                        i17 = 0;
                                    } else {
                                        i17 = 1;
                                    }
                                    eVar2.c();
                                    ((d) arrayList.get(arrayList.size() - 1)).j.add(new l0(str2, listA, i17, qVar, fA8, qVar2, fA16, fA17, i13, i15, fA15, fA110, fA18, fA19));
                                    i22 = i11;
                                    i12 = 1;
                                }
                            } else {
                                obj2 = obj2;
                                i11 = i22;
                                if (name.equals("clip-path")) {
                                    TypedArray typedArrayE4 = w2.b.e(resources, theme2, attributeSetAsAttributeSet, i1.b.f23600d);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    String string4 = typedArrayE4.getString(0);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    String str3 = string4 == null ? "" : string4;
                                    i12 = 1;
                                    String string5 = typedArrayE4.getString(1);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    List listA2 = i0.a(string5);
                                    typedArrayE4.recycle();
                                    eVar2.c();
                                    arrayList.add(new d(str3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, listA2, 512));
                                    i22 = i11 + 1;
                                } else {
                                    i12 = 1;
                                    i22 = i11;
                                }
                            }
                        } else {
                            i11 = i22;
                        }
                        i12 = 1;
                        i22 = i11;
                    }
                    xmlResourceParser.next();
                    i18 = i12;
                    obj2 = obj2;
                    eVar = eVar2;
                    xml = xmlResourceParser;
                }
                obj = obj2;
                aVar2 = new x1.a(eVar.b(), i19);
                cVar.f35311a.put(bVar2, new WeakReference(aVar2));
            } else {
                obj = obj2;
            }
            f fVar2 = aVar2.f35307a;
            oVar.s(false);
            oVar.W(1413834416);
            m2.b bVar3 = (m2.b) oVar.l(c1.f32534e);
            Object objValueOf2 = Integer.valueOf(fVar2.j);
            oVar.W(511388516);
            boolean zG2 = oVar.g(objValueOf2) | oVar.g(bVar3);
            Object objM3 = oVar.M();
            if (zG2 || objM3 == obj) {
                h1.c cVar2 = new h1.c();
                h1.b.a(cVar2, fVar2.f22963f);
                long jA = a2.a(bVar3.W(fVar2.f22959b), bVar3.W(fVar2.f22960c));
                float fD = fVar2.f22961d;
                float fB = fVar2.f22962e;
                if (Float.isNaN(fD)) {
                    fD = c1.f.d(jA);
                }
                if (Float.isNaN(fB)) {
                    fB = c1.f.b(jA);
                }
                long jA2 = a2.a(fD, fB);
                h1.k0 k0Var = new h1.k0(cVar2);
                String str4 = fVar2.f22958a;
                long j10 = fVar2.f22964g;
                int i29 = fVar2.f22965h;
                d1.m mVar = j10 != u.f19349g ? new d1.m(j10, i29, Build.VERSION.SDK_INT >= 29 ? d1.o.f19336a.a(j10, i29) : new PorterDuffColorFilter(h0.u(j10), h0.w(i29))) : null;
                boolean z10 = fVar2.f22966i;
                k0Var.f23017f.setValue(new c1.f(jA));
                k0Var.C.setValue(Boolean.valueOf(z10));
                h1.f0 f0Var = k0Var.D;
                f0Var.f22972g.setValue(mVar);
                f0Var.f22974i.setValue(new c1.f(jA2));
                f0Var.f22968c = str4;
                oVar.i0(k0Var);
                objM3 = k0Var;
            }
            z2 = false;
            oVar.s(false);
            bVar = (h1.k0) objM3;
            oVar.s(false);
            oVar.s(false);
        }
        oVar.s(z2);
        return bVar;
    }

    public static final void k(a0 a0Var, int i4, int i10) {
        int i11 = 1 << i4;
        int i12 = a0Var.f28038g;
        if ((i12 & i11) == 0) {
            a0Var.f28038g = i11 | i12;
            a0Var.f28034c[(a0Var.f28035d - a0Var.f().f28068a) + i4] = i10;
        } else {
            throw new IllegalStateException(("Already pushed argument " + a0Var.f().b(i4)).toString());
        }
    }

    public static final void l(a0 a0Var, int i4, Object obj) {
        int i10 = 1 << i4;
        int i11 = a0Var.f28039h;
        if ((i11 & i10) == 0) {
            a0Var.f28039h = i10 | i11;
            a0Var.f28036e[(a0Var.f28037f - a0Var.f().f28069b) + i4] = obj;
        } else {
            throw new IllegalStateException(("Already pushed argument " + a0Var.f().c(i4)).toString());
        }
    }

    public static final hg.c m(File file) {
        List list;
        m.f(file, "<this>");
        String path = file.getPath();
        m.c(path);
        int iF = f(path);
        String strSubstring = path.substring(0, iF);
        m.e(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iF);
        m.e(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            list = t.f35060a;
        } else {
            List listG0 = k.G0(strSubstring2, new char[]{File.separatorChar}, 6);
            ArrayList arrayList = new ArrayList(n.T(listG0, 10));
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new hg.c(new File(strSubstring), list);
    }

    public static j1 n(Context context, String str, String str2) {
        String strValueOf;
        i1 i1VarQ = j1.q();
        i1VarQ.d();
        j1.u((j1) i1VarQ.f17894b, str);
        i1VarQ.d();
        j1.v((j1) i1VarQ.f17894b);
        String packageName = context.getPackageName();
        i1VarQ.d();
        j1.s((j1) i1VarQ.f17894b, packageName);
        i1VarQ.d();
        j1.t((j1) i1VarQ.f17894b, str2);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            x.h("DelegationApiParamsBuilder", "No version code is found!");
            strValueOf = null;
        }
        if (strValueOf != null) {
            i1VarQ.d();
            j1.r((j1) i1VarQ.f17894b, strValueOf);
        }
        return (j1) i1VarQ.b();
    }

    public static void o(int i4, int i10) {
        String strQ;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strQ = p0.q("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(s.f0.m(i10, "negative size: ", new StringBuilder(String.valueOf(i10).length() + 15)));
                }
                strQ = p0.q("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strQ);
        }
    }

    public static void p(int i4, int i10, int i11) {
        String strQ;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strQ = q(i4, i11, "start index");
            } else {
                strQ = (i10 < 0 || i10 > i11) ? q(i10, i11, "end index") : p0.q("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strQ);
        }
    }

    public static String q(int i4, int i10, String str) {
        if (i4 < 0) {
            return p0.q("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return p0.q("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(s.f0.m(i10, "negative size: ", new StringBuilder(String.valueOf(i10).length() + 15)));
    }
}
