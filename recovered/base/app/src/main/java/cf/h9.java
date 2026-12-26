package cf;

import android.content.Context;
import com.unity3d.ads.BuildConfig;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h9 implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z6 f3865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.m f3866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f3868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf.k f3869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dh.b f3870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public vf.g f3871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dh.h f3872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u8 f3873i;
    public final bf j;

    public h9(z6 z6Var, we.m mVar, Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f3865a = z6Var;
        this.f3866b = mVar;
        this.f3867c = context;
        final int i4 = 0;
        j5.z(new kg.a(this) { // from class: cf.z8

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h9 f5418b;

            {
                this.f5418b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                Object objI;
                switch (i4) {
                    case 0:
                        return z7.e0.m(this.f5418b.f3867c);
                    case 1:
                        Context context2 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context2, "context");
                        try {
                            InputStream inputStreamOpen = context2.getAssets().open("plugin-compatibility/reviewed-modpack-server-releases.json");
                            kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                            try {
                                objI = new JSONObject(androidx.room.p0.n(bufferedReader));
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(bufferedReader, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            objI = n5.i(th4);
                        }
                        if (vf.i.b(objI) != null) {
                            objI = new JSONObject();
                        }
                        return new ch((JSONObject) objI);
                    default:
                        Context context3 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context3, "context");
                        return new di(new JSONObject(new String(x0.f5228a.b(context3, "runtime-verified-modpacks.json"), sg.a.f32172a)));
                }
            }
        });
        final int i10 = 1;
        this.f3868d = j5.z(new kg.a(this) { // from class: cf.z8

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h9 f5418b;

            {
                this.f5418b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                Object objI;
                switch (i10) {
                    case 0:
                        return z7.e0.m(this.f5418b.f3867c);
                    case 1:
                        Context context2 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context2, "context");
                        try {
                            InputStream inputStreamOpen = context2.getAssets().open("plugin-compatibility/reviewed-modpack-server-releases.json");
                            kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                            try {
                                objI = new JSONObject(androidx.room.p0.n(bufferedReader));
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(bufferedReader, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            objI = n5.i(th4);
                        }
                        if (vf.i.b(objI) != null) {
                            objI = new JSONObject();
                        }
                        return new ch((JSONObject) objI);
                    default:
                        Context context3 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context3, "context");
                        return new di(new JSONObject(new String(x0.f5228a.b(context3, "runtime-verified-modpacks.json"), sg.a.f32172a)));
                }
            }
        });
        final int i11 = 2;
        this.f3869e = j5.z(new kg.a(this) { // from class: cf.z8

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h9 f5418b;

            {
                this.f5418b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                Object objI;
                switch (i11) {
                    case 0:
                        return z7.e0.m(this.f5418b.f3867c);
                    case 1:
                        Context context2 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context2, "context");
                        try {
                            InputStream inputStreamOpen = context2.getAssets().open("plugin-compatibility/reviewed-modpack-server-releases.json");
                            kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                            try {
                                objI = new JSONObject(androidx.room.p0.n(bufferedReader));
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(bufferedReader, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            objI = n5.i(th4);
                        }
                        if (vf.i.b(objI) != null) {
                            objI = new JSONObject();
                        }
                        return new ch((JSONObject) objI);
                    default:
                        Context context3 = this.f5418b.f3867c;
                        kotlin.jvm.internal.m.f(context3, "context");
                        return new di(new JSONObject(new String(x0.f5228a.b(context3, "runtime-verified-modpacks.json"), sg.a.f32172a)));
                }
            }
        });
        this.f3870f = new dh.b();
        this.f3872h = new dh.h(4);
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.f3873i = u8.f4992b;
        this.j = bf.f3311a;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable, java.lang.Object] */
    public static String h(h9 h9Var, dc release, i6 i6Var, int i4) {
        String strOptString;
        Iterator it;
        Object obj;
        boolean z2;
        q7 q7Var;
        List list;
        String lowerCase;
        Object next;
        boolean z8;
        String strA;
        Object next2;
        i6 i6VarA = (i4 & 2) != 0 ? h9Var.a() : i6Var;
        ci ciVarA = h9Var.g().a(release);
        if (ciVarA == null || !ciVarA.a(i6VarA)) {
            ch chVar = (ch) h9Var.f3868d.getValue();
            chVar.getClass();
            String str = release.f3526g;
            o6 o6Var = i6VarA.f3969a;
            qj qjVar = release.f3520a;
            if (qjVar.f4717a == u8.f4992b && wf.l.W(new String[]{BuildConfig.BUILD_TYPE, "beta"}).contains(str) && o6Var.f4491b.equals("arm64-v8a")) {
                Iterator it2 = chVar.f3428a.iterator();
                Object obj2 = null;
                boolean z10 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        if (!z10) {
                            break;
                        }
                        break;
                    }
                    Object next3 = it2.next();
                    JSONObject jSONObject = (JSONObject) next3;
                    if (kotlin.jvm.internal.m.a(jSONObject.optString("project"), qjVar.f4718b) && kotlin.jvm.internal.m.a(jSONObject.optString(BuildConfig.BUILD_TYPE), release.f3521b) && kotlin.jvm.internal.m.a(jSONObject.optString("sha512"), release.j.f5398d)) {
                        if (!z10) {
                            obj2 = next3;
                            z10 = true;
                        }
                    }
                    obj2 = null;
                    break;
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 != null) {
                    String strOptString2 = jSONObject2.optString("project");
                    kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9]{8}");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(strOptString2).matches()) {
                        String strOptString3 = jSONObject2.optString(BuildConfig.BUILD_TYPE);
                        kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                        Pattern patternCompile2 = Pattern.compile("[A-Za-z0-9]{8}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        if (patternCompile2.matcher(strOptString3).matches()) {
                            String strOptString4 = jSONObject2.optString("sha512");
                            kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                            Pattern patternCompile3 = Pattern.compile("[a-f0-9]{128}");
                            kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                            if (patternCompile3.matcher(strOptString4).matches() && kotlin.jvm.internal.m.a(jSONObject2.optString("scope"), "PROVIDER_HINT_ONLY") && kotlin.jvm.internal.m.a(jSONObject2.optString("versionType"), str)) {
                                List listF = th.F("installed", "started", "console", "saved", "restarted");
                                if (listF.isEmpty()) {
                                    strOptString = jSONObject2.optString("minecraft");
                                    it = q7.C.iterator();
                                    obj = null;
                                    z2 = false;
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (z2) {
                                                break;
                                            }
                                            break;
                                        }
                                        next = it.next();
                                        if (!kotlin.jvm.internal.m.a(((q7) next).name(), jSONObject2.optString("loader"))) {
                                            if (z2) {
                                                obj = next;
                                                z2 = true;
                                            }
                                        }
                                        obj = null;
                                        break;
                                    }
                                    q7Var = (q7) obj;
                                    if (q7Var != null && release.f3524e.contains(strOptString)) {
                                        list = release.f3525f;
                                        lowerCase = q7Var.name().toLowerCase(Locale.ROOT);
                                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                        if (kotlin.jvm.internal.m.a(list, th.E(lowerCase)) && o6Var.f4490a.contains(Integer.valueOf(jSONObject2.optInt("javaMajor")))) {
                                            kotlin.jvm.internal.m.c(strOptString);
                                            z8 = i6VarA.a(q7Var, strOptString, jSONObject2.optString("loaderVersion")) != null;
                                        }
                                    }
                                } else {
                                    Iterator it3 = listF.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            strOptString = jSONObject2.optString("minecraft");
                                            it = q7.C.iterator();
                                            obj = null;
                                            z2 = false;
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (z2) {
                                                        break;
                                                    }
                                                    break;
                                                }
                                                next = it.next();
                                                if (!kotlin.jvm.internal.m.a(((q7) next).name(), jSONObject2.optString("loader"))) {
                                                    if (z2) {
                                                        obj = next;
                                                        z2 = true;
                                                    }
                                                }
                                                obj = null;
                                                break;
                                            }
                                            q7Var = (q7) obj;
                                            if (q7Var != null) {
                                                list = release.f3525f;
                                                lowerCase = q7Var.name().toLowerCase(Locale.ROOT);
                                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                                if (kotlin.jvm.internal.m.a(list, th.E(lowerCase))) {
                                                    kotlin.jvm.internal.m.c(strOptString);
                                                    if (i6VarA.a(q7Var, strOptString, jSONObject2.optString("loaderVersion")) != null) {
                                                    }
                                                }
                                            }
                                        } else if (!kotlin.jvm.internal.m.a(jSONObject2.opt((String) it3.next()), Boolean.TRUE)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        kotlin.jvm.internal.m.f(release, "release");
        List list2 = release.f3524e;
        if (z8 && wf.l.W(new String[]{"client_only", "singleplayer_only"}).contains(release.f3528i)) {
            return "Dedicated servers are not supported by this release.";
        }
        List<String> list3 = release.f3525f;
        ArrayList arrayList = new ArrayList();
        for (String str2 : list3) {
            Iterator it4 = q7.C.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!sg.r.R(((q7) next2).name(), str2));
            q7 q7Var2 = (q7) next2;
            if (q7Var2 != null) {
                arrayList.add(q7Var2);
            }
        }
        q7 q7Var3 = (q7) wf.m.F0(arrayList);
        if (q7Var3 == null) {
            return "Release loader is missing or ambiguous.";
        }
        if (list2 == null || !list2.isEmpty()) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                if (i6VarA.a(q7Var3, (String) it5.next(), null) == null) {
                    return null;
                }
            }
        }
        String str3 = (String) wf.m.m0(list2);
        return (str3 == null || (strA = i6VarA.a(q7Var3, str3, null)) == null) ? "Minecraft version is missing." : strA;
    }

    public final i6 a() {
        return new fe(this.f3867c).f();
    }

    @Override // cf.m6
    public final bf b() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // cf.m6
    public final Object c(qj qjVar, cg.c cVar) {
        a9 a9Var;
        if (cVar instanceof a9) {
            a9Var = (a9) cVar;
            int i4 = a9Var.f3221d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a9Var.f3221d = i4 - Integer.MIN_VALUE;
            } else {
                a9Var = new a9(this, cVar);
            }
        } else {
            a9Var = new a9(this, cVar);
        }
        Object objK = a9Var.f3219b;
        Object obj = bg.a.f2840a;
        int i10 = a9Var.f3221d;
        if (i10 == 0) {
            n5.y(objK);
            if (qjVar.f4717a != this.f3873i) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            a9Var.f3218a = qjVar;
            a9Var.f3221d = 1;
            objK = k(a9Var);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objK);
                throw null;
            }
            qjVar = a9Var.f3218a;
            n5.y(objK);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) objK) {
            if (kotlin.jvm.internal.m.a(((dc) obj2).f3520a.f4718b, qjVar.f4718b)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @Override // cf.m6
    public final Object d(c0 c0Var, ag.c cVar) {
        return ug.e0.m(new af.u1(this, c0Var, (ag.c) null, 2), cVar);
    }

    @Override // cf.m6
    public final Object e(dc dcVar, gf.k kVar) {
        return i(dcVar, true, "configscreens-modmenu", kVar);
    }

    @Override // cf.m6
    public final u8 f() {
        return this.f3873i;
    }

    public final di g() {
        return (di) this.f3869e.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object i(dc dcVar, boolean z2, String str, cg.c cVar) throws sc {
        b9 b9Var;
        JSONArray jSONArray;
        ci ciVar;
        i9 i9Var;
        ci ciVar2;
        dc dcVar2;
        boolean z8;
        dc dcVar3;
        String str2;
        kotlin.jvm.internal.b bVar;
        Object next;
        q7 q7Var;
        String str3;
        Integer num;
        dc dcVar4 = dcVar;
        boolean z10 = z2;
        if (cVar instanceof b9) {
            b9Var = (b9) cVar;
            int i4 = b9Var.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b9Var.D = i4 - Integer.MIN_VALUE;
            } else {
                b9Var = new b9(this, cVar);
            }
        } else {
            b9Var = new b9(this, cVar);
        }
        Object obj = b9Var.f3296f;
        bg.a aVar = bg.a.f2840a;
        int i10 = b9Var.D;
        wf.u uVar = wf.u.f35061a;
        if (i10 != 0) {
            if (i10 == 1) {
                boolean z11 = b9Var.f3295e;
                JSONArray jSONArray2 = b9Var.f3294d;
                i9Var = (i9) b9Var.f3293c;
                ci ciVar3 = b9Var.f3292b;
                dc dcVar5 = b9Var.f3291a;
                n5.y(obj);
                z10 = z11;
                dcVar4 = dcVar5;
                ciVar = ciVar3;
                jSONArray = jSONArray2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z8 = b9Var.f3295e;
                dcVar3 = (dc) b9Var.f3293c;
                ciVar2 = b9Var.f3292b;
                dcVar2 = b9Var.f3291a;
                n5.y(obj);
            }
            String str4 = dcVar2.f3522c;
            String str5 = dcVar2.f3523d;
            z zVar = dcVar2.j;
            long j = zVar.f5397c;
            a aVar2 = new a("SHA-512", zVar.f5398d, true);
            String str6 = dcVar2.f3520a.f4718b;
            String str7 = dcVar2.f3521b;
            if (ciVar2 != null) {
                str2 = ciVar2.f3433e;
            } else {
                str2 = (String) wf.m.F0(dcVar3.f3524e);
            }
            String str8 = str2;
            if (ciVar2 != null) {
                q7Var = ciVar2.f3434f;
            } else {
                dg.b bVar2 = q7.C;
                bVar2.getClass();
                bVar = new kotlin.jvm.internal.b(bVar2, 3);
                do {
                    if (bVar.hasNext()) {
                        next = null;
                        break;
                    }
                    next = bVar.next();
                } while (!sg.r.R(((q7) next).name(), (String) wf.m.F0(dcVar3.f3525f)));
                q7Var = (q7) next;
            }
            q7 q7Var2 = q7Var;
            if (ciVar2 != null) {
                str3 = ciVar2.f3435g;
                num = null;
            } else {
                str3 = null;
                num = null;
            }
            return new lf(dcVar3, new d9(new n6(this.f3873i, str4, str5, j, aVar2, str6, str7, str7, str8, q7Var2, str3, null, num, num, 2048), this, dcVar3, z8));
        }
        n5.y(obj);
        if (dcVar4.f3520a.f4717a != this.f3873i) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ci ciVarA = g().a(dcVar4);
        if (ciVarA == null) {
            throw new sc("NOT_VERIFIED", "This exact release has not passed McHost server testing.", uVar);
        }
        if (!z10 || !ciVarA.a(a())) {
            throw new sc("UNSUPPORTED", "The tested configuration is not available on this device.", uVar);
        }
        String strH = h(this, dcVar4, null, 2);
        if (strH != null) {
            throw new sc("UNSUPPORTED", strH, uVar);
        }
        jSONArray = new JSONArray();
        String str9 = dcVar4.f3521b;
        i9.a(str9);
        String strConcat = "https://api.modrinth.com/v2/version/".concat(str9);
        b9Var.f3291a = dcVar4;
        b9Var.f3292b = ciVarA;
        i9 i9Var2 = i9.f3974a;
        b9Var.f3293c = i9Var2;
        b9Var.f3294d = jSONArray;
        b9Var.f3295e = z10;
        b9Var.D = 1;
        Object objH = this.f3865a.h(strConcat, 8388608, b9Var);
        if (objH == aVar) {
            return aVar;
        }
        ciVar = ciVarA;
        obj = objH;
        i9Var = i9Var2;
        String string = jSONArray.put(new JSONObject((String) obj)).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        qj qjVar = dcVar4.f3520a;
        i9Var.getClass();
        dc dcVar6 = (dc) wf.m.E0(i9.b(string, qjVar));
        if (!kotlin.jvm.internal.m.a(dcVar6.j, dcVar4.j)) {
            throw new sc("RELEASE_CHANGED", "Release files changed. Reopen the release and review it.", uVar);
        }
        if (ciVar != null && !ciVar.b(dcVar6)) {
            throw new sc("RELEASE_CHANGED", "Release metadata no longer matches the tested version.", uVar);
        }
        String strH2 = h(this, dcVar6, null, 2);
        if (strH2 != null) {
            throw new sc("UNSUPPORTED", strH2, uVar);
        }
        ciVar2 = ciVar;
        dcVar2 = dcVar4;
        z8 = z10;
        dcVar3 = dcVar6;
        String str10 = dcVar2.f3522c;
        String str11 = dcVar2.f3523d;
        z zVar2 = dcVar2.j;
        long j10 = zVar2.f5397c;
        a aVar3 = new a("SHA-512", zVar2.f5398d, true);
        String str12 = dcVar2.f3520a.f4718b;
        String str13 = dcVar2.f3521b;
        if (ciVar2 != null) {
            str2 = ciVar2.f3433e;
        } else {
            str2 = (String) wf.m.F0(dcVar3.f3524e);
        }
        String str14 = str2;
        if (ciVar2 != null) {
            q7Var = ciVar2.f3434f;
        } else {
            dg.b bVar3 = q7.C;
            bVar3.getClass();
            bVar = new kotlin.jvm.internal.b(bVar3, 3);
            do {
                if (bVar.hasNext()) {
                    next = null;
                    break;
                }
                next = bVar.next();
            } while (!sg.r.R(((q7) next).name(), (String) wf.m.F0(dcVar3.f3525f)));
            q7Var = (q7) next;
        }
        q7 q7Var3 = q7Var;
        if (ciVar2 != null) {
            str3 = ciVar2.f3435g;
            num = null;
        } else {
            str3 = null;
            num = null;
        }
        return new lf(dcVar3, new d9(new n6(this.f3873i, str10, str11, j10, aVar3, str12, str13, str13, str14, q7Var3, str3, null, num, num, 2048), this, dcVar3, z8));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable j(cg.c cVar) {
        e9 e9Var;
        if (cVar instanceof e9) {
            e9Var = (e9) cVar;
            int i4 = e9Var.f3598c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e9Var.f3598c = i4 - Integer.MIN_VALUE;
            } else {
                e9Var = new e9(this, cVar);
            }
        } else {
            e9Var = new e9(this, cVar);
        }
        Object objK = e9Var.f3596a;
        bg.a aVar = bg.a.f2840a;
        int i10 = e9Var.f3598c;
        if (i10 == 0) {
            n5.y(objK);
            e9Var.f3598c = 1;
            objK = k(e9Var);
            if (objK == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objK);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objK).iterator();
        while (it.hasNext()) {
            String str = (String) wf.m.F0(((dc) it.next()).f3524e);
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002b, B:42:0x00a2, B:43:0x00b4, B:44:0x00c1, B:46:0x00c7, B:48:0x00d8, B:50:0x00de), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable k(cg.c cVar) {
        f9 f9Var;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        long j;
        ci ciVarA;
        if (cVar instanceof f9) {
            f9Var = (f9) cVar;
            int i10 = f9Var.f3687f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f9Var.f3687f = i10 - Integer.MIN_VALUE;
            } else {
                f9Var = new f9(this, cVar);
            }
        } else {
            f9Var = new f9(this, cVar);
        }
        Object obj = f9Var.f3685d;
        bg.a aVar = bg.a.f2840a;
        int i11 = f9Var.f3687f;
        ag.c cVar2 = null;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f3870f;
                f9Var.f3682a = mutex;
                i4 = 0;
                f9Var.f3683b = 0;
                f9Var.f3687f = 1;
                if (mutex.I(f9Var) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = f9Var.f3684c;
                mutex2 = f9Var.f3682a;
                try {
                    n5.y(obj);
                    this.f3871g = new vf.g(new Long(j), (List) obj);
                    List list = (List) obj;
                    i6 i6VarA = a();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        ciVarA = g().a((dc) obj2);
                        if (ciVarA == null && ciVarA.a(i6VarA)) {
                            arrayList.add(obj2);
                        }
                    }
                    mutex2.Q(null);
                    return arrayList;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = f9Var.f3683b;
            Mutex mutex3 = f9Var.f3682a;
            n5.y(obj);
            mutex = mutex3;
            long jCurrentTimeMillis = System.currentTimeMillis();
            vf.g gVar = this.f3871g;
            if (gVar != null) {
                long jLongValue = jCurrentTimeMillis - ((Number) gVar.f34445a).longValue();
                if (0 > jLongValue || jLongValue >= 120001) {
                    gVar = null;
                }
                if (gVar != null && (list = (List) gVar.f34446b) != null) {
                    mutex2 = mutex;
                }
                i6 i6VarA2 = a();
                ArrayList arrayList2 = new ArrayList();
                while (r2.hasNext()) {
                    ciVarA = g().a((dc) obj2);
                    if (ciVarA == null) {
                    }
                }
                mutex2.Q(null);
                return arrayList2;
            }
            a0.k kVar = new a0.k(this, cVar2, 18);
            f9Var.f3682a = mutex;
            f9Var.f3683b = i4;
            f9Var.f3684c = jCurrentTimeMillis;
            f9Var.f3687f = 2;
            Object objM = ug.e0.m(kVar, f9Var);
            if (objM != aVar) {
                mutex2 = mutex;
                obj = objM;
                j = jCurrentTimeMillis;
                this.f3871g = new vf.g(new Long(j), (List) obj);
                List list2 = (List) obj;
                i6 i6VarA3 = a();
                ArrayList arrayList3 = new ArrayList();
                while (r2.hasNext()) {
                    ciVarA = g().a((dc) obj2);
                    if (ciVarA == null) {
                    }
                }
                mutex2.Q(null);
                return arrayList3;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }
}
