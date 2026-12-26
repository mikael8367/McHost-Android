package cf;

import android.app.ActivityManager;
import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v2 implements m6 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f5054h = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List f5055i = th.F("config", "defaultconfigs", "kubejs", "scripts", "serverconfig", "global_data_packs", "global_resource_packs", "datapacks", "server.properties", "server-icon.png", "ops.json", "whitelist.json");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f5056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dj f5057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fe f5058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k9.e f5059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z6 f5060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f5061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u8 f5062g;

    public v2(w1 api, dj djVar, fe feVar, k9.e eVar, z6 z6Var, Context context) {
        kotlin.jvm.internal.m.f(api, "api");
        kotlin.jvm.internal.m.f(context, "context");
        this.f5056a = api;
        this.f5057b = djVar;
        this.f5058c = feVar;
        this.f5059d = eVar;
        this.f5060e = z6Var;
        this.f5061f = context;
        this.f5062g = u8.f4991a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0206  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0144  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
    public static final Object a(v2 v2Var, File extracted, h0 h0Var, kg.h hVar, cg.c cVar) throws Exception {
        q2 q2Var;
        File file;
        Context context;
        String str;
        String str2;
        Object obj;
        Object l10;
        Object l11;
        kg.h hVar2;
        File file2;
        String str3;
        Object objI;
        File file3;
        File file4;
        File file5;
        File file6;
        w2 w2VarT;
        bf.i3 i3Var;
        File file7;
        w2 w2Var;
        kg.h hVar3;
        File file8;
        File file9;
        Object objG;
        File file10;
        h0 h0Var2 = h0Var;
        if (cVar instanceof q2) {
            q2Var = (q2) cVar;
            int i4 = q2Var.F;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q2Var.F = i4 - Integer.MIN_VALUE;
            } else {
                q2Var = new q2(v2Var, cVar);
            }
        } else {
            q2Var = new q2(v2Var, cVar);
        }
        q2 q2Var2 = q2Var;
        Object obj2 = q2Var2.D;
        Object obj3 = bg.a.f2840a;
        int i10 = q2Var2.F;
        try {
            if (i10 == 0) {
                n5.y(obj2);
                try {
                    return d.A0(extracted);
                } catch (sc e10) {
                    if (!kotlin.jvm.internal.m.a(e10.f4845a, "UNSUPPORTED_FORMAT")) {
                        throw e10;
                    }
                    kotlin.jvm.internal.m.f(extracted, "extracted");
                    File fileY = d.y(extracted);
                    if (new File(fileY, "mods").isDirectory()) {
                        file = null;
                    } else {
                        File[] fileArrListFiles = fileY.listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        ArrayList arrayList = new ArrayList();
                        for (File file11 : fileArrListFiles) {
                            if (file11.isFile() && hg.l.v(file11).equalsIgnoreCase("zip")) {
                                arrayList.add(file11);
                            }
                        }
                        File file12 = (File) wf.m.F0(arrayList);
                        if (file12 != null) {
                            long length = file12.length();
                            if (1 > length || length >= 2147483649L) {
                                file = null;
                            } else {
                                file = file12;
                            }
                        } else {
                            file = null;
                        }
                    }
                    if (file != null) {
                        File file13 = new File(extracted.getParentFile(), "cf-nested");
                        hg.l.u(file13);
                        d.s(file, file13, null, false, null, 44);
                        file.delete();
                        try {
                            return d.A0(file13);
                        } catch (sc e11) {
                            if (!kotlin.jvm.internal.m.a(e11.f4845a, "UNSUPPORTED_FORMAT")) {
                                throw e11;
                            }
                            d.g(file13, extracted);
                            hg.l.u(file13);
                            if (h0Var2.f3838h != null) {
                                throw e10;
                            }
                            context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.cf_mods_from_client);
                                } catch (Throwable th2) {
                                    objI = n5.i(th2);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str = (String) objI;
                                if (str == null) {
                                    str = "The server pack has no mods, so McHost builds the server from the pack's mod list.";
                                }
                            } else {
                                str = "The server pack has no mods, so McHost builds the server from the pack's mod list.";
                            }
                            str2 = str;
                            obj = tc.C;
                            l10 = new Long(0L);
                            l11 = new Long(h0Var2.f3836f);
                            q2Var2.f4653a = extracted;
                            q2Var2.f4654b = h0Var2;
                            q2Var2.f4655c = hVar;
                            q2Var2.f4656d = str2;
                            q2Var2.F = 1;
                            if (hVar.a(obj, l10, l11, str2, q2Var2) == obj3) {
                                return obj3;
                            }
                            hVar2 = hVar;
                            file2 = extracted;
                            str3 = str2;
                            file3 = new File(file2.getParentFile(), "cf-client.zip");
                            file4 = new File(file2.getParentFile(), "cf-client");
                            file3.delete();
                            hg.l.u(file4);
                            w2VarT = d.T(h0Var2);
                            t7 t7Var = t7.f4907a;
                            i3Var = new bf.i3(file3, v2Var, w2VarT, hVar2, str3, (ag.c) null);
                            q2Var2.f4653a = file2;
                            q2Var2.f4654b = null;
                            q2Var2.f4655c = hVar2;
                            q2Var2.f4656d = null;
                            q2Var2.f4657e = file3;
                            q2Var2.f4658f = file4;
                            q2Var2.C = w2VarT;
                            q2Var2.F = 2;
                            if (t7.f4907a.a(t7.f4908b, i3Var, q2Var2) == obj3) {
                                return obj3;
                            }
                            file7 = file3;
                            w2Var = w2VarT;
                            hVar3 = hVar2;
                            file8 = file2;
                            file9 = file4;
                            v6.a.u(file7, w2Var);
                            d.s(file7, file9, null, false, null, 44);
                            file7.delete();
                            File file14 = new File(file8.getParentFile(), "cf-server");
                            q2Var2.f4653a = file8;
                            q2Var2.f4654b = null;
                            q2Var2.f4655c = null;
                            q2Var2.f4656d = null;
                            q2Var2.f4657e = file7;
                            q2Var2.f4658f = file9;
                            q2Var2.C = null;
                            q2Var2.F = 3;
                            objG = v2Var.g(file9, hVar3, file14, q2Var2);
                            if (objG == obj3) {
                                return obj3;
                            }
                            file5 = file7;
                            file10 = file8;
                            obj2 = objG;
                            file6 = file9;
                            File file15 = (File) obj2;
                            d.g(file10, file15);
                            file5.delete();
                            hg.l.u(file6);
                            return file15;
                        }
                    }
                    if (h0Var2.f3838h != null) {
                        throw e10;
                    }
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_mods_from_client);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "The server pack has no mods, so McHost builds the server from the pack's mod list.";
                        }
                    } else {
                        str = "The server pack has no mods, so McHost builds the server from the pack's mod list.";
                    }
                    str2 = str;
                    obj = tc.C;
                    l10 = new Long(0L);
                    l11 = new Long(h0Var2.f3836f);
                    q2Var2.f4653a = extracted;
                    q2Var2.f4654b = h0Var2;
                    q2Var2.f4655c = hVar;
                    q2Var2.f4656d = str2;
                    q2Var2.F = 1;
                    if (hVar.a(obj, l10, l11, str2, q2Var2) == obj3) {
                        return obj3;
                    }
                    hVar2 = hVar;
                    file2 = extracted;
                    str3 = str2;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        file6 = q2Var2.f4658f;
                        file5 = q2Var2.f4657e;
                        file10 = q2Var2.f4653a;
                        try {
                            n5.y(obj2);
                            File file16 = (File) obj2;
                            d.g(file10, file16);
                            file5.delete();
                            hg.l.u(file6);
                            return file16;
                        } catch (Throwable th3) {
                            th = th3;
                            file5.delete();
                            hg.l.u(file6);
                            throw th;
                        }
                    }
                    w2Var = q2Var2.C;
                    File file17 = q2Var2.f4658f;
                    File file18 = q2Var2.f4657e;
                    kg.h hVar4 = q2Var2.f4655c;
                    File file19 = q2Var2.f4653a;
                    try {
                        n5.y(obj2);
                        file9 = file17;
                        file7 = file18;
                        hVar3 = hVar4;
                        file8 = file19;
                        try {
                            v6.a.u(file7, w2Var);
                            d.s(file7, file9, null, false, null, 44);
                            file7.delete();
                            File file110 = new File(file8.getParentFile(), "cf-server");
                            q2Var2.f4653a = file8;
                            q2Var2.f4654b = null;
                            q2Var2.f4655c = null;
                            q2Var2.f4656d = null;
                            q2Var2.f4657e = file7;
                            q2Var2.f4658f = file9;
                            q2Var2.C = null;
                            q2Var2.F = 3;
                            objG = v2Var.g(file9, hVar3, file110, q2Var2);
                            if (objG == obj3) {
                                return obj3;
                            }
                            file5 = file7;
                            file10 = file8;
                            obj2 = objG;
                            file6 = file9;
                            File file111 = (File) obj2;
                            d.g(file10, file111);
                            file5.delete();
                            hg.l.u(file6);
                            return file111;
                        } catch (Throwable th4) {
                            th = th4;
                            file5 = file7;
                            file6 = file9;
                            file5.delete();
                            hg.l.u(file6);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        file6 = file17;
                        file5 = file18;
                        file5.delete();
                        hg.l.u(file6);
                        throw th;
                    }
                }
                String str4 = q2Var2.f4656d;
                kg.h hVar5 = q2Var2.f4655c;
                h0 h0Var3 = q2Var2.f4654b;
                File file20 = q2Var2.f4653a;
                n5.y(obj2);
                hVar2 = hVar5;
                h0Var2 = h0Var3;
                file2 = file20;
                str3 = str4;
            }
            w2VarT = d.T(h0Var2);
            t7 t7Var2 = t7.f4907a;
            i3Var = new bf.i3(file3, v2Var, w2VarT, hVar2, str3, (ag.c) null);
            q2Var2.f4653a = file2;
            q2Var2.f4654b = null;
            q2Var2.f4655c = hVar2;
            q2Var2.f4656d = null;
            q2Var2.f4657e = file3;
            q2Var2.f4658f = file4;
            q2Var2.C = w2VarT;
            q2Var2.F = 2;
            if (t7.f4907a.a(t7.f4908b, i3Var, q2Var2) == obj3) {
                return obj3;
            }
            file7 = file3;
            w2Var = w2VarT;
            hVar3 = hVar2;
            file8 = file2;
            file9 = file4;
            v6.a.u(file7, w2Var);
            d.s(file7, file9, null, false, null, 44);
            file7.delete();
            File file112 = new File(file8.getParentFile(), "cf-server");
            q2Var2.f4653a = file8;
            q2Var2.f4654b = null;
            q2Var2.f4655c = null;
            q2Var2.f4656d = null;
            q2Var2.f4657e = file7;
            q2Var2.f4658f = file9;
            q2Var2.C = null;
            q2Var2.F = 3;
            objG = v2Var.g(file9, hVar3, file112, q2Var2);
            if (objG == obj3) {
                return obj3;
            }
            file5 = file7;
            file10 = file8;
            obj2 = objG;
            file6 = file9;
            File file113 = (File) obj2;
            d.g(file10, file113);
            file5.delete();
            hg.l.u(file6);
            return file113;
        } catch (Throwable th6) {
            th = th6;
            file5 = file3;
            file6 = file4;
            file5.delete();
            hg.l.u(file6);
            throw th;
        }
        file3 = new File(file2.getParentFile(), "cf-client.zip");
        file4 = new File(file2.getParentFile(), "cf-client");
        file3.delete();
        hg.l.u(file4);
    }

    public static final z1 h(Map map, h0 h0Var) {
        String str = h0Var.f3837g;
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        return (z1) map.get(lowerCase);
    }

    @Override // cf.m6
    public final bf b() {
        h1 h1Var = w1.f5136d;
        return sg.r.Y("https://api.mchostapp.com/curseforge", "https://", false) ? bf.f3311a : bf.f3312b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Iterable, java.lang.Object] */
    @Override // cf.m6
    public final Object c(qj qjVar, cg.c cVar) {
        k2 k2Var;
        qj project;
        d dVar;
        if (cVar instanceof k2) {
            k2Var = (k2) cVar;
            int i4 = k2Var.f4116e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k2Var.f4116e = i4 - Integer.MIN_VALUE;
            } else {
                k2Var = new k2(this, cVar);
            }
        } else {
            k2Var = new k2(this, cVar);
        }
        k2 k2Var2 = k2Var;
        Object obj = k2Var2.f4114c;
        bg.a aVar = bg.a.f2840a;
        int i10 = k2Var2.f4116e;
        if (i10 == 0) {
            n5.y(obj);
            if (qjVar.f4717a != this.f5062g) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long j = Long.parseLong(qjVar.f4718b);
            k2Var2.f4112a = qjVar;
            d dVar2 = f5054h;
            k2Var2.f4113b = dVar2;
            k2Var2.f4116e = 1;
            Serializable serializableG = w1.g(this.f5056a, j, null, k2Var2, 6);
            if (serializableG == aVar) {
                return aVar;
            }
            project = qjVar;
            dVar = dVar2;
            obj = serializableG;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = k2Var2.f4113b;
            qj qjVar2 = k2Var2.f4112a;
            n5.y(obj);
            project = qjVar2;
        }
        List files = (List) obj;
        dVar.getClass();
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(project, "project");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : files) {
            h0 h0Var = (h0) obj2;
            if (h0Var.f3835e == 1 && !h0Var.f3841l && h0Var.f3842m) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj3 = arrayList.get(i11);
            i11++;
            h0 h0Var2 = (h0) obj3;
            long j10 = h0Var2.f3831a;
            String str = h0Var2.f3834d;
            ?? r11 = h0Var2.f3839i;
            String str2 = h0Var2.f3833c;
            String strValueOf = String.valueOf(j10);
            String str3 = sg.k.s0(str2) ? str : str2;
            String str4 = sg.k.s0(str2) ? str : str2;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : r11) {
                String str5 = (String) obj4;
                ArrayList arrayList4 = arrayList;
                if (x8.b.g("[0-9]+(\\.[0-9]+){1,2}", "compile(...)", str5, "input", str5)) {
                    arrayList3.add(obj4);
                }
                arrayList = arrayList4;
            }
            ArrayList arrayList5 = arrayList;
            ArrayList arrayList6 = new ArrayList(wf.n.T(r11, 10));
            Iterator it = r11.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                arrayList6.add(lowerCase);
            }
            ArrayList arrayList7 = new ArrayList();
            int size2 = arrayList6.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj5 = arrayList6.get(i12);
                i12++;
                ArrayList arrayList8 = arrayList6;
                int i13 = size;
                int i14 = size2;
                if (wf.l.W(new String[]{"forge", "neoforge", "fabric", "quilt"}).contains((String) obj5)) {
                    arrayList7.add(obj5);
                }
                arrayList6 = arrayList8;
                size2 = i14;
                size = i13;
            }
            int i15 = size;
            String str6 = h0Var2.f3843n;
            String str7 = h0Var2.f3838h;
            if (str7 == null) {
                str7 = "";
            }
            z zVar = new z(h0Var2.f3836f, str7, str, "");
            Long l10 = h0Var2.f3840k;
            arrayList2.add(new dc(project, strValueOf, str3, str4, arrayList3, arrayList7, BuildConfig.BUILD_TYPE, str6, "server", zVar, l10 != null ? String.valueOf(l10.longValue()) : null, 1024));
            arrayList = arrayList5;
            size = i15;
        }
        return wf.m.H0(arrayList2, new b(6));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e2, code lost:
    
        if (r15 == r0) goto L68;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cf.m6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(cf.c0 r14, ag.c r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.v2.d(cf.c0, ag.c):java.lang.Object");
    }

    @Override // cf.m6
    public final Object e(dc dcVar, gf.k kVar) {
        return i(dcVar, null, kVar);
    }

    @Override // cf.m6
    public final u8 f() {
        return this.f5062g;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x049a  */
    /* JADX WARN: Code duplicated, block: B:65:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v69, types: [cf.c2, cf.h0, dh.h, java.io.File, java.io.Serializable, java.lang.Object, java.util.Collection, java.util.List, java.util.Map, kg.h] */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x0800 -> B:436:0x0811). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x086b -> B:177:0x0882). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:248:0x0b29 -> B:249:0x0b3f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:269:0x0bea -> B:508:0x0bf1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:311:0x0cf1 -> B:249:0x0b3f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x04d3 -> B:66:0x04dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x05d5 -> B:82:0x05df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(java.io.File r45, kg.h r46, java.io.File r47, cg.c r48) {
        /*
            Method dump skipped, instruction units count: 4382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.v2.g(java.io.File, kg.h, java.io.File, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0250  */
    /* JADX WARN: Code duplicated, block: B:102:0x0252  */
    /* JADX WARN: Code duplicated, block: B:104:0x0255  */
    /* JADX WARN: Code duplicated, block: B:105:0x025a  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:123:0x0301  */
    /* JADX WARN: Code duplicated, block: B:128:0x0333 A[Catch: Exception -> 0x0385, sc -> 0x0389, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0353 A[Catch: Exception -> 0x0385, sc -> 0x0389, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0379 A[Catch: Exception -> 0x0385, sc -> 0x0389, LOOP:0: B:131:0x0375->B:133:0x0379, LOOP_END, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0396 A[Catch: Exception -> 0x0385, sc -> 0x0389, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c9 A[Catch: Exception -> 0x0385, sc -> 0x0389, TRY_ENTER, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x03f4 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0401 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0408 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0415 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x041c A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0428 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x042f A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x045b A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0472 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0480  */
    /* JADX WARN: Code duplicated, block: B:181:0x0488  */
    /* JADX WARN: Code duplicated, block: B:185:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:187:0x04b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x0520  */
    /* JADX WARN: Code duplicated, block: B:227:0x0528  */
    /* JADX WARN: Code duplicated, block: B:230:0x054c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0564  */
    /* JADX WARN: Code duplicated, block: B:234:0x056d  */
    /* JADX WARN: Code duplicated, block: B:237:0x058e  */
    /* JADX WARN: Code duplicated, block: B:239:0x0597  */
    /* JADX WARN: Code duplicated, block: B:242:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:244:0x05a8 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TRY_ENTER, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x05b0 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x05ba A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x05c4 A[Catch: sc -> 0x0389, Exception -> 0x05d2, TryCatch #3 {sc -> 0x0389, blocks: (B:124:0x0317, B:126:0x031d, B:128:0x0333, B:130:0x0353, B:131:0x0375, B:133:0x0379, B:137:0x038c, B:139:0x0396, B:148:0x03c3, B:151:0x03c9, B:154:0x03d8, B:156:0x03e0, B:157:0x03e3, B:158:0x03e4, B:160:0x03f4, B:172:0x043b, B:174:0x045b, B:176:0x0472, B:182:0x048a, B:244:0x05a8, B:245:0x05af, B:162:0x0401, B:164:0x0408, B:166:0x0415, B:168:0x041c, B:169:0x0428, B:171:0x042f, B:246:0x05b0, B:247:0x05b9, B:248:0x05ba, B:249:0x05c3, B:250:0x05c4, B:251:0x05cd), top: B:301:0x0317 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x05df  */
    /* JADX WARN: Code duplicated, block: B:258:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:265:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:266:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:269:0x0600  */
    /* JADX WARN: Code duplicated, block: B:272:0x0606  */
    /* JADX WARN: Code duplicated, block: B:274:0x060e  */
    /* JADX WARN: Code duplicated, block: B:281:0x061f  */
    /* JADX WARN: Code duplicated, block: B:282:0x0621  */
    /* JADX WARN: Code duplicated, block: B:286:0x0627  */
    /* JADX WARN: Code duplicated, block: B:288:0x062b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0110  */
    /* JADX WARN: Code duplicated, block: B:311:0x03be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x011f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0143  */
    /* JADX WARN: Code duplicated, block: B:36:0x0152  */
    /* JADX WARN: Code duplicated, block: B:39:0x0164  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01db  */
    /* JADX WARN: Code duplicated, block: B:66:0x01de  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x023c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:99:0x024d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.String] */
    public final Object i(dc dcVar, File file, cg.c cVar) throws Exception {
        l2 l2Var;
        Object obj;
        long j;
        File file2;
        long j10;
        k0 k0Var;
        Object objE;
        dc dcVar2;
        k0 k0Var2;
        File file3;
        long j11;
        long j12;
        h0 h0Var;
        Long l10;
        h0 h0Var2;
        long j13;
        File file4;
        dc dcVar3;
        long j14;
        k0 k0Var3;
        h0 h0Var3;
        long j15;
        long j16;
        Object objE2;
        k0 k0Var4;
        h0 h0Var4;
        File file5;
        String str;
        h0 h0Var5;
        h0 h0Var6;
        boolean z2;
        int i4;
        h0 h0Var7;
        w1 w1Var;
        String str2;
        Context context;
        String str3;
        Object objI;
        Object obj2;
        String str4;
        long j17;
        h0 h0Var8;
        int i10;
        Object objA;
        h0 h0Var9;
        long j18;
        long j19;
        dc dcVar4;
        h0 h0Var10;
        boolean zR;
        Object objI2;
        String str5;
        byte[] bArr;
        File file6;
        Context context2;
        String str6;
        Object objI3;
        Object obj3;
        int i11;
        long j20;
        long j21;
        String str7;
        ?? r7;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String string;
        Pattern patternCompile;
        JSONArray jSONArray;
        ArrayList arrayList;
        dc dcVar5;
        pg.f it;
        int size;
        boolean z8;
        int i12;
        Object obj4;
        JSONObject jSONObject3;
        wf.u uVar;
        String string2;
        vf.g gVar;
        vf.g gVar2;
        q7 q7Var;
        String input;
        Pattern patternCompile2;
        JSONObject jSONObjectOptJSONObject;
        Integer num;
        j0 j0Var;
        String strA;
        h0 h0Var11;
        String str8;
        String strValueOf;
        boolean z10;
        String str9;
        Object objI4;
        int iOptInt;
        Object obj5;
        dc dcVar6 = dcVar;
        wf.u uVar2 = wf.u.f35061a;
        if (cVar instanceof l2) {
            l2Var = (l2) cVar;
            int i13 = l2Var.H;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                l2Var.H = i13 - Integer.MIN_VALUE;
            } else {
                l2Var = new l2(this, cVar);
            }
        } else {
            l2Var = new l2(this, cVar);
        }
        l2 l2Var2 = l2Var;
        Object obj6 = l2Var2.F;
        bg.a aVar = bg.a.f2840a;
        String str10 = "Failed requirement.";
        switch (l2Var2.H) {
            case 0:
                n5.y(obj6);
                qj qjVar = dcVar6.f3520a;
                if (qjVar.f4717a != this.f5062g) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                long j22 = Long.parseLong(qjVar.f4718b);
                long j23 = Long.parseLong(dcVar6.f3521b);
                w1 w1Var2 = this.f5056a;
                l2Var2.f4194a = dcVar6;
                l2Var2.f4195b = file;
                l2Var2.C = j22;
                l2Var2.D = j23;
                l2Var2.H = 1;
                Object objK = w1Var2.k(j22, l2Var2);
                if (objK != aVar) {
                    obj = objK;
                    j = j22;
                    file2 = file;
                    j10 = j23;
                    k0Var = (k0) obj;
                    w1 w1Var3 = this.f5056a;
                    l2Var2.f4194a = dcVar6;
                    l2Var2.f4195b = file2;
                    l2Var2.f4196c = k0Var;
                    l2Var2.C = j;
                    l2Var2.D = j10;
                    l2Var2.H = 2;
                    objE = w1Var3.e(j, j10, l2Var2);
                    if (objE != aVar) {
                        dcVar2 = dcVar6;
                        k0Var2 = k0Var;
                        file3 = file2;
                        obj6 = objE;
                        j11 = j;
                        j12 = j10;
                        h0Var = (h0) obj6;
                        l10 = h0Var.f3840k;
                        if (l10 == null) {
                            h0Var2 = h0Var;
                            j13 = j11;
                            file4 = file3;
                            dcVar3 = dcVar2;
                            j14 = j12;
                            k0Var3 = k0Var2;
                            h0Var3 = null;
                            if (h0Var2.f3832b == j13) {
                            }
                            throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                        }
                        long jLongValue = l10.longValue();
                        w1 w1Var4 = this.f5056a;
                        l2Var2.f4194a = dcVar2;
                        l2Var2.f4195b = file3;
                        l2Var2.f4196c = k0Var2;
                        l2Var2.f4197d = h0Var;
                        l2Var2.C = j11;
                        l2Var2.D = j12;
                        l2Var2.H = 3;
                        j15 = j12;
                        j16 = j11;
                        objE2 = w1Var4.e(j16, jLongValue, l2Var2);
                        if (objE2 != aVar) {
                            k0Var4 = k0Var2;
                            h0Var4 = h0Var;
                            obj6 = objE2;
                            j13 = j16;
                            j14 = j15;
                            file4 = file3;
                            dcVar3 = dcVar2;
                            k0Var3 = k0Var4;
                            h0Var2 = h0Var4;
                            h0Var3 = (h0) obj6;
                            if (h0Var2.f3832b == j13 || h0Var2.f3841l) {
                                throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                            }
                            if (file4 != null) {
                                bh.e eVar = ug.p0.f33590a;
                                bh.d dVar = bh.d.f2868b;
                                File file7 = file4;
                                o2 o2Var = new o2(file7, null, 0);
                                l2Var2.f4194a = dcVar3;
                                l2Var2.f4195b = file7;
                                l2Var2.f4196c = k0Var3;
                                l2Var2.f4197d = h0Var2;
                                l2Var2.f4198e = h0Var3;
                                l2Var2.C = j13;
                                l2Var2.D = j14;
                                l2Var2.H = 4;
                                Object objP = ug.e0.P(dVar, o2Var, l2Var2);
                                if (objP != aVar) {
                                    file5 = file7;
                                    obj6 = objP;
                                    str = (String) obj6;
                                }
                            } else {
                                str10 = "Failed requirement.";
                                file5 = file4;
                                str = null;
                            }
                            h0Var5 = h0Var2;
                            h0Var6 = h0Var3;
                            if (file5 == null && !sg.r.R(h0Var5.f3837g, str) && (h0Var6 == null || !sg.r.R(h0Var6.f3837g, str) || h0Var5.f3838h == null)) {
                                throw new sc("MANUAL_MISMATCH", qf.c.b(new Object[]{h0Var5.f3834d}, R.string.mp_manual_mismatch, "This is not the file of this release. Download “%1$s” on CurseForge."), uVar2);
                            }
                            if (!k0Var3.j) {
                                if (h0Var5.f3838h == null) {
                                    if (h0Var6 != null) {
                                        str5 = h0Var6.f3838h;
                                    } else {
                                        str5 = null;
                                    }
                                    z2 = str5 == null;
                                }
                            }
                            String str11 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                            boolean z11 = z2;
                            if (file5 != null && z11) {
                                Context context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    try {
                                        objI2 = context3.getString(R.string.cf_dist_off_pack);
                                    } catch (Throwable th2) {
                                        objI2 = n5.i(th2);
                                    }
                                    String str12 = (String) (objI2 instanceof vf.h ? null : objI2);
                                    if (str12 != null) {
                                        str11 = str12;
                                    }
                                    break;
                                }
                                throw new sc("DISTRIBUTION_DISABLED", str11, wf.z.p0(new vf.g("fileName", sg.k.T0(200, h0Var5.f3834d)), new vf.g("fileId", String.valueOf(h0Var5.f3831a))));
                            }
                            if (h0Var6 == null) {
                                i4 = 0;
                            } else {
                                if (file5 != null) {
                                    zR = sg.r.R(h0Var6.f3837g, str);
                                } else if (h0Var6.f3838h != null || h0Var5.f3838h == null) {
                                    zR = false;
                                } else {
                                    zR = true;
                                }
                                if (zR) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                            }
                            if (i4 != 0) {
                                kotlin.jvm.internal.m.c(h0Var6);
                                h0Var7 = h0Var6;
                            } else {
                                h0Var7 = h0Var5;
                            }
                            if (file5 == null && i4 == 0) {
                                bh.e eVar2 = ug.p0.f33590a;
                                bh.d dVar2 = bh.d.f2868b;
                                af.w wVar = new af.w(this, file5, (ag.c) null, 4);
                                l2Var2.f4194a = dcVar3;
                                l2Var2.f4195b = file5;
                                l2Var2.f4196c = k0Var3;
                                l2Var2.f4197d = h0Var5;
                                l2Var2.f4198e = h0Var6;
                                l2Var2.f4199f = h0Var7;
                                l2Var2.C = j13;
                                l2Var2.D = j14;
                                l2Var2.E = i4;
                                l2Var2.H = 5;
                                Object objP2 = ug.e0.P(dVar2, wVar, l2Var2);
                                if (objP2 == aVar) {
                                    return aVar;
                                }
                                dc dcVar7 = dcVar3;
                                h0Var10 = h0Var5;
                                obj6 = objP2;
                                dcVar4 = dcVar7;
                                bArr = (byte[]) obj6;
                                file6 = file5;
                                if (bArr == null) {
                                    wf.u uVar3 = uVar2;
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        objI3 = context2.getString(R.string.cf_m_damaged);
                                        if (objI3 instanceof vf.h) {
                                            obj3 = null;
                                        } else {
                                            obj3 = objI3;
                                        }
                                        str6 = (String) obj3;
                                        if (str6 == null) {
                                            str6 = "The CurseForge pack file is damaged or unsupported.";
                                        }
                                    } else {
                                        str6 = "The CurseForge pack file is damaged or unsupported.";
                                    }
                                    throw new sc("INVALID_MANIFEST", str6, uVar3);
                                }
                                i11 = i4;
                                j20 = j14;
                                j21 = j13;
                                str7 = "INVALID_MANIFEST";
                                jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                                r7 = "minecraftModpack";
                                if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                                    throw new IllegalArgumentException(str10);
                                }
                                jSONObject2 = jSONObject.getJSONObject("minecraft");
                                string = jSONObject2.getString("version");
                                kotlin.jvm.internal.m.c(string);
                                patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
                                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                if (!patternCompile.matcher(string).matches()) {
                                    throw new IllegalArgumentException(str10);
                                }
                                jSONArray = jSONObject2.getJSONArray("modLoaders");
                                pg.g gVarL = l3.L(0, jSONArray.length());
                                dcVar5 = dcVar4;
                                arrayList = new ArrayList(wf.n.T(gVarL, 10));
                                it = gVarL.iterator();
                                while (it.f29952c) {
                                    arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                                }
                                size = arrayList.size();
                                z8 = false;
                                i12 = 0;
                                obj4 = null;
                                while (true) {
                                    if (i12 < size) {
                                        obj5 = arrayList.get(i12);
                                        i12++;
                                        size = size;
                                        arrayList = arrayList;
                                        if (((JSONObject) obj5).optBoolean("primary")) {
                                            if (!z8) {
                                                obj4 = obj5;
                                                z8 = true;
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList;
                                        if (!z8) {
                                        }
                                    }
                                    obj4 = null;
                                }
                                jSONObject3 = (JSONObject) obj4;
                                if (jSONObject3 != null) {
                                }
                                uVar = uVar2;
                                string2 = jSONObject3.getString("id");
                                kotlin.jvm.internal.m.c(string2);
                                if (sg.r.Y(string2, "neoforge-", false)) {
                                    gVar = new vf.g(q7.f4672a, sg.k.B0(string2, "neoforge-"));
                                } else {
                                    if (!sg.r.Y(string2, "forge-", false)) {
                                        if (sg.r.Y(string2, "fabric-", false)) {
                                            gVar2 = new vf.g(q7.f4674c, sg.k.B0(string2, "fabric-"));
                                        } else {
                                            if (!sg.r.Y(string2, "quilt-", false)) {
                                                throw new sc("UNSUPPORTED", s5.r.i(), uVar);
                                            }
                                            gVar = new vf.g(q7.f4675d, sg.k.B0(string2, "quilt-"));
                                        }
                                        q7Var = (q7) gVar.f34445a;
                                        input = (String) gVar.f34446b;
                                        patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                        kotlin.jvm.internal.m.f(input, "input");
                                        if (patternCompile2.matcher(input).matches()) {
                                            throw new IllegalArgumentException(str10);
                                        }
                                        String strOptString = jSONObject.optString(MediationMetaData.KEY_NAME);
                                        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                                        String strT0 = sg.k.T0(120, strOptString);
                                        jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                                        if (jSONObjectOptJSONObject != null) {
                                            iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                                            Integer numValueOf = Integer.valueOf(iOptInt);
                                            if (512 <= iOptInt) {
                                                num = null;
                                            } else {
                                                num = null;
                                            }
                                        } else {
                                            num = null;
                                        }
                                        j0Var = new j0(strT0, string, q7Var, input, num);
                                        strA = new fe(this.f5061f).f().a(q7Var, string, input);
                                        if (strA == null) {
                                            throw new sc("UNSUPPORTED", strA, uVar);
                                        }
                                        w2 w2VarT = d.T(h0Var7);
                                        if (i11 == 0) {
                                        }
                                        vf.g gVarD = v6.a.d(w2VarT);
                                        String str13 = (String) gVarD.f34445a;
                                        String str14 = (String) gVarD.f34446b;
                                        u8 u8Var = this.f5062g;
                                        String strT1 = sg.k.T0(120, k0Var3.f4096c);
                                        h0Var11 = h0Var10;
                                        str8 = h0Var11.f3833c;
                                        if (sg.k.s0(str8)) {
                                            str8 = h0Var11.f3834d;
                                        }
                                        String strT2 = sg.k.T0(120, str8);
                                        long j24 = h0Var7.f3836f;
                                        a aVar2 = new a(str13, str14, true);
                                        String strValueOf2 = String.valueOf(j21);
                                        String strValueOf3 = String.valueOf(j20);
                                        if (h0Var6 != null) {
                                            strValueOf = String.valueOf(h0Var6.f3831a);
                                        } else {
                                            strValueOf = null;
                                        }
                                        n6 n6Var = new n6(u8Var, strT1, strT2, j24, aVar2, strValueOf2, strValueOf3, strValueOf, string, q7Var, input, num, null, null, 12288);
                                        if (i11 != 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        return new lf(dcVar5, new n2(n6Var, file6, this, w2VarT, z10, h0Var11, j0Var));
                                    }
                                    gVar2 = new vf.g(q7.f4673b, sg.k.B0(string2, "forge-"));
                                    gVar = gVar2;
                                }
                                q7Var = (q7) gVar.f34445a;
                                input = (String) gVar.f34446b;
                                patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                kotlin.jvm.internal.m.f(input, "input");
                                if (patternCompile2.matcher(input).matches()) {
                                    throw new IllegalArgumentException(str10);
                                }
                                String strOptString2 = jSONObject.optString(MediationMetaData.KEY_NAME);
                                kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                                String strT3 = sg.k.T0(120, strOptString2);
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                                if (jSONObjectOptJSONObject != null) {
                                    iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                                    Integer numValueOf2 = Integer.valueOf(iOptInt);
                                    if (512 <= iOptInt) {
                                        num = null;
                                    } else {
                                        num = null;
                                    }
                                } else {
                                    num = null;
                                }
                                j0Var = new j0(strT3, string, q7Var, input, num);
                                strA = new fe(this.f5061f).f().a(q7Var, string, input);
                                if (strA == null) {
                                    throw new sc("UNSUPPORTED", strA, uVar);
                                }
                                w2 w2VarT2 = d.T(h0Var7);
                                if (i11 == 0) {
                                }
                                vf.g gVarD2 = v6.a.d(w2VarT2);
                                String str15 = (String) gVarD2.f34445a;
                                String str16 = (String) gVarD2.f34446b;
                                u8 u8Var2 = this.f5062g;
                                String strT4 = sg.k.T0(120, k0Var3.f4096c);
                                h0Var11 = h0Var10;
                                str8 = h0Var11.f3833c;
                                if (sg.k.s0(str8)) {
                                    str8 = h0Var11.f3834d;
                                }
                                String strT5 = sg.k.T0(120, str8);
                                long j25 = h0Var7.f3836f;
                                a aVar3 = new a(str15, str16, true);
                                String strValueOf4 = String.valueOf(j21);
                                String strValueOf5 = String.valueOf(j20);
                                if (h0Var6 != null) {
                                    strValueOf = String.valueOf(h0Var6.f3831a);
                                } else {
                                    strValueOf = null;
                                }
                                n6 n6Var2 = new n6(u8Var2, strT4, strT5, j25, aVar3, strValueOf4, strValueOf5, strValueOf, string, q7Var, input, num, null, null, 12288);
                                if (i11 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                return new lf(dcVar5, new n2(n6Var2, file6, this, w2VarT2, z10, h0Var11, j0Var));
                                throw new sc(str7, s5.r.i(), r7);
                            }
                            uVar2 = uVar2;
                            w1Var = this.f5056a;
                            str2 = h0Var5.f3838h;
                            if (str2 != null) {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI = context.getString(R.string.cf_dist_off_pack);
                                    } catch (Throwable th3) {
                                        objI = n5.i(th3);
                                    }
                                    if (objI instanceof vf.h) {
                                        obj2 = null;
                                    } else {
                                        obj2 = objI;
                                    }
                                    str4 = (String) obj2;
                                    if (str4 == null) {
                                        str3 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                                    } else {
                                        str3 = str4;
                                    }
                                    break;
                                } else {
                                    str3 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                                }
                                throw new sc("DISTRIBUTION_DISABLED", str3, uVar2);
                            }
                            j17 = j14;
                            long j26 = h0Var5.f3836f;
                            l2Var2.f4194a = dcVar3;
                            l2Var2.f4195b = file5;
                            l2Var2.f4196c = k0Var3;
                            l2Var2.f4197d = h0Var5;
                            l2Var2.f4198e = h0Var6;
                            l2Var2.f4199f = h0Var7;
                            l2Var2.C = j13;
                            h0Var8 = h0Var7;
                            l2Var2.D = j17;
                            l2Var2.E = i4;
                            l2Var2.H = 6;
                            h1 h1Var = w1.f5136d;
                            w1Var.getClass();
                            i10 = i4;
                            objA = t7.f4907a.a(w1Var.f5140b, new t1(w1Var, str2, j26, null, 0), l2Var2);
                            if (objA == aVar) {
                                return aVar;
                            }
                            h0Var9 = h0Var8;
                            j18 = j13;
                            j19 = j17;
                            dcVar4 = dcVar3;
                            h0Var10 = h0Var5;
                            obj6 = objA;
                            i4 = i10;
                            bArr = (byte[]) obj6;
                            h0Var7 = h0Var9;
                            j13 = j18;
                            j14 = j19;
                            file6 = file5;
                            if (bArr == null) {
                                wf.u uVar4 = uVar2;
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    try {
                                        objI3 = context2.getString(R.string.cf_m_damaged);
                                    } catch (Throwable th4) {
                                        objI3 = n5.i(th4);
                                    }
                                    if (objI3 instanceof vf.h) {
                                        obj3 = null;
                                    } else {
                                        obj3 = objI3;
                                    }
                                    str6 = (String) obj3;
                                    if (str6 == null) {
                                        str6 = "The CurseForge pack file is damaged or unsupported.";
                                    }
                                    break;
                                } else {
                                    str6 = "The CurseForge pack file is damaged or unsupported.";
                                }
                                throw new sc("INVALID_MANIFEST", str6, uVar4);
                            }
                            i11 = i4;
                            j20 = j14;
                            j21 = j13;
                            try {
                                try {
                                    str7 = "INVALID_MANIFEST";
                                    try {
                                        jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                                        r7 = "minecraftModpack";
                                        try {
                                            if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                                                throw new IllegalArgumentException(str10);
                                            }
                                            jSONObject2 = jSONObject.getJSONObject("minecraft");
                                            string = jSONObject2.getString("version");
                                            kotlin.jvm.internal.m.c(string);
                                            patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
                                            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                            if (!patternCompile.matcher(string).matches()) {
                                                throw new IllegalArgumentException(str10);
                                            }
                                            jSONArray = jSONObject2.getJSONArray("modLoaders");
                                            pg.g gVarL2 = l3.L(0, jSONArray.length());
                                            dcVar5 = dcVar4;
                                            arrayList = new ArrayList(wf.n.T(gVarL2, 10));
                                            it = gVarL2.iterator();
                                            while (it.f29952c) {
                                                arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                                            }
                                            size = arrayList.size();
                                            z8 = false;
                                            i12 = 0;
                                            obj4 = null;
                                            while (true) {
                                                if (i12 < size) {
                                                    obj5 = arrayList.get(i12);
                                                    i12++;
                                                    size = size;
                                                    arrayList = arrayList;
                                                    if (((JSONObject) obj5).optBoolean("primary")) {
                                                        if (!z8) {
                                                            obj4 = obj5;
                                                            z8 = true;
                                                        }
                                                    }
                                                } else {
                                                    arrayList = arrayList;
                                                    if (!z8) {
                                                    }
                                                }
                                                obj4 = null;
                                            }
                                            jSONObject3 = (JSONObject) obj4;
                                            if (jSONObject3 != null && (jSONObject3 = (JSONObject) wf.m.F0(arrayList)) == null) {
                                                throw new sc("UNSUPPORTED", s5.r.i(), uVar2);
                                            }
                                            uVar = uVar2;
                                            string2 = jSONObject3.getString("id");
                                            kotlin.jvm.internal.m.c(string2);
                                            if (sg.r.Y(string2, "neoforge-", false)) {
                                                gVar = new vf.g(q7.f4672a, sg.k.B0(string2, "neoforge-"));
                                            } else {
                                                if (!sg.r.Y(string2, "forge-", false)) {
                                                    if (sg.r.Y(string2, "fabric-", false)) {
                                                        gVar2 = new vf.g(q7.f4674c, sg.k.B0(string2, "fabric-"));
                                                    } else {
                                                        if (!sg.r.Y(string2, "quilt-", false)) {
                                                            throw new sc("UNSUPPORTED", s5.r.i(), uVar);
                                                        }
                                                        gVar = new vf.g(q7.f4675d, sg.k.B0(string2, "quilt-"));
                                                    }
                                                    q7Var = (q7) gVar.f34445a;
                                                    input = (String) gVar.f34446b;
                                                    patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                                                    kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                                    kotlin.jvm.internal.m.f(input, "input");
                                                    if (patternCompile2.matcher(input).matches()) {
                                                        throw new IllegalArgumentException(str10);
                                                    }
                                                    String strOptString3 = jSONObject.optString(MediationMetaData.KEY_NAME);
                                                    kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                                                    String strT6 = sg.k.T0(120, strOptString3);
                                                    jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                                                    if (jSONObjectOptJSONObject != null) {
                                                        iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                                                        Integer numValueOf3 = Integer.valueOf(iOptInt);
                                                        if (512 <= iOptInt || iOptInt >= 65537) {
                                                            num = null;
                                                        } else {
                                                            num = numValueOf3;
                                                        }
                                                    } else {
                                                        num = null;
                                                    }
                                                    j0Var = new j0(strT6, string, q7Var, input, num);
                                                    strA = new fe(this.f5061f).f().a(q7Var, string, input);
                                                    if (strA == null) {
                                                        throw new sc("UNSUPPORTED", strA, uVar);
                                                    }
                                                    w2 w2VarT3 = d.T(h0Var7);
                                                    if (i11 == 0 && file6 == null) {
                                                        w2 w2VarT4 = d.T(h0Var10);
                                                        if (j21 > 0 && w2VarT4.f5142a == j21 && w2VarT3.f5142a == j21 && w2VarT4.f5143b > 0 && !w2VarT4.f5145d && w2VarT4.f5146e && w2VarT3.f5146e && w2VarT3.f5145d) {
                                                            Long l11 = w2VarT4.f5144c;
                                                            long j27 = w2VarT3.f5143b;
                                                            if (l11 != null && l11.longValue() == j27 && w2VarT3.f5143b != w2VarT4.f5143b) {
                                                                v6.a.d(w2VarT3);
                                                            }
                                                        }
                                                        Context context4 = qf.c.f30553c;
                                                        if (context4 != null) {
                                                            try {
                                                                objI4 = context4.getString(R.string.cf_m_no_server_pack);
                                                            } catch (Throwable th5) {
                                                                objI4 = n5.i(th5);
                                                            }
                                                            str9 = (String) (objI4 instanceof vf.h ? null : objI4);
                                                            if (str9 == null) {
                                                                str9 = "This release has no official server pack.";
                                                            }
                                                            break;
                                                        } else {
                                                            str9 = "This release has no official server pack.";
                                                        }
                                                        throw new sc("NO_SERVER_PACK", str9, uVar);
                                                    }
                                                    vf.g gVarD3 = v6.a.d(w2VarT3);
                                                    String str17 = (String) gVarD3.f34445a;
                                                    String str18 = (String) gVarD3.f34446b;
                                                    u8 u8Var3 = this.f5062g;
                                                    String strT7 = sg.k.T0(120, k0Var3.f4096c);
                                                    h0Var11 = h0Var10;
                                                    str8 = h0Var11.f3833c;
                                                    if (sg.k.s0(str8)) {
                                                        str8 = h0Var11.f3834d;
                                                    }
                                                    String strT8 = sg.k.T0(120, str8);
                                                    long j28 = h0Var7.f3836f;
                                                    a aVar4 = new a(str17, str18, true);
                                                    String strValueOf6 = String.valueOf(j21);
                                                    String strValueOf7 = String.valueOf(j20);
                                                    if (h0Var6 != null) {
                                                        strValueOf = String.valueOf(h0Var6.f3831a);
                                                    } else {
                                                        strValueOf = null;
                                                    }
                                                    n6 n6Var3 = new n6(u8Var3, strT7, strT8, j28, aVar4, strValueOf6, strValueOf7, strValueOf, string, q7Var, input, num, null, null, 12288);
                                                    if (i11 != 0) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    return new lf(dcVar5, new n2(n6Var3, file6, this, w2VarT3, z10, h0Var11, j0Var));
                                                }
                                                gVar2 = new vf.g(q7.f4673b, sg.k.B0(string2, "forge-"));
                                                gVar = gVar2;
                                            }
                                            q7Var = (q7) gVar.f34445a;
                                            input = (String) gVar.f34446b;
                                            patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                                            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                            kotlin.jvm.internal.m.f(input, "input");
                                            if (patternCompile2.matcher(input).matches()) {
                                                throw new IllegalArgumentException(str10);
                                            }
                                            String strOptString4 = jSONObject.optString(MediationMetaData.KEY_NAME);
                                            kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                                            String strT9 = sg.k.T0(120, strOptString4);
                                            jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                                            if (jSONObjectOptJSONObject != null) {
                                                iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                                                Integer numValueOf4 = Integer.valueOf(iOptInt);
                                                if (512 <= iOptInt) {
                                                    num = null;
                                                } else {
                                                    num = null;
                                                }
                                            } else {
                                                num = null;
                                            }
                                            j0Var = new j0(strT9, string, q7Var, input, num);
                                            strA = new fe(this.f5061f).f().a(q7Var, string, input);
                                            if (strA == null) {
                                                throw new sc("UNSUPPORTED", strA, uVar);
                                            }
                                            w2 w2VarT5 = d.T(h0Var7);
                                            if (i11 == 0) {
                                            }
                                            vf.g gVarD4 = v6.a.d(w2VarT5);
                                            String str19 = (String) gVarD4.f34445a;
                                            String str110 = (String) gVarD4.f34446b;
                                            u8 u8Var4 = this.f5062g;
                                            String strT10 = sg.k.T0(120, k0Var3.f4096c);
                                            h0Var11 = h0Var10;
                                            str8 = h0Var11.f3833c;
                                            if (sg.k.s0(str8)) {
                                                str8 = h0Var11.f3834d;
                                            }
                                            String strT11 = sg.k.T0(120, str8);
                                            long j29 = h0Var7.f3836f;
                                            a aVar5 = new a(str19, str110, true);
                                            String strValueOf8 = String.valueOf(j21);
                                            String strValueOf9 = String.valueOf(j20);
                                            if (h0Var6 != null) {
                                                strValueOf = String.valueOf(h0Var6.f3831a);
                                            } else {
                                                strValueOf = null;
                                            }
                                            n6 n6Var4 = new n6(u8Var4, strT10, strT11, j29, aVar5, strValueOf8, strValueOf9, strValueOf, string, q7Var, input, num, null, null, 12288);
                                            if (i11 != 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            return new lf(dcVar5, new n2(n6Var4, file6, this, w2VarT5, z10, h0Var11, j0Var));
                                        } catch (Exception unused) {
                                        }
                                    } catch (Exception unused2) {
                                        r7 = uVar2;
                                    }
                                } catch (Exception unused3) {
                                    str7 = "INVALID_MANIFEST";
                                }
                            } catch (sc e10) {
                                throw e10;
                            }
                            throw new sc(str7, s5.r.i(), r7);
                        }
                    }
                }
                return aVar;
            case 1:
                long j30 = l2Var2.D;
                long j31 = l2Var2.C;
                File file8 = l2Var2.f4195b;
                dc dcVar8 = l2Var2.f4194a;
                n5.y(obj6);
                file2 = file8;
                dcVar6 = dcVar8;
                obj = obj6;
                j = j31;
                j10 = j30;
                k0Var = (k0) obj;
                w1 w1Var5 = this.f5056a;
                l2Var2.f4194a = dcVar6;
                l2Var2.f4195b = file2;
                l2Var2.f4196c = k0Var;
                l2Var2.C = j;
                l2Var2.D = j10;
                l2Var2.H = 2;
                objE = w1Var5.e(j, j10, l2Var2);
                if (objE != aVar) {
                    dcVar2 = dcVar6;
                    k0Var2 = k0Var;
                    file3 = file2;
                    obj6 = objE;
                    j11 = j;
                    j12 = j10;
                    h0Var = (h0) obj6;
                    l10 = h0Var.f3840k;
                    if (l10 == null) {
                        h0Var2 = h0Var;
                        j13 = j11;
                        file4 = file3;
                        dcVar3 = dcVar2;
                        j14 = j12;
                        k0Var3 = k0Var2;
                        h0Var3 = null;
                        if (h0Var2.f3832b == j13) {
                            break;
                        }
                        throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                    }
                    long jLongValue2 = l10.longValue();
                    w1 w1Var6 = this.f5056a;
                    l2Var2.f4194a = dcVar2;
                    l2Var2.f4195b = file3;
                    l2Var2.f4196c = k0Var2;
                    l2Var2.f4197d = h0Var;
                    l2Var2.C = j11;
                    l2Var2.D = j12;
                    l2Var2.H = 3;
                    j15 = j12;
                    j16 = j11;
                    objE2 = w1Var6.e(j16, jLongValue2, l2Var2);
                    if (objE2 != aVar) {
                        k0Var4 = k0Var2;
                        h0Var4 = h0Var;
                        obj6 = objE2;
                        j13 = j16;
                        j14 = j15;
                        file4 = file3;
                        dcVar3 = dcVar2;
                        k0Var3 = k0Var4;
                        h0Var2 = h0Var4;
                        h0Var3 = (h0) obj6;
                        if (h0Var2.f3832b == j13) {
                            break;
                        }
                        throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                    }
                }
                return aVar;
            case 2:
                j12 = l2Var2.D;
                j11 = l2Var2.C;
                k0Var2 = l2Var2.f4196c;
                File file9 = l2Var2.f4195b;
                dc dcVar9 = l2Var2.f4194a;
                n5.y(obj6);
                dcVar2 = dcVar9;
                file3 = file9;
                h0Var = (h0) obj6;
                l10 = h0Var.f3840k;
                if (l10 == null) {
                    h0Var2 = h0Var;
                    j13 = j11;
                    file4 = file3;
                    dcVar3 = dcVar2;
                    j14 = j12;
                    k0Var3 = k0Var2;
                    h0Var3 = null;
                    if (h0Var2.f3832b == j13) {
                        break;
                    }
                    throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                }
                long jLongValue3 = l10.longValue();
                w1 w1Var7 = this.f5056a;
                l2Var2.f4194a = dcVar2;
                l2Var2.f4195b = file3;
                l2Var2.f4196c = k0Var2;
                l2Var2.f4197d = h0Var;
                l2Var2.C = j11;
                l2Var2.D = j12;
                l2Var2.H = 3;
                j15 = j12;
                j16 = j11;
                objE2 = w1Var7.e(j16, jLongValue3, l2Var2);
                if (objE2 != aVar) {
                    k0Var4 = k0Var2;
                    h0Var4 = h0Var;
                    obj6 = objE2;
                    j13 = j16;
                    j14 = j15;
                    file4 = file3;
                    dcVar3 = dcVar2;
                    k0Var3 = k0Var4;
                    h0Var2 = h0Var4;
                    h0Var3 = (h0) obj6;
                    if (h0Var2.f3832b == j13) {
                        break;
                    }
                    throw new sc("NO_RELEASE", s5.r.i(), uVar2);
                }
                return aVar;
            case 3:
                j14 = l2Var2.D;
                j13 = l2Var2.C;
                h0Var4 = l2Var2.f4197d;
                k0Var4 = l2Var2.f4196c;
                file3 = l2Var2.f4195b;
                dcVar2 = l2Var2.f4194a;
                n5.y(obj6);
                file4 = file3;
                dcVar3 = dcVar2;
                k0Var3 = k0Var4;
                h0Var2 = h0Var4;
                h0Var3 = (h0) obj6;
                if (h0Var2.f3832b == j13) {
                    break;
                }
                throw new sc("NO_RELEASE", s5.r.i(), uVar2);
            case 4:
                j14 = l2Var2.D;
                j13 = l2Var2.C;
                h0Var3 = l2Var2.f4198e;
                h0Var2 = l2Var2.f4197d;
                k0Var3 = l2Var2.f4196c;
                file5 = l2Var2.f4195b;
                dcVar3 = l2Var2.f4194a;
                n5.y(obj6);
                str = (String) obj6;
                h0Var5 = h0Var2;
                h0Var6 = h0Var3;
                if (file5 == null) {
                    break;
                }
                if (!k0Var3.j) {
                    if (h0Var5.f3838h == null) {
                        if (h0Var6 != null) {
                            str5 = h0Var6.f3838h;
                        } else {
                            str5 = null;
                        }
                        if (str5 == null) {
                        }
                    }
                }
                String str111 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                boolean z12 = z2;
                if (file5 != null) {
                }
                if (h0Var6 == null) {
                    i4 = 0;
                } else {
                    if (file5 != null) {
                        zR = sg.r.R(h0Var6.f3837g, str);
                    } else if (h0Var6.f3838h != null) {
                        zR = false;
                    } else {
                        zR = false;
                    }
                    if (zR) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                }
                if (i4 != 0) {
                    kotlin.jvm.internal.m.c(h0Var6);
                    h0Var7 = h0Var6;
                } else {
                    h0Var7 = h0Var5;
                }
                if (file5 == null) {
                }
                uVar2 = uVar2;
                w1Var = this.f5056a;
                str2 = h0Var5.f3838h;
                if (str2 != null) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_dist_off_pack);
                        if (objI instanceof vf.h) {
                            obj2 = null;
                        } else {
                            obj2 = objI;
                        }
                        str4 = (String) obj2;
                        if (str4 == null) {
                            str3 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                        } else {
                            str3 = str4;
                        }
                    } else {
                        str3 = "The author allows downloads only on the CurseForge website. Open it there to get the server files.";
                    }
                    throw new sc("DISTRIBUTION_DISABLED", str3, uVar2);
                }
                j17 = j14;
                long j210 = h0Var5.f3836f;
                l2Var2.f4194a = dcVar3;
                l2Var2.f4195b = file5;
                l2Var2.f4196c = k0Var3;
                l2Var2.f4197d = h0Var5;
                l2Var2.f4198e = h0Var6;
                l2Var2.f4199f = h0Var7;
                l2Var2.C = j13;
                h0Var8 = h0Var7;
                l2Var2.D = j17;
                l2Var2.E = i4;
                l2Var2.H = 6;
                h1 h1Var2 = w1.f5136d;
                w1Var.getClass();
                i10 = i4;
                objA = t7.f4907a.a(w1Var.f5140b, new t1(w1Var, str2, j210, null, 0), l2Var2);
                if (objA == aVar) {
                    return aVar;
                }
                h0Var9 = h0Var8;
                j18 = j13;
                j19 = j17;
                dcVar4 = dcVar3;
                h0Var10 = h0Var5;
                obj6 = objA;
                i4 = i10;
                bArr = (byte[]) obj6;
                h0Var7 = h0Var9;
                j13 = j18;
                j14 = j19;
                file6 = file5;
                if (bArr == null) {
                    wf.u uVar5 = uVar2;
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI3 = context2.getString(R.string.cf_m_damaged);
                        if (objI3 instanceof vf.h) {
                            obj3 = null;
                        } else {
                            obj3 = objI3;
                        }
                        str6 = (String) obj3;
                        if (str6 == null) {
                            str6 = "The CurseForge pack file is damaged or unsupported.";
                        }
                    } else {
                        str6 = "The CurseForge pack file is damaged or unsupported.";
                    }
                    throw new sc("INVALID_MANIFEST", str6, uVar5);
                }
                i11 = i4;
                j20 = j14;
                j21 = j13;
                str7 = "INVALID_MANIFEST";
                jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                r7 = "minecraftModpack";
                if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                    throw new IllegalArgumentException(str10);
                }
                jSONObject2 = jSONObject.getJSONObject("minecraft");
                string = jSONObject2.getString("version");
                kotlin.jvm.internal.m.c(string);
                patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(string).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                jSONArray = jSONObject2.getJSONArray("modLoaders");
                pg.g gVarL3 = l3.L(0, jSONArray.length());
                dcVar5 = dcVar4;
                arrayList = new ArrayList(wf.n.T(gVarL3, 10));
                it = gVarL3.iterator();
                while (it.f29952c) {
                    arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                }
                size = arrayList.size();
                z8 = false;
                i12 = 0;
                obj4 = null;
                while (true) {
                    if (i12 < size) {
                        obj5 = arrayList.get(i12);
                        i12++;
                        size = size;
                        arrayList = arrayList;
                        if (((JSONObject) obj5).optBoolean("primary")) {
                            if (!z8) {
                                obj4 = obj5;
                                z8 = true;
                            }
                        }
                    } else {
                        arrayList = arrayList;
                        if (!z8) {
                        }
                    }
                    obj4 = null;
                }
                jSONObject3 = (JSONObject) obj4;
                if (jSONObject3 != null) {
                    break;
                }
                uVar = uVar2;
                string2 = jSONObject3.getString("id");
                kotlin.jvm.internal.m.c(string2);
                if (sg.r.Y(string2, "neoforge-", false)) {
                    gVar = new vf.g(q7.f4672a, sg.k.B0(string2, "neoforge-"));
                } else {
                    if (!sg.r.Y(string2, "forge-", false)) {
                        if (sg.r.Y(string2, "fabric-", false)) {
                            gVar2 = new vf.g(q7.f4674c, sg.k.B0(string2, "fabric-"));
                        } else {
                            if (!sg.r.Y(string2, "quilt-", false)) {
                                throw new sc("UNSUPPORTED", s5.r.i(), uVar);
                            }
                            gVar = new vf.g(q7.f4675d, sg.k.B0(string2, "quilt-"));
                        }
                        q7Var = (q7) gVar.f34445a;
                        input = (String) gVar.f34446b;
                        patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        kotlin.jvm.internal.m.f(input, "input");
                        if (patternCompile2.matcher(input).matches()) {
                            throw new IllegalArgumentException(str10);
                        }
                        String strOptString5 = jSONObject.optString(MediationMetaData.KEY_NAME);
                        kotlin.jvm.internal.m.e(strOptString5, "optString(...)");
                        String strT12 = sg.k.T0(120, strOptString5);
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                            Integer numValueOf5 = Integer.valueOf(iOptInt);
                            if (512 <= iOptInt) {
                                num = null;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        j0Var = new j0(strT12, string, q7Var, input, num);
                        strA = new fe(this.f5061f).f().a(q7Var, string, input);
                        if (strA == null) {
                            throw new sc("UNSUPPORTED", strA, uVar);
                        }
                        w2 w2VarT6 = d.T(h0Var7);
                        if (i11 == 0) {
                        }
                        vf.g gVarD5 = v6.a.d(w2VarT6);
                        String str112 = (String) gVarD5.f34445a;
                        String str113 = (String) gVarD5.f34446b;
                        u8 u8Var5 = this.f5062g;
                        String strT13 = sg.k.T0(120, k0Var3.f4096c);
                        h0Var11 = h0Var10;
                        str8 = h0Var11.f3833c;
                        if (sg.k.s0(str8)) {
                            str8 = h0Var11.f3834d;
                        }
                        String strT14 = sg.k.T0(120, str8);
                        long j211 = h0Var7.f3836f;
                        a aVar6 = new a(str112, str113, true);
                        String strValueOf10 = String.valueOf(j21);
                        String strValueOf11 = String.valueOf(j20);
                        if (h0Var6 != null) {
                            strValueOf = String.valueOf(h0Var6.f3831a);
                        } else {
                            strValueOf = null;
                        }
                        n6 n6Var5 = new n6(u8Var5, strT13, strT14, j211, aVar6, strValueOf10, strValueOf11, strValueOf, string, q7Var, input, num, null, null, 12288);
                        if (i11 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return new lf(dcVar5, new n2(n6Var5, file6, this, w2VarT6, z10, h0Var11, j0Var));
                    }
                    gVar2 = new vf.g(q7.f4673b, sg.k.B0(string2, "forge-"));
                    gVar = gVar2;
                }
                q7Var = (q7) gVar.f34445a;
                input = (String) gVar.f34446b;
                patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                kotlin.jvm.internal.m.f(input, "input");
                if (patternCompile2.matcher(input).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                String strOptString6 = jSONObject.optString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(strOptString6, "optString(...)");
                String strT15 = sg.k.T0(120, strOptString6);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                    Integer numValueOf6 = Integer.valueOf(iOptInt);
                    if (512 <= iOptInt) {
                        num = null;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                j0Var = new j0(strT15, string, q7Var, input, num);
                strA = new fe(this.f5061f).f().a(q7Var, string, input);
                if (strA == null) {
                    throw new sc("UNSUPPORTED", strA, uVar);
                }
                w2 w2VarT7 = d.T(h0Var7);
                if (i11 == 0) {
                }
                vf.g gVarD6 = v6.a.d(w2VarT7);
                String str114 = (String) gVarD6.f34445a;
                String str115 = (String) gVarD6.f34446b;
                u8 u8Var6 = this.f5062g;
                String strT16 = sg.k.T0(120, k0Var3.f4096c);
                h0Var11 = h0Var10;
                str8 = h0Var11.f3833c;
                if (sg.k.s0(str8)) {
                    str8 = h0Var11.f3834d;
                }
                String strT17 = sg.k.T0(120, str8);
                long j212 = h0Var7.f3836f;
                a aVar7 = new a(str114, str115, true);
                String strValueOf12 = String.valueOf(j21);
                String strValueOf13 = String.valueOf(j20);
                if (h0Var6 != null) {
                    strValueOf = String.valueOf(h0Var6.f3831a);
                } else {
                    strValueOf = null;
                }
                n6 n6Var6 = new n6(u8Var6, strT16, strT17, j212, aVar7, strValueOf12, strValueOf13, strValueOf, string, q7Var, input, num, null, null, 12288);
                if (i11 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new lf(dcVar5, new n2(n6Var6, file6, this, w2VarT7, z10, h0Var11, j0Var));
                throw new sc(str7, s5.r.i(), r7);
            case 5:
                i4 = l2Var2.E;
                long j32 = l2Var2.D;
                long j33 = l2Var2.C;
                h0 h0Var12 = l2Var2.f4199f;
                h0Var6 = l2Var2.f4198e;
                h0Var10 = l2Var2.f4197d;
                k0Var3 = l2Var2.f4196c;
                file5 = l2Var2.f4195b;
                dcVar4 = l2Var2.f4194a;
                n5.y(obj6);
                h0Var7 = h0Var12;
                j13 = j33;
                j14 = j32;
                str10 = "Failed requirement.";
                bArr = (byte[]) obj6;
                file6 = file5;
                if (bArr == null) {
                    wf.u uVar6 = uVar2;
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI3 = context2.getString(R.string.cf_m_damaged);
                        if (objI3 instanceof vf.h) {
                            obj3 = null;
                        } else {
                            obj3 = objI3;
                        }
                        str6 = (String) obj3;
                        if (str6 == null) {
                            str6 = "The CurseForge pack file is damaged or unsupported.";
                        }
                    } else {
                        str6 = "The CurseForge pack file is damaged or unsupported.";
                    }
                    throw new sc("INVALID_MANIFEST", str6, uVar6);
                }
                i11 = i4;
                j20 = j14;
                j21 = j13;
                str7 = "INVALID_MANIFEST";
                jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                r7 = "minecraftModpack";
                if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                    throw new IllegalArgumentException(str10);
                }
                jSONObject2 = jSONObject.getJSONObject("minecraft");
                string = jSONObject2.getString("version");
                kotlin.jvm.internal.m.c(string);
                patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(string).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                jSONArray = jSONObject2.getJSONArray("modLoaders");
                pg.g gVarL4 = l3.L(0, jSONArray.length());
                dcVar5 = dcVar4;
                arrayList = new ArrayList(wf.n.T(gVarL4, 10));
                it = gVarL4.iterator();
                while (it.f29952c) {
                    arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                }
                size = arrayList.size();
                z8 = false;
                i12 = 0;
                obj4 = null;
                while (true) {
                    if (i12 < size) {
                        obj5 = arrayList.get(i12);
                        i12++;
                        size = size;
                        arrayList = arrayList;
                        if (((JSONObject) obj5).optBoolean("primary")) {
                            if (!z8) {
                                obj4 = obj5;
                                z8 = true;
                            }
                        }
                    } else {
                        arrayList = arrayList;
                        if (!z8) {
                        }
                    }
                    obj4 = null;
                }
                jSONObject3 = (JSONObject) obj4;
                if (jSONObject3 != null) {
                    break;
                }
                uVar = uVar2;
                string2 = jSONObject3.getString("id");
                kotlin.jvm.internal.m.c(string2);
                if (sg.r.Y(string2, "neoforge-", false)) {
                    gVar = new vf.g(q7.f4672a, sg.k.B0(string2, "neoforge-"));
                } else {
                    if (!sg.r.Y(string2, "forge-", false)) {
                        if (sg.r.Y(string2, "fabric-", false)) {
                            gVar2 = new vf.g(q7.f4674c, sg.k.B0(string2, "fabric-"));
                        } else {
                            if (!sg.r.Y(string2, "quilt-", false)) {
                                throw new sc("UNSUPPORTED", s5.r.i(), uVar);
                            }
                            gVar = new vf.g(q7.f4675d, sg.k.B0(string2, "quilt-"));
                        }
                        q7Var = (q7) gVar.f34445a;
                        input = (String) gVar.f34446b;
                        patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        kotlin.jvm.internal.m.f(input, "input");
                        if (patternCompile2.matcher(input).matches()) {
                            throw new IllegalArgumentException(str10);
                        }
                        String strOptString7 = jSONObject.optString(MediationMetaData.KEY_NAME);
                        kotlin.jvm.internal.m.e(strOptString7, "optString(...)");
                        String strT18 = sg.k.T0(120, strOptString7);
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                            Integer numValueOf7 = Integer.valueOf(iOptInt);
                            if (512 <= iOptInt) {
                                num = null;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        j0Var = new j0(strT18, string, q7Var, input, num);
                        strA = new fe(this.f5061f).f().a(q7Var, string, input);
                        if (strA == null) {
                            throw new sc("UNSUPPORTED", strA, uVar);
                        }
                        w2 w2VarT8 = d.T(h0Var7);
                        if (i11 == 0) {
                        }
                        vf.g gVarD7 = v6.a.d(w2VarT8);
                        String str116 = (String) gVarD7.f34445a;
                        String str117 = (String) gVarD7.f34446b;
                        u8 u8Var7 = this.f5062g;
                        String strT19 = sg.k.T0(120, k0Var3.f4096c);
                        h0Var11 = h0Var10;
                        str8 = h0Var11.f3833c;
                        if (sg.k.s0(str8)) {
                            str8 = h0Var11.f3834d;
                        }
                        String strT110 = sg.k.T0(120, str8);
                        long j213 = h0Var7.f3836f;
                        a aVar8 = new a(str116, str117, true);
                        String strValueOf14 = String.valueOf(j21);
                        String strValueOf15 = String.valueOf(j20);
                        if (h0Var6 != null) {
                            strValueOf = String.valueOf(h0Var6.f3831a);
                        } else {
                            strValueOf = null;
                        }
                        n6 n6Var7 = new n6(u8Var7, strT19, strT110, j213, aVar8, strValueOf14, strValueOf15, strValueOf, string, q7Var, input, num, null, null, 12288);
                        if (i11 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return new lf(dcVar5, new n2(n6Var7, file6, this, w2VarT8, z10, h0Var11, j0Var));
                    }
                    gVar2 = new vf.g(q7.f4673b, sg.k.B0(string2, "forge-"));
                    gVar = gVar2;
                }
                q7Var = (q7) gVar.f34445a;
                input = (String) gVar.f34446b;
                patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                kotlin.jvm.internal.m.f(input, "input");
                if (patternCompile2.matcher(input).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                String strOptString8 = jSONObject.optString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(strOptString8, "optString(...)");
                String strT111 = sg.k.T0(120, strOptString8);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                    Integer numValueOf8 = Integer.valueOf(iOptInt);
                    if (512 <= iOptInt) {
                        num = null;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                j0Var = new j0(strT111, string, q7Var, input, num);
                strA = new fe(this.f5061f).f().a(q7Var, string, input);
                if (strA == null) {
                    throw new sc("UNSUPPORTED", strA, uVar);
                }
                w2 w2VarT9 = d.T(h0Var7);
                if (i11 == 0) {
                }
                vf.g gVarD8 = v6.a.d(w2VarT9);
                String str118 = (String) gVarD8.f34445a;
                String str119 = (String) gVarD8.f34446b;
                u8 u8Var8 = this.f5062g;
                String strT112 = sg.k.T0(120, k0Var3.f4096c);
                h0Var11 = h0Var10;
                str8 = h0Var11.f3833c;
                if (sg.k.s0(str8)) {
                    str8 = h0Var11.f3834d;
                }
                String strT113 = sg.k.T0(120, str8);
                long j214 = h0Var7.f3836f;
                a aVar9 = new a(str118, str119, true);
                String strValueOf16 = String.valueOf(j21);
                String strValueOf17 = String.valueOf(j20);
                if (h0Var6 != null) {
                    strValueOf = String.valueOf(h0Var6.f3831a);
                } else {
                    strValueOf = null;
                }
                n6 n6Var8 = new n6(u8Var8, strT112, strT113, j214, aVar9, strValueOf16, strValueOf17, strValueOf, string, q7Var, input, num, null, null, 12288);
                if (i11 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new lf(dcVar5, new n2(n6Var8, file6, this, w2VarT9, z10, h0Var11, j0Var));
                throw new sc(str7, s5.r.i(), r7);
            case 6:
                i4 = l2Var2.E;
                j19 = l2Var2.D;
                j18 = l2Var2.C;
                h0Var9 = l2Var2.f4199f;
                h0Var6 = l2Var2.f4198e;
                h0Var10 = l2Var2.f4197d;
                k0Var3 = l2Var2.f4196c;
                file5 = l2Var2.f4195b;
                dcVar4 = l2Var2.f4194a;
                n5.y(obj6);
                uVar2 = uVar2;
                str10 = "Failed requirement.";
                bArr = (byte[]) obj6;
                h0Var7 = h0Var9;
                j13 = j18;
                j14 = j19;
                file6 = file5;
                if (bArr == null) {
                    wf.u uVar7 = uVar2;
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI3 = context2.getString(R.string.cf_m_damaged);
                        if (objI3 instanceof vf.h) {
                            obj3 = null;
                        } else {
                            obj3 = objI3;
                        }
                        str6 = (String) obj3;
                        if (str6 == null) {
                            str6 = "The CurseForge pack file is damaged or unsupported.";
                        }
                    } else {
                        str6 = "The CurseForge pack file is damaged or unsupported.";
                    }
                    throw new sc("INVALID_MANIFEST", str6, uVar7);
                }
                i11 = i4;
                j20 = j14;
                j21 = j13;
                str7 = "INVALID_MANIFEST";
                jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
                r7 = "minecraftModpack";
                if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                    throw new IllegalArgumentException(str10);
                }
                jSONObject2 = jSONObject.getJSONObject("minecraft");
                string = jSONObject2.getString("version");
                kotlin.jvm.internal.m.c(string);
                patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(string).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                jSONArray = jSONObject2.getJSONArray("modLoaders");
                pg.g gVarL5 = l3.L(0, jSONArray.length());
                dcVar5 = dcVar4;
                arrayList = new ArrayList(wf.n.T(gVarL5, 10));
                it = gVarL5.iterator();
                while (it.f29952c) {
                    arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                }
                size = arrayList.size();
                z8 = false;
                i12 = 0;
                obj4 = null;
                while (true) {
                    if (i12 < size) {
                        obj5 = arrayList.get(i12);
                        i12++;
                        size = size;
                        arrayList = arrayList;
                        if (((JSONObject) obj5).optBoolean("primary")) {
                            if (!z8) {
                                obj4 = obj5;
                                z8 = true;
                            }
                        }
                    } else {
                        arrayList = arrayList;
                        if (!z8) {
                        }
                    }
                    obj4 = null;
                }
                jSONObject3 = (JSONObject) obj4;
                if (jSONObject3 != null) {
                    break;
                }
                uVar = uVar2;
                string2 = jSONObject3.getString("id");
                kotlin.jvm.internal.m.c(string2);
                if (sg.r.Y(string2, "neoforge-", false)) {
                    gVar = new vf.g(q7.f4672a, sg.k.B0(string2, "neoforge-"));
                } else {
                    if (!sg.r.Y(string2, "forge-", false)) {
                        if (sg.r.Y(string2, "fabric-", false)) {
                            gVar2 = new vf.g(q7.f4674c, sg.k.B0(string2, "fabric-"));
                        } else {
                            if (!sg.r.Y(string2, "quilt-", false)) {
                                throw new sc("UNSUPPORTED", s5.r.i(), uVar);
                            }
                            gVar = new vf.g(q7.f4675d, sg.k.B0(string2, "quilt-"));
                        }
                        q7Var = (q7) gVar.f34445a;
                        input = (String) gVar.f34446b;
                        patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        kotlin.jvm.internal.m.f(input, "input");
                        if (patternCompile2.matcher(input).matches()) {
                            throw new IllegalArgumentException(str10);
                        }
                        String strOptString9 = jSONObject.optString(MediationMetaData.KEY_NAME);
                        kotlin.jvm.internal.m.e(strOptString9, "optString(...)");
                        String strT114 = sg.k.T0(120, strOptString9);
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                            Integer numValueOf9 = Integer.valueOf(iOptInt);
                            if (512 <= iOptInt) {
                                num = null;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        j0Var = new j0(strT114, string, q7Var, input, num);
                        strA = new fe(this.f5061f).f().a(q7Var, string, input);
                        if (strA == null) {
                            throw new sc("UNSUPPORTED", strA, uVar);
                        }
                        w2 w2VarT10 = d.T(h0Var7);
                        if (i11 == 0) {
                        }
                        vf.g gVarD9 = v6.a.d(w2VarT10);
                        String str1110 = (String) gVarD9.f34445a;
                        String str1111 = (String) gVarD9.f34446b;
                        u8 u8Var9 = this.f5062g;
                        String strT115 = sg.k.T0(120, k0Var3.f4096c);
                        h0Var11 = h0Var10;
                        str8 = h0Var11.f3833c;
                        if (sg.k.s0(str8)) {
                            str8 = h0Var11.f3834d;
                        }
                        String strT116 = sg.k.T0(120, str8);
                        long j215 = h0Var7.f3836f;
                        a aVar10 = new a(str1110, str1111, true);
                        String strValueOf18 = String.valueOf(j21);
                        String strValueOf19 = String.valueOf(j20);
                        if (h0Var6 != null) {
                            strValueOf = String.valueOf(h0Var6.f3831a);
                        } else {
                            strValueOf = null;
                        }
                        n6 n6Var9 = new n6(u8Var9, strT115, strT116, j215, aVar10, strValueOf18, strValueOf19, strValueOf, string, q7Var, input, num, null, null, 12288);
                        if (i11 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return new lf(dcVar5, new n2(n6Var9, file6, this, w2VarT10, z10, h0Var11, j0Var));
                    }
                    gVar2 = new vf.g(q7.f4673b, sg.k.B0(string2, "forge-"));
                    gVar = gVar2;
                }
                q7Var = (q7) gVar.f34445a;
                input = (String) gVar.f34446b;
                patternCompile2 = Pattern.compile("[0-9A-Za-z.+_-]{1,64}");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                kotlin.jvm.internal.m.f(input, "input");
                if (patternCompile2.matcher(input).matches()) {
                    throw new IllegalArgumentException(str10);
                }
                String strOptString10 = jSONObject.optString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(strOptString10, "optString(...)");
                String strT117 = sg.k.T0(120, strOptString10);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("minecraft");
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("recommendedRam");
                    Integer numValueOf10 = Integer.valueOf(iOptInt);
                    if (512 <= iOptInt) {
                        num = null;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                j0Var = new j0(strT117, string, q7Var, input, num);
                strA = new fe(this.f5061f).f().a(q7Var, string, input);
                if (strA == null) {
                    throw new sc("UNSUPPORTED", strA, uVar);
                }
                w2 w2VarT11 = d.T(h0Var7);
                if (i11 == 0) {
                }
                vf.g gVarD10 = v6.a.d(w2VarT11);
                String str1112 = (String) gVarD10.f34445a;
                String str1113 = (String) gVarD10.f34446b;
                u8 u8Var10 = this.f5062g;
                String strT118 = sg.k.T0(120, k0Var3.f4096c);
                h0Var11 = h0Var10;
                str8 = h0Var11.f3833c;
                if (sg.k.s0(str8)) {
                    str8 = h0Var11.f3834d;
                }
                String strT119 = sg.k.T0(120, str8);
                long j216 = h0Var7.f3836f;
                a aVar11 = new a(str1112, str1113, true);
                String strValueOf110 = String.valueOf(j21);
                String strValueOf111 = String.valueOf(j20);
                if (h0Var6 != null) {
                    strValueOf = String.valueOf(h0Var6.f3831a);
                } else {
                    strValueOf = null;
                }
                n6 n6Var10 = new n6(u8Var10, strT118, strT119, j216, aVar11, strValueOf110, strValueOf111, strValueOf, string, q7Var, input, num, null, null, 12288);
                if (i11 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new lf(dcVar5, new n2(n6Var10, file6, this, w2VarT11, z10, h0Var11, j0Var));
                throw new sc(str7, s5.r.i(), r7);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x0257  */
    /* JADX WARN: Code duplicated, block: B:116:0x025a  */
    /* JADX WARN: Code duplicated, block: B:120:0x026a  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a0, code lost:
    
        if (r0 == r4) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e9, code lost:
    
        if (r0 != false) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [cf.j0, java.io.File, kg.h] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ag.c, cf.j0, java.io.File, kg.h] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [ag.c, cf.j0, java.io.File, kg.h] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.io.File r23, cf.j0 r24, kg.h r25, cg.c r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.v2.j(java.io.File, cf.j0, kg.h, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0216 A[LOOP:3: B:57:0x0214->B:58:0x0216, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(final c0 query, cg.c cVar) throws Exception {
        u2 u2Var;
        List listE;
        List listK;
        List listI0;
        List list;
        Map map;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i4;
        ArrayList arrayList3;
        int size2;
        Object obj;
        k0 k0Var;
        if (cVar instanceof u2) {
            u2Var = (u2) cVar;
            int i10 = u2Var.f4970e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u2Var.f4970e = i10 - Integer.MIN_VALUE;
            } else {
                u2Var = new u2(this, cVar);
            }
        } else {
            u2Var = new u2(this, cVar);
        }
        Object obj2 = u2Var.f4968c;
        bg.a aVar = bg.a.f2840a;
        int i11 = u2Var.f4970e;
        final int i12 = 0;
        final int i13 = 1;
        if (i11 == 0) {
            n5.y(obj2);
            int[] iArr = o7.f4494a;
            Context context = this.f5061f;
            Map mapF = nj.f(context);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            Object systemService = context.getSystemService("activity");
            kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem / ((long) 1048576);
            int[] iArr2 = o7.f4494a;
            final int iA = o7.a(j);
            long j10 = (j * ((long) 60)) / ((long) 100);
            kotlin.jvm.internal.m.f(query, "query");
            String lowerCase = sg.k.V0(query.f3338a).toString().toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            Pattern patternCompile = Pattern.compile("\\s+");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            sg.k.E0(0);
            Matcher matcher = patternCompile.matcher(lowerCase);
            if (matcher.find()) {
                ArrayList arrayList4 = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList4.add(lowerCase.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList4.add(lowerCase.subSequence(iEnd, lowerCase.length()).toString());
                listE = arrayList4;
            } else {
                listE = th.E(lowerCase.toString());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listE) {
                if (((String) obj3).length() > 0) {
                    arrayList5.add(obj3);
                }
            }
            listK = rg.l.K(rg.l.G(new rg.b(rg.l.C(rg.l.C(rg.l.C(rg.l.C(wf.m.c0(mapF.entrySet()), new c5(18)), new kg.c() { // from class: cf.j7
                /* JADX WARN: Code duplicated, block: B:14:0x002d  */
                @Override // kg.c
                public final Object invoke(Object obj4) {
                    boolean z2;
                    Map.Entry entry = (Map.Entry) obj4;
                    switch (i12) {
                        case 0:
                            kotlin.jvm.internal.m.f(entry, "<destruct>");
                            x8 x8Var = (x8) entry.getValue();
                            String str = query.f3342e;
                            return Boolean.valueOf(str == null || kotlin.jvm.internal.m.a(x8Var.f5259g, str));
                        default:
                            kotlin.jvm.internal.m.f(entry, "<destruct>");
                            x8 x8Var2 = (x8) entry.getValue();
                            c0 c0Var = query;
                            if (c0Var.f3343f == null) {
                                z2 = true;
                            } else {
                                q7 q7Var = x8Var2.f5260h;
                                if (sg.r.R(q7Var != null ? q7Var.name() : null, c0Var.f3343f)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            return Boolean.valueOf(z2);
                    }
                }
            }), new kg.c() { // from class: cf.j7
                /* JADX WARN: Code duplicated, block: B:14:0x002d  */
                @Override // kg.c
                public final Object invoke(Object obj4) {
                    boolean z2;
                    Map.Entry entry = (Map.Entry) obj4;
                    switch (i13) {
                        case 0:
                            kotlin.jvm.internal.m.f(entry, "<destruct>");
                            x8 x8Var = (x8) entry.getValue();
                            String str = query.f3342e;
                            return Boolean.valueOf(str == null || kotlin.jvm.internal.m.a(x8Var.f5259g, str));
                        default:
                            kotlin.jvm.internal.m.f(entry, "<destruct>");
                            x8 x8Var2 = (x8) entry.getValue();
                            c0 c0Var = query;
                            if (c0Var.f3343f == null) {
                                z2 = true;
                            } else {
                                q7 q7Var = x8Var2.f5260h;
                                if (sg.r.R(q7Var != null ? q7Var.name() : null, c0Var.f3343f)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            return Boolean.valueOf(z2);
                    }
                }
            }), new af.i(arrayList5, 9)), jg.h(new kg.c() { // from class: cf.k7
                @Override // kg.c
                public final Object invoke(Object obj4) {
                    Map.Entry it2 = (Map.Entry) obj4;
                    kotlin.jvm.internal.m.f(it2, "it");
                    Integer num = ((x8) it2.getValue()).f5254b;
                    return Integer.valueOf((num != null ? num.intValue() : Integer.MAX_VALUE) <= iA ? 0 : 1);
                }
            }, new c5(19), new c5(20)), 2), new c5(21)));
            int i14 = query.f3339b;
            if (i14 < 0) {
                i14 = 0;
            }
            listI0 = wf.m.I0(wf.m.g0(i14, listK), l3.n(query.f3340c, 1, 50));
            if (listI0.isEmpty()) {
                map = wf.u.f35061a;
            } else {
                u2Var.f4966a = listK;
                u2Var.f4967b = listI0;
                u2Var.f4970e = 1;
                Serializable serializableL = this.f5056a.l(listI0, u2Var);
                if (serializableL == aVar) {
                    return aVar;
                }
                list = listK;
                obj2 = serializableL;
            }
            arrayList = new ArrayList();
            it = listI0.iterator();
            while (it.hasNext()) {
                k0Var = (k0) map.get(new Long(((Number) it.next()).longValue()));
                if (k0Var != null) {
                    arrayList.add(k0Var);
                }
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i4 = 0;
            while (i4 < size) {
                obj = arrayList.get(i4);
                i4++;
                if (((k0) obj).f4095b == 4471) {
                    arrayList2.add(obj);
                }
            }
            arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
            size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj4 = arrayList2.get(i12);
                i12++;
                arrayList3.add(d.a0((k0) obj4));
            }
            return new a0(listK.size(), arrayList3);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        listI0 = u2Var.f4967b;
        list = u2Var.f4966a;
        n5.y(obj2);
        Iterable iterable = (Iterable) obj2;
        int iJ0 = wf.a0.j0(wf.n.T(iterable, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (Object obj5 : iterable) {
            linkedHashMap.put(new Long(((k0) obj5).f4094a), obj5);
        }
        listK = list;
        map = linkedHashMap;
        arrayList = new ArrayList();
        it = listI0.iterator();
        while (it.hasNext()) {
            k0Var = (k0) map.get(new Long(((Number) it.next()).longValue()));
            if (k0Var != null) {
                arrayList.add(k0Var);
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i4 = 0;
        while (i4 < size) {
            obj = arrayList.get(i4);
            i4++;
            if (((k0) obj).f4095b == 4471) {
                arrayList2.add(obj);
            }
        }
        arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
        size2 = arrayList2.size();
        while (i12 < size2) {
            Object obj6 = arrayList2.get(i12);
            i12++;
            arrayList3.add(d.a0((k0) obj6));
        }
        return new a0(listK.size(), arrayList3);
    }
}
