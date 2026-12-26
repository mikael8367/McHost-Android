package cf;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4768d;

    public static final void a(int i4, List list) {
        int size = list.size();
        if (i4 < 0 || i4 >= size) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.i(i4, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    public static final void b(List list, int i4, int i10) {
        int size = list.size();
        if (i4 > i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(s.f0.n("fromIndex (", i4, ") is less than 0."));
        }
        if (i10 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + size + ')');
    }

    public static final void c(File file, File file2) throws IOException {
        if (!file2.isDirectory() && !file2.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File file3 = new File(file2, file.getName());
        if (file3.exists()) {
            file3.delete();
        }
        Files.move(file.toPath(), file3.toPath(), new CopyOption[0]);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0067->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0084 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0087 -> B:25:0x0067). Please report as a decompilation issue!!! */
    public static final Object d(List list, w3.k kVar, cg.c cVar) throws Throwable {
        w3.f fVar;
        List list2;
        kotlin.jvm.internal.c0 c0Var;
        Iterator it;
        Throwable th2;
        kg.c cVar2;
        if (cVar instanceof w3.f) {
            fVar = (w3.f) cVar;
            int i4 = fVar.f34564d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f34564d = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new w3.f(cVar);
            }
        } else {
            fVar = new w3.f(cVar);
        }
        Object obj = fVar.f34563c;
        Object obj2 = bg.a.f2840a;
        int i10 = fVar.f34564d;
        if (i10 != 0) {
            if (i10 == 1) {
                list2 = (List) fVar.f34561a;
                n5.y(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = fVar.f34562b;
                c0Var = (kotlin.jvm.internal.c0) fVar.f34561a;
                try {
                    n5.y(obj);
                } catch (Throwable th3) {
                    Object obj3 = c0Var.f26126a;
                    if (obj3 == null) {
                        c0Var.f26126a = th3;
                    } else {
                        a5.f((Throwable) obj3, th3);
                    }
                }
            }
            while (it.hasNext()) {
                cVar2 = (kg.c) it.next();
                fVar.f34561a = c0Var;
                fVar.f34562b = it;
                fVar.f34564d = 2;
                if (cVar2.invoke(fVar) == obj2) {
                    return obj2;
                }
            }
            th2 = (Throwable) c0Var.f26126a;
            if (th2 == null) {
                return vf.r.f34459a;
            }
            throw th2;
        }
        n5.y(obj);
        ArrayList arrayList = new ArrayList();
        af.f1 f1Var = new af.f1(list, arrayList, (ag.c) null, 16);
        fVar.f34561a = arrayList;
        fVar.f34564d = 1;
        if (kVar.a(f1Var, fVar) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        c0Var = new kotlin.jvm.internal.c0();
        it = list2.iterator();
        while (it.hasNext()) {
            cVar2 = (kg.c) it.next();
            fVar.f34561a = c0Var;
            fVar.f34562b = it;
            fVar.f34564d = 2;
            if (cVar2.invoke(fVar) == obj2) {
                return obj2;
            }
        }
        th2 = (Throwable) c0Var.f26126a;
        if (th2 == null) {
            return vf.r.f34459a;
        }
        throw th2;
    }

    public static qc e(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("0.17.2")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(61013L, "1008dd5bfd113640f02ac658b7268fa701b651e708ca4570a4937efec6dcd746537fe8e841daaeda2a1bdb108e8fdefc07085d93b0b1cd26398042fd79b3a452"));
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
        File file7 = new File(file2, "McHostOriginalServiceDiscovery.jar");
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
        InputStream resourceAsStream = rc.class.getResourceAsStream("/mchost-compat/original-service-discovery.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new ab(17), 30), "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da")) {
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
                    return new qc(arrayList.size());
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

    public static final boolean g(c1.d dVar, float f10, float f11) {
        float f12 = dVar.f2942a;
        if (f10 > dVar.f2944c || f12 > f10) {
            return false;
        }
        return f11 <= dVar.f2945d && dVar.f2943b <= f11;
    }

    public static y4.c h(GetTopicsResponse response) {
        kotlin.jvm.internal.m.f(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicJ = i3.i.j(it.next());
            arrayList.add(new y4.d(topicJ.getTopicId(), topicJ.getTaxonomyVersion(), topicJ.getModelVersion()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = response.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            EncryptedTopic encryptedTopicA = com.google.android.gms.internal.ads.qa.a(it2.next());
            byte[] encryptedTopic = encryptedTopicA.getEncryptedTopic();
            kotlin.jvm.internal.m.e(encryptedTopic, "encryptedTopic.encryptedTopic");
            String keyIdentifier = encryptedTopicA.getKeyIdentifier();
            kotlin.jvm.internal.m.e(keyIdentifier, "encryptedTopic.keyIdentifier");
            byte[] encapsulatedKey = encryptedTopicA.getEncapsulatedKey();
            kotlin.jvm.internal.m.e(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new y4.a(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new y4.c(arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final b5.l i(androidx.room.m0 db2, String[] strArr, kg.c cVar) {
        kotlin.jvm.internal.m.f(db2, "db");
        androidx.room.j invalidationTracker = db2.getInvalidationTracker();
        String[] tables = (String[]) Arrays.copyOf(strArr, strArr.length);
        invalidationTracker.getClass();
        kotlin.jvm.internal.m.f(tables, "tables");
        androidx.room.m1 m1Var = invalidationTracker.f1641c;
        vf.g gVarG = m1Var.g(tables);
        String[] resolvedTableNames = (String[]) gVarG.f34445a;
        int[] tableIds = (int[]) gVarG.f34446b;
        kotlin.jvm.internal.m.f(resolvedTableNames, "resolvedTableNames");
        kotlin.jvm.internal.m.f(tableIds, "tableIds");
        xg.g fVar = new d6.f(new af.k2((Object) m1Var, (Object) tableIds, (Object) resolvedTableNames, (ag.c) (0 == true ? 1 : 0), 6));
        androidx.room.p pVar = invalidationTracker.f1647i;
        androidx.room.m mVar = pVar != null ? new androidx.room.m(0, pVar.f1719h, resolvedTableNames) : null;
        if (mVar != null) {
            fVar = xg.k.t(fVar, mVar);
        }
        return new b5.l(xg.k.g(fVar, -1), db2, cVar);
    }

    public static final void j(ph.n nVar, ph.y yVar) throws IOException {
        try {
            IOException iOException = null;
            for (ph.y yVar2 : nVar.g(yVar)) {
                try {
                    if (nVar.h(yVar2).f23347c) {
                        j(nVar, yVar2);
                    }
                    nVar.d(yVar2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final a6.j k(a6.r rVar) {
        kotlin.jvm.internal.m.f(rVar, "<this>");
        return new a6.j(rVar.f222a, rVar.f240t);
    }

    public static final h1.f m() {
        h1.f fVar = f4765a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.CloudDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(19.35f, 10.04f);
        gVarG.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        gVarG.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        gVarG.d(2.34f, 8.36f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.91f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        gVarG.g(13.0f);
        gVarG.e(2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, -2.24f, 5.0f, -5.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        gVarG.c();
        gVarG.j(17.0f, 13.0f);
        gVarG.i(-5.0f, 5.0f);
        gVarG.i(-5.0f, -5.0f);
        gVarG.g(3.0f);
        gVarG.n(9.0f);
        gVarG.g(4.0f);
        gVarG.o(4.0f);
        gVarG.g(3.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4765a = fVarB;
        return fVarB;
    }

    public static final h1.f n() {
        h1.f fVar = f4766b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(13.0f, 3.0f);
        gVarG.e(-4.97f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -9.0f, 4.03f, -9.0f, 9.0f);
        gVarG.h(1.0f, 12.0f);
        gVarG.i(3.89f, 3.89f);
        gVarG.i(0.07f, 0.14f);
        gVarG.h(9.0f, 12.0f);
        gVarG.h(6.0f, 12.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        gVarG.l(7.0f, 3.13f, 7.0f, 7.0f);
        gVarG.l(-3.13f, 7.0f, -7.0f, 7.0f);
        gVarG.e(-1.93f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.68f, -0.79f, -4.94f, -2.06f);
        gVarG.i(-1.42f, 1.42f);
        gVarG.d(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        gVarG.e(4.97f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 9.0f, -4.03f, 9.0f, -9.0f);
        gVarG.l(-4.03f, -9.0f, -9.0f, -9.0f);
        gVarG.c();
        gVarG.j(12.0f, 8.0f);
        gVarG.o(5.0f);
        gVarG.i(4.28f, 2.54f);
        gVarG.i(0.72f, -1.21f);
        gVarG.i(-3.5f, -2.08f);
        gVarG.h(13.5f, 8.0f);
        gVarG.h(12.0f, 8.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4766b = fVarB;
        return fVarB;
    }

    public static final Class o(qg.c cVar) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        Class clsA = ((kotlin.jvm.internal.e) cVar).a();
        kotlin.jvm.internal.m.d(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class p(qg.c cVar) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        Class clsA = ((kotlin.jvm.internal.e) cVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static final h1.f q() {
        h1.f fVar = f4767c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.PhoneAndroid", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(16.0f, 1.0f);
        gVar.h(8.0f, 1.0f);
        gVar.d(6.34f, 1.0f, 5.0f, 2.34f, 5.0f, 4.0f);
        gVar.o(16.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        gVar.g(8.0f);
        gVar.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f, -1.34f, 3.0f, -3.0f);
        gVar.h(19.0f, 4.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        gVar.c();
        gVar.j(14.0f, 21.0f);
        gVar.g(-4.0f);
        gVar.o(-1.0f);
        gVar.g(4.0f);
        gVar.o(1.0f);
        gVar.c();
        gVar.j(17.25f, 18.0f);
        gVar.h(6.75f, 18.0f);
        gVar.h(6.75f, 4.0f);
        gVar.g(10.5f);
        gVar.o(14.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4767c = fVarB;
        return fVarB;
    }

    public static final h1.f r() {
        h1.f fVar = f4768d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Terminal", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 4.0f);
        gVar.f(4.0f);
        gVar.d(2.89f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        gVar.o(12.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        gVar.g(16.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.n(6.0f);
        gVar.d(22.0f, 4.9f, 21.11f, 4.0f, 20.0f, 4.0f);
        gVar.c();
        gVar.j(20.0f, 18.0f);
        gVar.f(4.0f);
        gVar.n(8.0f);
        gVar.g(16.0f);
        gVar.n(18.0f);
        gVar.c();
        gVar.j(18.0f, 17.0f);
        gVar.g(-6.0f);
        gVar.o(-2.0f);
        gVar.g(6.0f);
        gVar.n(17.0f);
        gVar.c();
        gVar.j(7.5f, 17.0f);
        gVar.i(-1.41f, -1.41f);
        gVar.h(8.67f, 13.0f);
        gVar.i(-2.59f, -2.59f);
        gVar.h(7.5f, 9.0f);
        gVar.i(4.0f, 4.0f);
        gVar.h(7.5f, 17.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4768d = fVarB;
        return fVarB;
    }

    public static void v(int i4, int i10) {
        String strF;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strF = jg.F("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
                }
                strF = jg.F("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void w(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(y(i4, i10, "index"));
        }
    }

    public static void x(int i4, int i10, int i11) {
        String strY;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strY = y(i4, i11, "start index");
            } else {
                strY = (i10 < 0 || i10 > i11) ? y(i10, i11, "end index") : jg.F("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strY);
        }
    }

    public static String y(int i4, int i10, String str) {
        if (i4 < 0) {
            return jg.F("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return jg.F("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
    }

    public abstract boolean f(r1.h hVar);

    public abstract Object l(r1.h hVar);

    public abstract void s();

    public abstract void t();

    public abstract void u();
}
