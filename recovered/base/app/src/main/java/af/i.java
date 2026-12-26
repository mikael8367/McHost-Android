package af;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import cf.dg;
import cf.f6;
import cf.gg;
import cf.ke;
import cf.mi;
import cf.o4;
import cf.p4;
import cf.x8;
import cf.xd;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.services.core.di.UnityAdsModule;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f606b;

    public /* synthetic */ i(dh.b bVar, dh.a aVar) {
        this.f605a = 22;
        this.f606b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0317  */
    /* JADX WARN: Code duplicated, block: B:112:0x031f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0323  */
    /* JADX WARN: Code duplicated, block: B:88:0x0275  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        String str;
        mi miVarG;
        int i4;
        Window window;
        int i10 = this.f605a;
        boolean z2 = false;
        int i11 = 0;
        z2 = false;
        int i12 = 1;
        ?? r7 = 0;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f606b;
        switch (i10) {
            case 0:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                y1.s.d(semantics, qf.c.b(new Object[]{((a3) obj2).f417c}, R.string.gr_grave_of, "Grave of %1$s"));
                return rVar;
            case 1:
                kotlin.jvm.internal.m.f((g5.a) obj, "it");
                return ((a6.u) obj2).call();
            case 2:
                h5.a db2 = (h5.a) obj;
                kotlin.jvm.internal.m.f(db2, "db");
                ((androidx.room.b0) obj2).f1572h = db2;
                return rVar;
            case 3:
                androidx.room.a config = (androidx.room.a) obj;
                kotlin.jvm.internal.m.f(config, "config");
                return ((androidx.room.m0) obj2).createOpenHelper(config);
            case 4:
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                List list = (List) ((l0.h2) obj2).getValue();
                kotlin.jvm.internal.m.f(list, "<this>");
                sg.f fVar = new sg.f(list);
                LazyColumn.b(fVar.a(), null, new b0.d(fVar, i12), new t0.a(-632812321, new bf.e3(fVar, z2 ? 1 : 0), true));
                return rVar;
            case 5:
                cf.h0 it = (cf.h0) obj;
                kotlin.jvm.internal.m.f(it, "it");
                String str2 = (String) ((Map) obj2).get(Long.valueOf(it.f3832b));
                if (str2 == null) {
                    str = it.f3833c;
                    if (sg.k.s0(str)) {
                        r7 = it.f3834d;
                    } else {
                        r7 = str;
                    }
                } else {
                    r7 = sg.k.s0(str2) ? 0 : str2;
                    if (r7 == 0) {
                        str = it.f3833c;
                        if (sg.k.s0(str)) {
                            r7 = it.f3834d;
                        } else {
                            r7 = str;
                        }
                    }
                }
                return sg.k.T0(60, r7);
            case 6:
                ZipEntry it2 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return Boolean.valueOf(((Set) obj2).contains(it2.getName()));
            case 7:
                File extractedDir = (File) obj;
                kotlin.jvm.internal.m.f(extractedDir, "extractedDir");
                o4 o4VarQ = ((p4) obj2).Q(extractedDir);
                mi miVar = o4VarQ.f4486b;
                return (miVar.f4351a || (miVarG = p4.G(o4VarQ.f4485a)) == null) ? miVar : miVarG;
            case 8:
                f6 f6Var = (f6) obj2;
                f6 it3 = (f6) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                StringBuilder sb2 = new StringBuilder();
                if (it3 == f6Var) {
                    long j = it3.f3669a;
                    String kind = it3.f3670b;
                    String key = it3.f3671c;
                    String files = it3.f3672d;
                    String detail = it3.f3673e;
                    kotlin.jvm.internal.m.f(kind, "kind");
                    kotlin.jvm.internal.m.f(key, "key");
                    kotlin.jvm.internal.m.f(files, "files");
                    kotlin.jvm.internal.m.f(detail, "detail");
                    it3 = new f6(j, kind, key, files, detail, true);
                }
                sb2.append(it3.b());
                sb2.append('\n');
                return sb2.toString();
            case 9:
                ArrayList arrayList = (ArrayList) obj2;
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(entry, "<destruct>");
                x8 x8Var = (x8) entry.getValue();
                if (arrayList.isEmpty()) {
                    z2 = true;
                } else {
                    String str3 = x8Var.f5258f;
                    if (str3 != null) {
                        String lowerCase = str3.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        if (arrayList.isEmpty()) {
                            z2 = true;
                        } else {
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj3 = arrayList.get(i13);
                                i13++;
                                if (!sg.k.e0(lowerCase, (String) obj3, false)) {
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 10:
                dg dgVar = (dg) obj2;
                kotlin.jvm.internal.m.f((byte[]) obj, "<unused var>");
                StringBuilder sb3 = new StringBuilder("/mchost-compat/");
                String str4 = dgVar.f3547e;
                int i14 = dgVar.f3546d;
                sb3.append(str4);
                InputStream resourceAsStream = gg.class.getResourceAsStream(sb3.toString());
                if (resourceAsStream == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                int i15 = i14 + 1;
                try {
                    byte[] bArr = new byte[i15];
                    while (i11 < i15 && (i4 = resourceAsStream.read(bArr, i11, i15 - i11)) >= 0) {
                        if (i4 <= 0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i11 += i4;
                    }
                    if (i11 != i14) {
                        throw new IllegalStateException("Check failed.");
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
                    kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                    resourceAsStream.close();
                    return bArrCopyOf;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(resourceAsStream, th2);
                        throw th3;
                    }
                }
            case 11:
                return AndroidFullscreenWebViewAdPlayer.show$lambda$7((AndroidFullscreenWebViewAdPlayer) obj2, (Throwable) obj);
            case 12:
                return AndroidAppSetIdDataSource.invoke$lambda$1((AndroidAppSetIdDataSource) obj2, (n8.b) obj);
            case 13:
                return CachedFIdDataSource._init_$lambda$1((CachedFIdDataSource) obj2, (Throwable) obj);
            case 14:
                return MaxAdRevenueListener.bundleToTraceString$lambda$1((Bundle) obj2, (String) obj);
            case 15:
                return AdRevenueObserver.invoke$lambda$1((AdRevenueObserver) obj2, (Throwable) obj);
            case 16:
                return LifecycleEventObserver.invoke$lambda$1((LifecycleEventObserver) obj2, (Throwable) obj);
            case 17:
                return UnityAdsModule.publicApiJob$lambda$1$lambda$0((DiagnosticEventRepository) obj2, (Throwable) obj);
            case 18:
                w3.b ex = (w3.b) obj;
                kotlin.jvm.internal.m.f(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex);
                return new dd.i0(((dd.j0) obj2).f19636a.a(null), null, null);
            case 19:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                ServerProcess.t0((ServerProcess) obj2, it4);
                return rVar;
            case 20:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                List list2 = ServerService.f18777k0;
                ((SharedPreferences) obj2).edit().putBoolean("notified", zBooleanValue).apply();
                return rVar;
            case 21:
                List list3 = ServerService.f18777k0;
                ((ServerService) obj2).l((String) obj);
                return rVar;
            case 22:
                ((dh.b) obj2).Q(null);
                return rVar;
            case 23:
                ef.z1 z1Var = (ef.z1) obj2;
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                ug.e0.D(androidx.lifecycle.t0.j(z1Var), null, null, new e5.a(z1Var, it5, (ag.c) r7, 4), 3);
                return rVar;
            case 24:
                gf.m it6 = (gf.m) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return gf.m.a(it6, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, (ke) obj2, null, 50331647);
            case 25:
                xd xdVar = (xd) obj2;
                gf.m it7 = (gf.m) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return gf.m.a(it7, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, xdVar, 33554431);
            case 26:
                Log.d("MCDroidServers", "Prewarm " + ((xe.g) obj2).f35954a + ": " + ((String) obj));
                return rVar;
            case 27:
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                ViewParent parent = ((View) obj2).getParent();
                q2.q qVar = parent instanceof q2.q ? (q2.q) parent : null;
                if (qVar != null && (window = ((q2.o) qVar).E) != null) {
                    window.setLayout(-1, -1);
                }
                return new hf.f();
            case 28:
                d1.j0 graphicsLayer = (d1.j0) obj;
                kotlin.jvm.internal.m.f(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.a(((Number) ((t.b) obj2).d()).floatValue());
                return rVar;
            default:
                jh.m mVar = (jh.m) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return mVar.f25104e[iIntValue] + ": " + mVar.h(iIntValue).a();
        }
    }

    public /* synthetic */ i(Object obj, int i4) {
        this.f605a = i4;
        this.f606b = obj;
    }
}
