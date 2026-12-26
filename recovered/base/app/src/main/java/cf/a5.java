package cf;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f3205e;

    public static final androidx.lifecycle.z0 A(Class cls, androidx.lifecycle.h1 h1Var, String str, androidx.lifecycle.c1 c1Var, l4.c extras, l0.o oVar) {
        androidx.lifecycle.f1 f1Var;
        oVar.W(-1566358618);
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(cls);
        kotlin.jvm.internal.m.f(extras, "extras");
        if (c1Var != null) {
            androidx.lifecycle.g1 store = h1Var.getViewModelStore();
            kotlin.jvm.internal.m.f(store, "store");
            f1Var = new androidx.lifecycle.f1(store, c1Var, extras);
        } else {
            boolean z2 = h1Var instanceof androidx.lifecycle.j;
            if (z2) {
                androidx.lifecycle.g1 store2 = h1Var.getViewModelStore();
                androidx.lifecycle.c1 factory = ((androidx.lifecycle.j) h1Var).getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.m.f(store2, "store");
                kotlin.jvm.internal.m.f(factory, "factory");
                f1Var = new androidx.lifecycle.f1(store2, factory, extras);
            } else {
                androidx.lifecycle.c1 factory2 = z2 ? ((androidx.lifecycle.j) h1Var).getDefaultViewModelProviderFactory() : n4.b.f28388a;
                l4.c extras2 = z2 ? ((androidx.lifecycle.j) h1Var).getDefaultViewModelCreationExtras() : l4.a.f26537b;
                kotlin.jvm.internal.m.f(factory2, "factory");
                kotlin.jvm.internal.m.f(extras2, "extras");
                f1Var = new androidx.lifecycle.f1(h1Var.getViewModelStore(), factory2, extras2);
            }
        }
        androidx.lifecycle.z0 z0VarP = str != null ? f1Var.f1453a.p(fVarA, str) : f1Var.a(fVarA);
        oVar.s(false);
        return z0VarP;
    }

    public static final void a(int i4, int i10, kg.a aVar, l0.o oVar, boolean z2) {
        int i11;
        oVar.X(-361453782);
        int i12 = i10 & 1;
        int i13 = 4;
        if (i12 != 0) {
            i11 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i11 = (oVar.h(z2) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if (((i11 | (oVar.g(aVar) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            int i14 = 1;
            if (i12 != 0) {
                z2 = true;
            }
            l0.t0 t0VarR = l0.p.R(aVar, oVar);
            oVar.W(-971159753);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new e.e(t0VarR, z2);
                oVar.i0(objM);
            }
            e.e eVar = (e.e) objM;
            oVar.s(false);
            oVar.W(-971159481);
            boolean zG = oVar.g(eVar) | oVar.h(z2);
            Object objM2 = oVar.M();
            if (zG || objM2 == o0Var) {
                objM2 = new b0.c(i14, eVar, z2);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.j((kg.a) objM2, oVar);
            l0.e0 e0Var = e.g.f20357a;
            oVar.W(-2068013981);
            d.c0 c0Var = (d.c0) oVar.l(e.g.f20357a);
            oVar.W(1680121597);
            if (c0Var == null) {
                View view = (View) oVar.l(t1.n0.f32621f);
                kotlin.jvm.internal.m.f(view, "<this>");
                c0Var = (d.c0) rg.l.D(rg.l.H(rg.l.E(d.d0.f18916b, view), d.d0.f18917c));
            }
            oVar.s(false);
            if (c0Var == null) {
                Object baseContext = (Context) oVar.l(t1.n0.f32617b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof d.c0) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                c0Var = (d.c0) baseContext;
            }
            oVar.s(false);
            if (c0Var == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            d.a0 onBackPressedDispatcher = c0Var.getOnBackPressedDispatcher();
            androidx.lifecycle.v vVar = (androidx.lifecycle.v) oVar.l(t1.n0.f32619d);
            oVar.W(-971159120);
            boolean zG2 = oVar.g(onBackPressedDispatcher) | oVar.g(vVar) | oVar.g(eVar);
            Object objM3 = oVar.M();
            if (zG2 || objM3 == o0Var) {
                objM3 = new b1.e(i13, onBackPressedDispatcher, vVar, eVar);
                oVar.i0(objM3);
            }
            oVar.s(false);
            l0.p.d(vVar, onBackPressedDispatcher, (kg.c) objM3, oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e.d(i4, i10, aVar, z2);
        }
    }

    public static final sg.g b(Matcher matcher, int i4, CharSequence charSequence) {
        if (matcher.find(i4)) {
            return new sg.g(matcher, charSequence);
        }
        return null;
    }

    public static final Object[] c(Object[] objArr, int i4, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        wf.l.A(0, i4, 6, objArr, objArr2);
        wf.l.y(i4 + 2, i4, objArr.length, objArr, objArr2);
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] d(Object[] objArr, int i4) {
        Object[] objArr2 = new Object[objArr.length - 2];
        wf.l.A(0, i4, 6, objArr, objArr2);
        wf.l.y(i4, i4 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] e(Object[] objArr, int i4) {
        Object[] objArr2 = new Object[objArr.length - 1];
        wf.l.A(0, i4, 6, objArr, objArr2);
        wf.l.y(i4, i4 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static void f(Throwable th2, Throwable exception) {
        kotlin.jvm.internal.m.f(th2, "<this>");
        kotlin.jvm.internal.m.f(exception, "exception");
        if (th2 != exception) {
            Integer num = fg.a.f21781a;
            if (num == null || num.intValue() >= 19) {
                th2.addSuppressed(exception);
                return;
            }
            Method method = eg.a.f21230a;
            if (method != null) {
                method.invoke(th2, exception);
            }
        }
    }

    public static z4 g(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.4.23")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(82482L, "fa3d324a0b4c5af46c7c5f64c60dfa91d949ddd2127c242f7908c995c39438d480f7c131563c75c025e781073ff77e1b61171eee8853228038469d750f8e43f9"));
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            if (mapK0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
                arrayList2.add(obj2);
            }
        }
        int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size4 = arrayList2.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj3 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj3;
            a4.a.p(file5, file5, "SHA-512", linkedHashMap, obj3);
        }
        if (mapK0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapK0.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            String str2 = (String) entry.getValue();
            if (linkedHashMap.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    File file6 = (File) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    if (file6.length() == jLongValue && kotlin.jvm.internal.m.a(str3, str2)) {
                        i10++;
                    }
                }
            }
            if (i10 != 1) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        File file7 = new File(file2, "McHostForgeLanClientMethods.jar");
        if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
            return null;
        }
        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 >= 16 ? iJ1 : 16);
        int size5 = arrayList.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj4 = arrayList.get(i15);
            i15++;
            File file8 = (File) obj4;
            a4.a.p(file8, file8, "SHA-256", linkedHashMap2, obj4);
        }
        InputStream resourceAsStream = a5.class.getResourceAsStream("/mchost-compat/forge-lan-client-methods-176.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[65537];
            int i16 = 0;
            while (i16 < 65537 && (i11 = resourceAsStream.read(bArr, i16, 65537 - i16)) >= 0) {
                if (!(i11 > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                i16 += i11;
            }
            if (!(1 <= i16 && i16 < 65537)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(29), 30), "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f")) {
                    throw new IllegalStateException("Check failed.");
                }
                if (linkedHashMap2.isEmpty()) {
                    z8 = true;
                    break;
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    File file9 = (File) entry3.getKey();
                    if (!a4.a.x(file9, file9, "SHA-256", (String) entry3.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (!z8) {
                    throw new IllegalStateException("Check failed.");
                }
                File[] fileArrListFiles2 = file2.listFiles();
                kotlin.jvm.internal.m.c(fileArrListFiles2);
                int i17 = 0;
                for (File file10 : fileArrListFiles2) {
                    if (a4.a.w(file10, file10, "jar")) {
                        i17++;
                    }
                }
                if (i17 == arrayList.size() + 1) {
                    return new z4(arrayList.size());
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(resourceAsStream, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007e A[RETURN] */
    public static final boolean h(b1.o oVar, b1.e eVar) {
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = oVarY.A0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (h(oVarY, eVar) || l(oVar, oVarY, 2, eVar) || (oVarY.z0().f1829a && ((Boolean) eVar.invoke(oVarY)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new bb.m(false);
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                return l(oVar, oVarY, 2, eVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
                if (!u(oVar, eVar)) {
                    if (!(oVar.z0().f1829a ? ((Boolean) eVar.invoke(oVar)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return u(oVar, eVar);
    }

    public static int i(int i4, int i10) {
        int i11 = i4 - i10;
        if (i11 > i10) {
            i11 = i10;
            i10 = i11;
        }
        int i12 = 1;
        int i13 = 1;
        while (i4 > i10) {
            i12 *= i4;
            if (i13 <= i11) {
                i12 /= i13;
                i13++;
            }
            i4--;
        }
        while (i13 <= i11) {
            i12 /= i13;
            i13++;
        }
        return i12;
    }

    public static boolean j() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            ra.e.d();
            ra.e eVarD = ra.e.d();
            eVarD.a();
            Context context = eVarD.f31526a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    public static final boolean k(b1.o oVar, b1.e eVar) {
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY != null) {
                    return k(oVarY, eVar) || l(oVar, oVarY, 1, eVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return oVar.z0().f1829a ? ((Boolean) eVar.invoke(oVar)).booleanValue() : v(oVar, eVar);
                }
                throw new bb.m(false);
            }
        }
        return v(oVar, eVar);
    }

    public static final boolean l(b1.o oVar, b1.o oVar2, int i4, b1.e eVar) {
        if (w(oVar, oVar2, i4, eVar)) {
            return true;
        }
        Boolean bool = (Boolean) c1.p(oVar, i4, new b1.r(oVar, oVar2, i4, eVar, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final h1.f m() {
        h1.f fVar = f3202b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(9.0f, 16.17f));
        arrayList.add(new h1.n(4.83f, 12.0f));
        arrayList.add(new h1.v(-1.42f, 1.41f));
        arrayList.add(new h1.n(9.0f, 19.0f));
        arrayList.add(new h1.n(21.0f, 7.0f));
        arrayList.add(new h1.v(-1.41f, -1.41f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f3202b = fVarF;
        return fVarF;
    }

    public static int n(int[] iArr, int i4, boolean z2) {
        boolean z8;
        int[] iArr2 = iArr;
        int i10 = 0;
        for (int i11 : iArr2) {
            i10 += i11;
        }
        int length = iArr2.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = length - 1;
            if (i12 >= i15) {
                return i13;
            }
            int i16 = 1 << i12;
            i14 |= i16;
            int i17 = 1;
            while (i17 < iArr2[i12]) {
                int i18 = i10 - i17;
                int i19 = length - i12;
                int i20 = i19 - 2;
                int i21 = i(i18 - 1, i20);
                if (z2 && i14 == 0) {
                    int i22 = i19 - 1;
                    if (i18 - i22 >= i22) {
                        i21 -= i(i18 - i19, i20);
                    }
                }
                boolean z10 = true;
                if (i19 - 1 > 1) {
                    int i23 = i18 - i20;
                    int i24 = 0;
                    while (i23 > i4) {
                        i24 += i((i18 - i23) - 1, i19 - 3);
                        i23--;
                        z10 = z10;
                    }
                    z8 = z10;
                    i21 -= (i15 - i12) * i24;
                } else {
                    z8 = true;
                    if (i18 > i4) {
                        i21--;
                    }
                }
                i13 += i21;
                i17++;
                i14 &= ~i16;
                iArr2 = iArr;
            }
            i10 -= i17;
            i12++;
            iArr2 = iArr;
        }
    }

    public static final h1.f o() {
        h1.f fVar = f3205e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.SportsEsports", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(21.58f, 16.09f);
        gVar.i(-1.09f, -7.66f);
        gVar.d(20.21f, 6.46f, 18.52f, 5.0f, 16.53f, 5.0f);
        gVar.f(7.47f);
        gVar.d(5.48f, 5.0f, 3.79f, 6.46f, 3.51f, 8.43f);
        gVar.i(-1.09f, 7.66f);
        gVar.d(2.2f, 17.63f, 3.39f, 19.0f, 4.94f, 19.0f);
        gVar.g(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.e(0.68f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.32f, -0.27f, 1.8f, -0.75f);
        gVar.h(9.0f, 16.0f);
        gVar.g(6.0f);
        gVar.i(2.25f, 2.25f);
        gVar.e(0.48f, 0.48f, 1.13f, 0.75f, 1.8f, 0.75f);
        gVar.g(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.d(20.61f, 19.0f, 21.8f, 17.63f, 21.58f, 16.09f);
        gVar.c();
        gVar.j(11.0f, 11.0f);
        gVar.f(9.0f);
        gVar.o(2.0f);
        gVar.f(8.0f);
        gVar.o(-2.0f);
        gVar.f(6.0f);
        gVar.o(-1.0f);
        gVar.g(2.0f);
        gVar.n(8.0f);
        gVar.g(1.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.n(11.0f);
        gVar.c();
        gVar.j(15.0f, 10.0f);
        gVar.e(-0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, -0.45f, -1.0f, -1.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        gVar.l(1.0f, 0.45f, 1.0f, 1.0f);
        gVar.d(16.0f, 9.55f, 15.55f, 10.0f, 15.0f, 10.0f);
        gVar.c();
        gVar.j(17.0f, 13.0f);
        gVar.e(-0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, -0.45f, -1.0f, -1.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        gVar.l(1.0f, 0.45f, 1.0f, 1.0f);
        gVar.d(18.0f, 12.55f, 17.55f, 13.0f, 17.0f, 13.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3205e = fVarB;
        return fVarB;
    }

    public static final int p(int i4, int i10) {
        return (i4 >> i10) & 31;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:110:0x019e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db A[PHI: r6
      0x00db: PHI (r6v22 java.lang.String) = (r6v21 java.lang.String), (r6v34 java.lang.String) binds: [B:46:0x00c3, B:50:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0121  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x012e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:85:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void q(Intent intent) {
        int iIntValue;
        int i4;
        String string;
        jc.b bVar;
        String string2;
        Object[] objArr;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j10;
        ra.e eVarD;
        ra.h hVar;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (x(intent)) {
            r(intent.getExtras(), "_nr");
        }
        int i10 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : j()) {
            a7.f fVar = (a7.f) FirebaseMessaging.f18357n.get();
            if (fVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            jc.d dVar = null;
            str = null;
            String str9 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            iIntValue = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                            i4 = 0;
                        }
                    }
                    i4 = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            ra.e eVarD2 = ra.e.d();
                            try {
                                Object obj2 = cc.c.f3130m;
                                string = (String) Tasks.await(((cc.c) eVarD2.b(cc.d.class)).c());
                            } catch (InterruptedException e10) {
                                e = e10;
                                throw new RuntimeException(e);
                            }
                        } catch (InterruptedException | ExecutionException e11) {
                            e = e11;
                        }
                    }
                    String str10 = string;
                    ra.e eVarD3 = ra.e.d();
                    eVarD3.a();
                    String packageName = eVarD3.f31526a.getPackageName();
                    if (ic.q.f(extras)) {
                        bVar = jc.b.DISPLAY_NOTIFICATION;
                    } else {
                        bVar = jc.b.DATA_MESSAGE;
                    }
                    jc.b bVar2 = bVar;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 != null) {
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    } else if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(extras.getString("google.priority_reduced"))) {
                        objArr = 2;
                    } else {
                        string2 = extras.getString("google.priority");
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if ("normal".equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    }
                    if (objArr == 2) {
                        i10 = 5;
                    } else if (objArr == 1) {
                        i10 = 10;
                    }
                    int i11 = i10;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                        string3 = extras.getString("message_id");
                    }
                    if (string3 != null) {
                        str = string3;
                    } else {
                        str = "";
                    }
                    string4 = extras.getString("from");
                    if (string4 != null && string4.startsWith("/topics/")) {
                        str9 = string4;
                    }
                    if (str9 != null) {
                        str2 = str9;
                    } else {
                        str2 = "";
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 != null) {
                        str3 = string5;
                    } else {
                        str3 = "";
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 != null) {
                        str4 = string6;
                    } else {
                        str4 = "";
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                        str5 = string7;
                    } else {
                        str5 = "";
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                        try {
                            j = Long.parseLong(extras.getString("google.c.sender.id"));
                        } catch (NumberFormatException e12) {
                            Log.w("FirebaseMessaging", "error parsing project number", e12);
                            eVarD = ra.e.d();
                            hVar = eVarD.f31528c;
                            eVarD.a();
                            str6 = hVar.f31544e;
                            if (str6 != null) {
                                try {
                                    j = Long.parseLong(str6);
                                } catch (NumberFormatException e13) {
                                    Log.w("FirebaseMessaging", "error parsing sender ID", e13);
                                    eVarD.a();
                                    str7 = hVar.f31541b;
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(":");
                                        if (strArrSplit.length < 2) {
                                            j = 0;
                                        } else {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = 0;
                                            } else {
                                                try {
                                                    j = Long.parseLong(str8);
                                                } catch (NumberFormatException e14) {
                                                    Log.w("FirebaseMessaging", "error parsing app ID", e14);
                                                    j = 0;
                                                }
                                            }
                                        }
                                    } else {
                                        try {
                                            j = Long.parseLong(str7);
                                        } catch (NumberFormatException e15) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e15);
                                            j = 0;
                                        }
                                    }
                                }
                            } else {
                                eVarD.a();
                                str7 = hVar.f31541b;
                                if (str7.startsWith("1:")) {
                                    j = Long.parseLong(str7);
                                } else {
                                    strArrSplit = str7.split(":");
                                    if (strArrSplit.length < 2) {
                                        j = 0;
                                    } else {
                                        str8 = strArrSplit[1];
                                        if (str8.isEmpty()) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(str8);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        eVarD = ra.e.d();
                        hVar = eVarD.f31528c;
                        eVarD.a();
                        str6 = hVar.f31544e;
                        if (str6 != null) {
                            j = Long.parseLong(str6);
                        } else {
                            eVarD.a();
                            str7 = hVar.f31541b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(":");
                                if (strArrSplit.length < 2) {
                                    j = 0;
                                } else {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str8);
                                    }
                                }
                            }
                        }
                    }
                    if (j > 0) {
                        j10 = j;
                    } else {
                        j10 = 0;
                    }
                    dVar = new jc.d(j10, str, str10, bVar2, packageName, str3, i11, i4, str2, str4, str5);
                }
                i4 = iIntValue;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    ra.e eVarD4 = ra.e.d();
                    Object obj3 = cc.c.f3130m;
                    string = (String) Tasks.await(((cc.c) eVarD4.b(cc.d.class)).c());
                }
                String str11 = string;
                ra.e eVarD5 = ra.e.d();
                eVarD5.a();
                String packageName2 = eVarD5.f31526a.getPackageName();
                if (ic.q.f(extras)) {
                    bVar = jc.b.DISPLAY_NOTIFICATION;
                } else {
                    bVar = jc.b.DATA_MESSAGE;
                }
                jc.b bVar3 = bVar;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if (UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i10 = 5;
                } else if (objArr == 1) {
                    i10 = 10;
                }
                int i12 = i10;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    j = Long.parseLong(extras.getString("google.c.sender.id"));
                } else {
                    eVarD = ra.e.d();
                    hVar = eVarD.f31528c;
                    eVarD.a();
                    str6 = hVar.f31544e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        eVarD.a();
                        str7 = hVar.f31541b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(":");
                            if (strArrSplit.length < 2) {
                                j = 0;
                            } else {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(str8);
                                }
                            }
                        }
                    }
                }
                if (j > 0) {
                    j10 = j;
                } else {
                    j10 = 0;
                }
                dVar = new jc.d(j10, str, str11, bVar3, packageName2, str3, i12, i4, str2, str4, str5);
            }
            if (dVar == null) {
                return;
            }
            try {
                ((d7.q) fVar).a("FCM_CLIENT_EVENT_LOGGING", new a7.c("proto"), new a6.o(24)).r(new a7.a(new jc.e(dVar), a7.d.f270a, new a7.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))), new a6.o(8));
            } catch (RuntimeException e16) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e16);
            }
        }
    }

    public static void r(Bundle bundle, String str) {
        try {
            ra.e.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e11) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            String str2 = ic.q.f(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            va.b bVar = (va.b) ra.e.d().b(va.b.class);
            if (bVar != null) {
                ((va.c) bVar).a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static boolean s(String str, String id2) throws IOException {
        List listE;
        kotlin.jvm.internal.m.f(id2, "id");
        String strT = t(str);
        String strT2 = t(id2);
        if (strT2.length() != 0) {
            if (!sg.r.Y(strT, strT2, false) && (strT2.length() < 4 || !sg.k.e0(strT, strT2, false))) {
                int length = strT2.length();
                if (3 <= length && length < 9 && str.length() <= 256) {
                    String strC0 = sg.k.C0(sg.k.M0('/', str, str), ".jar");
                    int length2 = strC0.length();
                    for (int i4 = 0; i4 < length2; i4++) {
                        if (Character.isDigit(strC0.charAt(i4))) {
                            strC0 = strC0.substring(0, i4);
                            kotlin.jvm.internal.m.e(strC0, "substring(...)");
                            break;
                        }
                    }
                    Pattern patternCompile = Pattern.compile("(?<=[a-z])(?=[A-Z])");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(strC0).replaceAll(" ");
                    kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
                    Pattern patternCompile2 = Pattern.compile("[^A-Za-z]+");
                    kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                    sg.k.E0(0);
                    Matcher matcher = patternCompile2.matcher(strReplaceAll);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList.add(strReplaceAll.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList.add(strReplaceAll.subSequence(iEnd, strReplaceAll.length()).toString());
                        listE = arrayList;
                    } else {
                        listE = th.E(strReplaceAll.toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listE) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    int size = arrayList2.size();
                    if (3 <= size && size < 9) {
                        if (!arrayList2.isEmpty()) {
                            int size2 = arrayList2.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 < size2) {
                                    Object obj2 = arrayList2.get(i10);
                                    i10++;
                                    int length3 = ((String) obj2).length();
                                    if (1 > length3 || length3 >= 33) {
                                    }
                                } else if (!kotlin.jvm.internal.m.a(wf.m.s0(arrayList2, "", null, null, new r(28), 30), strT2)) {
                                }
                            }
                        } else if (!kotlin.jvm.internal.m.a(wf.m.s0(arrayList2, "", null, null, new r(28), 30), strT2)) {
                        }
                    }
                }
                if (strT2.length() >= 8 && strT.length() <= strT2.length() + 64) {
                    int length4 = strT.length();
                    int i11 = 0;
                    for (int i12 = 0; i12 < length4; i12++) {
                        char cCharAt = strT.charAt(i12);
                        if (i11 < strT2.length() && cCharAt == strT2.charAt(i11)) {
                            i11++;
                        }
                    }
                    if (i11 == strT2.length()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final String t(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbP = l.c.p(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbP.append(cCharAt);
            }
        }
        return sbP.toString();
    }

    public static final boolean u(b1.o oVar, b1.e eVar) {
        Object[] objArrCopyOf = new b1.o[16];
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            s1.f.b(fVar, nVar);
        } else {
            fVar.b(nVar2);
        }
        int i4 = 0;
        while (fVar.k()) {
            x0.n nVarF = (x0.n) fVar.m(fVar.f28283c - 1);
            if ((nVarF.f35304d & 1024) == 0) {
                s1.f.b(fVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f35303c & 1024) != 0) {
                        n0.f fVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                b1.o oVar2 = (b1.o) nVarF;
                                int i10 = i4 + 1;
                                if (objArrCopyOf.length < i10) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i4] = oVar2;
                                i4 = i10;
                            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i11 = 0;
                                for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (fVar2 == null) {
                                                fVar2 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f35306f;
                }
            }
        }
        kotlin.jvm.internal.m.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i4, b1.q.f1849a);
        if (i4 > 0) {
            int i12 = i4 - 1;
            do {
                b1.o oVar3 = (b1.o) objArrCopyOf[i12];
                if (l3.E(oVar3) && h(oVar3, eVar)) {
                    return true;
                }
                i12--;
            } while (i12 >= 0);
        }
        return false;
    }

    public static final boolean v(b1.o oVar, b1.e eVar) {
        Object[] objArrCopyOf = new b1.o[16];
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            s1.f.b(fVar, nVar);
        } else {
            fVar.b(nVar2);
        }
        int i4 = 0;
        while (fVar.k()) {
            x0.n nVarF = (x0.n) fVar.m(fVar.f28283c - 1);
            if ((nVarF.f35304d & 1024) == 0) {
                s1.f.b(fVar, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f35303c & 1024) != 0) {
                        n0.f fVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                b1.o oVar2 = (b1.o) nVarF;
                                int i10 = i4 + 1;
                                if (objArrCopyOf.length < i10) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i4] = oVar2;
                                i4 = i10;
                            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i11 = 0;
                                for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (fVar2 == null) {
                                                fVar2 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar2.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar2);
                        }
                        break;
                    }
                    nVarF = nVarF.f35306f;
                }
            }
        }
        kotlin.jvm.internal.m.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i4, b1.q.f1849a);
        if (i4 > 0) {
            int i12 = 0;
            do {
                b1.o oVar3 = (b1.o) objArrCopyOf[i12];
                if (l3.E(oVar3) && k(oVar3, eVar)) {
                    return true;
                }
                i12++;
            } while (i12 < i4);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[ADDED_TO_REGION, LOOP:6: B:89:0x013e->B:117:0x018b, LOOP_START, PHI: r1
      0x013e: PHI (r1v15 x0.n) = (r1v9 x0.n), (r1v16 x0.n) binds: [B:88:0x013c, B:117:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0150  */
    public static final boolean w(b1.o oVar, b1.o oVar2, int i4, b1.e eVar) {
        x0.n nVar;
        x0.n nVar2;
        androidx.compose.ui.node.a aVarA;
        x0.n nVar3;
        c10 c10Var;
        x0.n nVarF;
        n0.f fVar;
        if (oVar.A0() != b1.n.f1843b) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new b1.o[16];
        x0.n nVar4 = oVar.f35301a;
        if (!nVar4.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar2 = new n0.f(new x0.n[16]);
        x0.n nVar5 = nVar4.f35306f;
        if (nVar5 == null) {
            s1.f.b(fVar2, nVar4);
        } else {
            fVar2.b(nVar5);
        }
        int i10 = 0;
        while (fVar2.k()) {
            x0.n nVarF2 = (x0.n) fVar2.m(fVar2.f28283c - 1);
            if ((nVarF2.f35304d & 1024) == 0) {
                s1.f.b(fVar2, nVarF2);
            } else {
                while (nVarF2 != null) {
                    if ((nVarF2.f35303c & 1024) != 0) {
                        n0.f fVar3 = null;
                        while (nVarF2 != null) {
                            if (nVarF2 instanceof b1.o) {
                                b1.o oVar3 = (b1.o) nVarF2;
                                int i11 = i10 + 1;
                                if (objArrCopyOf.length < i11) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i10] = oVar3;
                                i10 = i11;
                            } else if ((nVarF2.f35303c & 1024) != 0 && (nVarF2 instanceof s1.n)) {
                                int i12 = 0;
                                for (x0.n nVar6 = ((s1.n) nVarF2).K; nVar6 != null; nVar6 = nVar6.f35306f) {
                                    if ((nVar6.f35303c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            nVarF2 = nVar6;
                                        } else {
                                            if (fVar3 == null) {
                                                fVar3 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF2 != null) {
                                                fVar3.b(nVarF2);
                                                nVarF2 = null;
                                            }
                                            fVar3.b(nVar6);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            nVarF2 = s1.f.f(fVar3);
                        }
                        break;
                    }
                    nVarF2 = nVarF2.f35306f;
                }
            }
        }
        kotlin.jvm.internal.m.f(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i10, b1.q.f1849a);
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i13 = new pg.g(0, i10 - 1, 1).f29948b;
            if (i13 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        b1.o oVar4 = (b1.o) objArrCopyOf[i13];
                        if (l3.E(oVar4) && h(oVar4, eVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.m.a(objArrCopyOf[i13], oVar2)) {
                        z2 = true;
                    }
                    if (i13 == 0) {
                        break;
                    }
                    i13--;
                }
            }
            if (i4 != 1) {
                nVar = oVar.f35301a;
                if (nVar.I) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                nVar2 = nVar.f35305e;
                aVarA = s1.f.A(oVar);
                while (aVarA != null) {
                    if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f35303c & 1024) != 0) {
                                nVarF = nVar2;
                                fVar = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof b1.o) {
                                        nVar3 = nVarF;
                                        if (nVar3 != null) {
                                            return ((Boolean) eVar.invoke(oVar)).booleanValue();
                                        }
                                    } else {
                                        if ((nVarF.f35303c & 1024) == 0) {
                                        }
                                        nVarF = s1.f.f(fVar);
                                    }
                                }
                            }
                            nVar2 = nVar2.f35305e;
                        }
                    }
                    aVarA = aVarA.r();
                    if (aVarA != null) {
                    }
                }
                nVar3 = null;
                if (nVar3 != null) {
                    return ((Boolean) eVar.invoke(oVar)).booleanValue();
                }
            }
            return false;
        }
        int i14 = new pg.g(0, i10 - 1, 1).f29948b;
        if (i14 >= 0) {
            boolean z8 = false;
            int i15 = 0;
            while (true) {
                if (z8) {
                    b1.o oVar5 = (b1.o) objArrCopyOf[i15];
                    if (l3.E(oVar5) && k(oVar5, eVar)) {
                        return true;
                    }
                }
                if (kotlin.jvm.internal.m.a(objArrCopyOf[i15], oVar2)) {
                    z8 = true;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        if (i4 != 1 && oVar.z0().f1829a) {
            nVar = oVar.f35301a;
            if (nVar.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            nVar2 = nVar.f35305e;
            aVarA = s1.f.A(oVar);
            while (aVarA != null) {
                if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f35303c & 1024) != 0) {
                            nVarF = nVar2;
                            fVar = null;
                            while (nVarF != null) {
                                if (nVarF instanceof b1.o) {
                                    nVar3 = nVarF;
                                    if (nVar3 != null) {
                                        return ((Boolean) eVar.invoke(oVar)).booleanValue();
                                    }
                                } else {
                                    if ((nVarF.f35303c & 1024) == 0 && (nVarF instanceof s1.n)) {
                                        int i16 = 0;
                                        for (x0.n nVar7 = ((s1.n) nVarF).K; nVar7 != null; nVar7 = nVar7.f35306f) {
                                            if ((nVar7.f35303c & 1024) != 0) {
                                                i16++;
                                                if (i16 == 1) {
                                                    nVarF = nVar7;
                                                } else {
                                                    if (fVar == null) {
                                                        fVar = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        fVar.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    fVar.b(nVar7);
                                                }
                                            }
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    nVarF = s1.f.f(fVar);
                                }
                            }
                        }
                        nVar2 = nVar2.f35305e;
                    }
                }
                aVarA = aVarA.r();
                nVar2 = (aVarA != null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
            }
            nVar3 = null;
            if (nVar3 != null) {
                return ((Boolean) eVar.invoke(oVar)).booleanValue();
            }
        }
        return false;
    }

    public static boolean x(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(extras.getString("google.c.a.e"));
    }

    public static int y(RandomAccessFile randomAccessFile) throws IOException {
        return (randomAccessFile.readUnsignedByte() << 8) | randomAccessFile.readUnsignedByte();
    }

    public static long z(RandomAccessFile randomAccessFile) {
        return ((long) y(randomAccessFile)) | (((long) y(randomAccessFile)) << 16);
    }
}
