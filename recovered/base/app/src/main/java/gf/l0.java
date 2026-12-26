package gf;

import cf.l3;
import cf.n5;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22551c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(Object obj, Object obj2, ag.c cVar, int i4) {
        super(1, cVar);
        this.f22549a = i4;
        this.f22550b = obj;
        this.f22551c = obj2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f22549a) {
            case 0:
                return new l0((z) this.f22550b, (String) this.f22551c, cVar, 0);
            default:
                return new l0((t.b) this.f22550b, this.f22551c, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws JSONException {
        ag.c cVar = (ag.c) obj;
        switch (this.f22549a) {
            case 0:
                l0 l0Var = (l0) create(cVar);
                vf.r rVar = vf.r.f34459a;
                l0Var.invokeSuspend(rVar);
                return rVar;
            default:
                l0 l0Var2 = (l0) create(cVar);
                vf.r rVar2 = vf.r.f34459a;
                l0Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:33:0x0116  */
    /* JADX WARN: Code duplicated, block: B:34:0x0118  */
    /* JADX WARN: Code duplicated, block: B:37:0x011d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0149  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x014d, please report this as an issue */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object obj2;
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2;
        String string2;
        String str;
        String lowerCase;
        Pattern patternCompile;
        long j;
        File file;
        int i4 = this.f22549a;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f22551c;
        Object obj4 = this.f22550b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                sg.i iVar = cf.f.f3643a;
                z zVar = (z) obj4;
                File filesDir = zVar.f22874k.getFilesDir();
                kotlin.jvm.internal.m.e(filesDir, "getFilesDir(...)");
                String minecraft = (String) obj3;
                kotlin.jvm.internal.m.f(minecraft, "minecraft");
                String str2 = "mojang_" + minecraft + ".jar";
                if (cf.f.f3643a.e(str2)) {
                    File file2 = new File(cf.f.c(filesDir), str2);
                    if (!file2.isFile()) {
                        ag.c cVar = null;
                        j0 j0Var = new j0(zVar, "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json", (ag.c) null);
                        ag.i iVar2 = ag.i.f965a;
                        JSONArray jSONArray = new JSONObject((String) ug.e0.I(iVar2, j0Var)).getJSONArray("versions");
                        int i10 = 0;
                        pg.g gVarL = l3.L(0, jSONArray.length());
                        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                        pg.f it = gVarL.iterator();
                        while (it.f29952c) {
                            arrayList.add(jSONArray.getJSONObject(it.nextInt()));
                        }
                        int size = arrayList.size();
                        do {
                            if (i10 < size) {
                                obj2 = arrayList.get(i10);
                                i10++;
                            } else {
                                obj2 = null;
                            }
                            jSONObject = (JSONObject) obj2;
                            if (jSONObject != null) {
                                string = jSONObject.getString("url");
                                sg.i iVar3 = cf.f.f3643a;
                                kotlin.jvm.internal.m.c(string);
                                if (!cf.f.f(string)) {
                                    string = null;
                                }
                                if (string != null) {
                                    jSONObject2 = new JSONObject((String) ug.e0.I(iVar2, new j0(zVar, string, (ag.c) null))).getJSONObject("downloads").getJSONObject("server");
                                    string2 = jSONObject2.getString("url");
                                    kotlin.jvm.internal.m.c(string2);
                                    if (cf.f.f(string2)) {
                                        str = string2;
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        String string3 = jSONObject2.getString("sha1");
                                        kotlin.jvm.internal.m.e(string3, "getString(...)");
                                        lowerCase = string3.toLowerCase(Locale.ROOT);
                                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                        patternCompile = Pattern.compile("[0-9a-f]{40}");
                                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                        if (!patternCompile.matcher(lowerCase).matches()) {
                                            lowerCase = null;
                                        }
                                        if (lowerCase != null) {
                                            j = jSONObject2.getLong("size");
                                            file = new File(cf.f.c(filesDir), str2 + '.' + UUID.randomUUID() + ".part");
                                            try {
                                                ug.e0.I(ag.i.f965a, new k0(zVar, str, file, cVar, 0));
                                                if (file.length() == j || !kotlin.jvm.internal.m.a(cf.f.b(file), lowerCase)) {
                                                    throw new IllegalStateException("Vanilla jar download is damaged.");
                                                }
                                                if (!file2.isFile() && !file.renameTo(file2)) {
                                                    throw new IllegalStateException("Vanilla jar could not be stored.");
                                                }
                                                file.delete();
                                            } catch (Throwable th2) {
                                                file.delete();
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            }
                        } while (!kotlin.jvm.internal.m.a(((JSONObject) obj2).optString("id"), minecraft));
                        jSONObject = (JSONObject) obj2;
                        if (jSONObject != null) {
                            string = jSONObject.getString("url");
                            sg.i iVar4 = cf.f.f3643a;
                            kotlin.jvm.internal.m.c(string);
                            if (!cf.f.f(string)) {
                                string = null;
                            }
                            if (string != null) {
                                jSONObject2 = new JSONObject((String) ug.e0.I(iVar2, new j0(zVar, string, (ag.c) null))).getJSONObject("downloads").getJSONObject("server");
                                string2 = jSONObject2.getString("url");
                                kotlin.jvm.internal.m.c(string2);
                                if (cf.f.f(string2)) {
                                    str = string2;
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    String string4 = jSONObject2.getString("sha1");
                                    kotlin.jvm.internal.m.e(string4, "getString(...)");
                                    lowerCase = string4.toLowerCase(Locale.ROOT);
                                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                    patternCompile = Pattern.compile("[0-9a-f]{40}");
                                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                    if (!patternCompile.matcher(lowerCase).matches()) {
                                        lowerCase = null;
                                    }
                                    if (lowerCase != null) {
                                        j = jSONObject2.getLong("size");
                                        file = new File(cf.f.c(filesDir), str2 + '.' + UUID.randomUUID() + ".part");
                                        ug.e0.I(ag.i.f965a, new k0(zVar, str, file, cVar, 0));
                                        if (file.length() == j) {
                                        }
                                        throw new IllegalStateException("Vanilla jar download is damaged.");
                                    }
                                }
                            }
                        }
                    }
                }
                return rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                t.b bVar = (t.b) obj4;
                t.b.b(bVar);
                Object objA = t.b.a(bVar, obj3);
                bVar.f32329c.f32389b.setValue(objA);
                bVar.f32331e.setValue(objA);
                return rVar;
        }
    }
}
