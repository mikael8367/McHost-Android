package cf;

import android.content.Context;
import android.os.Build;
import com.mcdroid.data.db.AppDatabase;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3707a;

    public fe(z6 z6Var) {
        this.f3707a = z6Var;
    }

    public static File a(File file) throws be {
        File file2 = new File(file.getParentFile(), ".mchost-plugin-transaction");
        if (!kotlin.jvm.internal.m.a(file2.getCanonicalFile(), new File(file.getParentFile().getCanonicalFile(), file2.getName()))) {
            throw new be("Unsafe plugin transaction directory.", null);
        }
        if (file2.exists() || file2.mkdir()) {
            return file2;
        }
        throw new be("Cannot prepare plugin transaction.", null);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x025c, code lost:
    
        if (e(r3, r2, r7) == r8) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0288, code lost:
    
        if (r1.e(r3, r15, r7) == r8) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [cf.fe] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v25, types: [cf.fe] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.io.File, java.lang.String, java.util.List, java.util.Map, we.d] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r24v0, types: [cf.fe] */
    /* JADX WARN: Type inference failed for: r24v1, types: [cf.fe] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.File, java.lang.String, java.util.List, java.util.Map, we.d] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r25, java.io.File r26, java.util.List r27, java.util.List r28, java.util.Map r29, cg.c r30) throws org.json.JSONException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.fe.b(java.lang.String, java.io.File, java.util.List, java.util.List, java.util.Map, cg.c):java.lang.Object");
    }

    public List c() {
        f6 f6Var;
        File file = (File) this.f3707a;
        if (!new File(file, ".mchost-repairs.txt").isFile() || new File(file, ".mchost-repairs.txt").length() > 262144) {
            return wf.t.f35060a;
        }
        ArrayList arrayListZ = hg.l.z(new File(file, ".mchost-repairs.txt"));
        ArrayList arrayList = new ArrayList();
        int size = arrayListZ.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListZ.get(i4);
            i4++;
            List listG0 = sg.k.G0((String) obj, new char[]{'\t'}, 6);
            if (listG0.size() < 5) {
                f6Var = null;
            } else {
                Long lC0 = sg.r.c0((String) listG0.get(0));
                f6Var = new f6(lC0 != null ? lC0.longValue() : 0L, (String) listG0.get(1), (String) listG0.get(2), (String) listG0.get(3), (String) listG0.get(4), kotlin.jvm.internal.m.a(wf.m.n0(5, listG0), "undone"));
            }
            if (f6Var != null) {
                arrayList.add(f6Var);
            }
        }
        return arrayList;
    }

    public Object d(File file, String str, String str2, kg.f fVar, cg.c cVar) throws Throwable {
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new b4(str, str2, this, file, fVar, null), cVar);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object e(String str, File file, cg.c cVar) throws Throwable {
        ee eeVar;
        we.d dVarC;
        File file2;
        Object objJ;
        vf.r rVar;
        File file3;
        String str2 = str;
        if (cVar instanceof ee) {
            eeVar = (ee) cVar;
            int i4 = eeVar.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eeVar.C = i4 - Integer.MIN_VALUE;
            } else {
                eeVar = new ee(this, cVar);
            }
        } else {
            eeVar = new ee(this, cVar);
        }
        Object obj = eeVar.f3619e;
        bg.a aVar = bg.a.f2840a;
        int i10 = eeVar.C;
        vf.r rVar2 = vf.r.f34459a;
        if (i10 == 0) {
            n5.y(obj);
            dVarC = ((AppDatabase) this.f3707a).c();
            eeVar.f3615a = str2;
            file2 = file;
            eeVar.f3616b = file2;
            eeVar.f3617c = dVarC;
            eeVar.C = 1;
            objJ = th.J(eeVar, (AppDatabase_Impl) dVarC.f34990b, new af.p2(str2, 23), true, false);
            if (objJ != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            we.d dVar = eeVar.f3617c;
            file2 = eeVar.f3616b;
            String str3 = eeVar.f3615a;
            n5.y(obj);
            dVarC = dVar;
            str2 = str3;
            objJ = obj;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file3 = eeVar.f3618d;
            n5.y(obj);
            rVar = rVar2;
        }
        file3.delete();
        return rVar;
        we.f fVar = (we.f) objJ;
        if (fVar == null) {
            return rVar2;
        }
        JSONObject jSONObject = new JSONObject(fVar.f34999b);
        File fileA = a(file2);
        za zaVar = za.f5422a;
        JSONArray jSONArray = jSONObject.getJSONArray("old");
        kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
        ArrayList arrayListJ = za.j(jSONArray);
        JSONArray jSONArray2 = jSONObject.getJSONArray("new");
        kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
        ArrayList arrayListJ2 = za.j(jSONArray2);
        if (fVar.f35000c) {
            rVar = rVar2;
            int size = arrayListJ.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayListJ.get(i11);
                i11++;
                JSONObject jSONObject2 = (JSONObject) obj2;
                String string = jSONObject2.getString("file");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                File fileV = d.v(fileA, string);
                if (fileV.exists()) {
                    String string2 = jSONObject2.getString("hash");
                    kotlin.jvm.internal.m.e(string2, "getString(...)");
                    d.S(fileV, string2);
                    if (!fileV.delete()) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
            }
        } else {
            int size2 = arrayListJ2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj3 = arrayListJ2.get(i12);
                i12++;
                JSONObject jSONObject3 = (JSONObject) obj3;
                vf.r rVar3 = rVar2;
                String string3 = jSONObject3.getString("file");
                kotlin.jvm.internal.m.e(string3, "getString(...)");
                File fileV2 = d.v(file2, string3);
                if (fileV2.exists()) {
                    String string4 = jSONObject3.getString("hash");
                    kotlin.jvm.internal.m.e(string4, "getString(...)");
                    d.S(fileV2, string4);
                    if (!fileV2.delete()) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                rVar2 = rVar3;
            }
            rVar = rVar2;
            int size3 = arrayListJ.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj4 = arrayListJ.get(i13);
                i13++;
                JSONObject jSONObject4 = (JSONObject) obj4;
                String string5 = jSONObject4.getString("file");
                kotlin.jvm.internal.m.e(string5, "getString(...)");
                File fileV3 = d.v(fileA, string5);
                String string6 = jSONObject4.getString("file");
                kotlin.jvm.internal.m.e(string6, "getString(...)");
                File fileV4 = d.v(file2, string6);
                if (fileV3.exists()) {
                    String string7 = jSONObject4.getString("hash");
                    kotlin.jvm.internal.m.e(string7, "getString(...)");
                    d.S(fileV3, string7);
                    if (fileV4.exists()) {
                        throw new be("Plugin recovery found an unexpected file. Original JAR is preserved in the transaction directory.", null);
                    }
                    d.c(fileV3, fileV4);
                } else {
                    String string8 = jSONObject4.getString("hash");
                    kotlin.jvm.internal.m.e(string8, "getString(...)");
                    d.S(fileV4, string8);
                }
            }
        }
        eeVar.f3615a = null;
        eeVar.f3616b = null;
        eeVar.f3617c = null;
        eeVar.f3618d = fileA;
        eeVar.C = 2;
        if (th.J(eeVar, (AppDatabase_Impl) dVarC.f34990b, new af.p2(str2, 22), false, true) != aVar) {
            file3 = fileA;
            file3.delete();
            return rVar;
        }
        return aVar;
    }

    public i6 f() {
        Context context = (Context) this.f3707a;
        dg.b bVar = w.D;
        ArrayList arrayList = new ArrayList(wf.n.T(bVar, 10));
        kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
        while (bVar2.hasNext()) {
            arrayList.add(Integer.valueOf(((w) bVar2.next()).f5133a));
        }
        Set setS0 = wf.m.S0(arrayList);
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        kotlin.jvm.internal.m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        String str = (String) wf.l.J(SUPPORTED_ABIS);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int i4 = qf.t.l(context, 2048, true).f30758a;
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        return new i6(new o6(setS0, str2, i4, externalFilesDir.getUsableSpace()));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean g(long j) throws IOException {
        Object next;
        File file = (File) this.f3707a;
        List listC = c();
        Iterator it = listC.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f6 f6Var = (f6) next;
            if (f6Var.f3669a == j && f6Var.a()) {
                break;
            }
        }
        f6 f6Var2 = (f6) next;
        int i4 = 0;
        if (f6Var2 == null) {
            return false;
        }
        List listG0 = sg.k.G0(f6Var2.f3672d, new char[]{'|'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG0) {
            c2 c2Var = c2.f3349a;
            if (c2.g((String) obj) != null) {
                arrayList.add(obj);
            }
        }
        String str = f6Var2.f3670b;
        switch (str.hashCode()) {
            case -1905676600:
                if (str.equals("DISABLE")) {
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        File file2 = new File(file, l.c.h("mods-disabled-mchost/", (String) obj2));
                        if (!file2.isFile()) {
                            file2 = null;
                        }
                        if (file2 != null) {
                            rc.c(file2, new File(file, "mods"));
                        }
                    }
                }
                break;
            case 64641:
                if (str.equals("ADD")) {
                    int size2 = arrayList.size();
                    while (i4 < size2) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        File file3 = new File(file, l.c.h("mods/", (String) obj3));
                        if (!file3.isFile()) {
                            file3 = null;
                        }
                        if (file3 != null) {
                            rc.c(file3, new File(file, "mods-disabled-mchost"));
                        }
                    }
                }
                break;
            case 2269730:
                if (str.equals("JAVA")) {
                    new File(file, ".mchost-java").delete();
                }
                break;
            case 1990584267:
                if (str.equals("CLIENT")) {
                    int size3 = arrayList.size();
                    while (i4 < size3) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        File file4 = new File(file, l.c.h("mods-client-only/", (String) obj4));
                        if (!file4.isFile()) {
                            file4 = null;
                        }
                        if (file4 != null) {
                            rc.c(file4, new File(file, "mods"));
                        }
                    }
                }
                break;
        }
        hg.l.H(new File(file, ".mchost-repairs.txt"), wf.m.s0(listC, "", null, null, new af.i(f6Var2, 8), 30));
        return true;
    }

    public fe(AppDatabase db2) {
        kotlin.jvm.internal.m.f(db2, "db");
        this.f3707a = db2;
    }

    public fe(LinkedHashSet linkedHashSet) {
        this.f3707a = Collections.unmodifiableSet(linkedHashSet);
    }

    public fe(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f3707a = context;
    }

    public fe(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        this.f3707a = root;
    }
}
