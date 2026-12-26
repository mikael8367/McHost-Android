package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.SequenceInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f3317a = new bi();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3318b = wf.z.p0(new vf.g(w.JRE8, new ai(8, "pojav-8u442-r1", th.E(new zh(19475872, "https://mchostapp.com/runtime/java8-classes-8u442-r1.tar.xz", "d09b7e445de462434b614b3f4d22bc79690a7fcd67005b2d09d1db9617a8ad96")), 75709832)), new vf.g(w.JRE17, new ai(17, "termux-openjdk-2026-04-21-r1", th.F(new zh(ServiceProvider.HTTP_CACHE_DISK_SIZE, "https://mchostapp.com/runtime/java17-classes-17.0.19-r1.tar.xz.part1", "7221fea43d705917caa202857d9cf73e90f092dfe352cfc5aae8d95ca42310dd"), new zh(4574052, "https://mchostapp.com/runtime/java17-classes-17.0.19-r1.tar.xz.part2", "e7398b750979030ad29e1d606cb71c0cf1e8b32962b31c5e26a1d3acda0df755")), 132693115)), new vf.g(w.JRE21, new ai(21, "termux-openjdk-2026-04-21-r1", th.F(new zh(ServiceProvider.HTTP_CACHE_DISK_SIZE, "https://mchostapp.com/runtime/java21-classes-21.0.11-r1.tar.xz.part1", "bca9b653e8e57cdcdb71baba32cc0248d8a4139cf95813bd5b312216f4c56fb0"), new zh(6175856, "https://mchostapp.com/runtime/java21-classes-21.0.11-r1.tar.xz.part2", "3f787753cf1121ee99b492658448deaa8199a4a154439f430927fe3075096bc3")), 144670072)), new vf.g(w.JRE25, new ai(25, "termux-openjdk-2026-04-21-r1", th.F(new zh(ServiceProvider.HTTP_CACHE_DISK_SIZE, "https://mchostapp.com/runtime/java25-classes-25.0.3-r1.tar.xz.part1", "fee0afbc8838da532024f77441932f4f01e7d9a8a8bdb9caf7b74a1ccc339023"), new zh(10356560, "https://mchostapp.com/runtime/java25-classes-25.0.3-r1.tar.xz.part2", "98aa028ee71f81ba17d9d94f81cd2a1cf05a7e31e6702a9e02270be4fe823e1d")), 148091998)));

    public static final void a(bi biVar, String url, kg.c cVar) {
        biVar.getClass();
        kotlin.jvm.internal.m.f(url, "url");
        uf ufVar = new uf(null, new af.p2(url, 13), null, new bf.c(8), 12);
        try {
            cVar.invoke(ufVar);
            ufVar.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(ufVar, th2);
                throw th3;
            }
        }
    }

    public static void b(File file, String label, ArrayList arrayList) throws IOException {
        kotlin.jvm.internal.m.f(label, "label");
        File canonicalFile = file.getCanonicalFile();
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(new BufferedInputStream(new FileInputStream((File) obj), 8192));
        }
        SequenceInputStream sequenceInputStream = new SequenceInputStream(Collections.enumeration(arrayList2));
        try {
            xh.c cVar = new xh.c(new oi.p(sequenceInputStream));
            try {
                for (xh.b bVarL0 = cVar.l0(); bVarL0 != null; bVarL0 = cVar.l0()) {
                    File canonicalFile2 = new File(canonicalFile, bVarL0.f36226a).getCanonicalFile();
                    if (!kotlin.jvm.internal.m.a(canonicalFile2, canonicalFile)) {
                        String path = canonicalFile2.getPath();
                        kotlin.jvm.internal.m.e(path, "getPath(...)");
                        if (!sg.r.Y(path, canonicalFile.getPath() + File.separator, false)) {
                            throw new SecurityException("Unsafe " + label + " archive entry: " + bVarL0.f36226a);
                        }
                    }
                    byte b10 = bVarL0.f36229d;
                    if (b10 == 50 || b10 == 49) {
                        throw new SecurityException("Unexpected link in " + label + " archive: " + bVarL0.f36226a);
                    }
                    if (bVarL0.b()) {
                        canonicalFile2.mkdirs();
                    } else {
                        File parentFile = canonicalFile2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(canonicalFile2);
                        try {
                            s5.r.g(cVar, fileOutputStream, 8192);
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        v6.a.e(sequenceInputStream, th);
                        throw th4;
                    }
                }
                cVar.close();
                sequenceInputStream.close();
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    v6.a.e(cVar, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            throw th7;
        }
    }

    public static String e(File file) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new of(20), 30);
                }
                messageDigest.update(bArr, 0, i4);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final void c(Context context, File file, w wVar, kg.c cVar, kg.c cVar2) throws Exception {
        File file2;
        File file3;
        pg.f fVar;
        kg.c onProgress = cVar;
        kotlin.jvm.internal.m.f(onProgress, "onProgress");
        File cacheDir = context.getCacheDir();
        kotlin.jvm.internal.m.e(cacheDir, "getCacheDir(...)");
        ai spec = (ai) wf.z.m0(wVar, f3318b);
        LinkedHashMap linkedHashMap = l5.f4208a;
        File fileG = n5.g(file, wVar);
        androidx.room.i0 i0Var = new androidx.room.i0(2, this, bi.class, "httpFetch", "httpFetch(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0, 2);
        kotlin.jvm.internal.m.f(spec, "spec");
        int i4 = spec.f3246a;
        List list = spec.f3248c;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((zh) it.next()).f5449a;
            arrayList.add(new File(cacheDir, sg.k.M0('/', str, str)));
        }
        pg.g gVarA = th.A(list);
        ArrayList arrayList2 = new ArrayList();
        pg.f it2 = gVarA.iterator();
        while (it2.f29952c) {
            Object next = it2.next();
            int iIntValue = ((Number) next).intValue();
            if (((File) arrayList.get(iIntValue)).isFile()) {
                file3 = cacheDir;
                fVar = it2;
                if (((File) arrayList.get(iIntValue)).length() != ((zh) list.get(iIntValue)).f5450b || !kotlin.jvm.internal.m.a(e((File) arrayList.get(iIntValue)), ((zh) list.get(iIntValue)).f5451c)) {
                }
                cacheDir = file3;
                it2 = fVar;
            } else {
                file3 = cacheDir;
                fVar = it2;
            }
            arrayList2.add(next);
            cacheDir = file3;
            it2 = fVar;
        }
        File file4 = cacheDir;
        int size = arrayList2.size();
        int i10 = 0;
        long j = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            j += ((zh) list.get(((Number) obj).intValue())).f5450b;
        }
        long j10 = j + spec.f3249d + 67108864;
        if (file4.getUsableSpace() < j10) {
            throw new IllegalStateException(a4.a.g(j10 / ((long) 1048576), " MB of free storage.", x8.b.d("Java ", i4, " needs about ")));
        }
        String strE = l.c.e(i4, "Java ");
        if (!arrayList2.isEmpty()) {
            cVar2.invoke(qf.c.b(new Object[]{strE}, R.string.cf_p_downloading, "Downloading %1$s…"));
        }
        kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
        long j11 = 0;
        for (Iterator it3 = list.iterator(); it3.hasNext(); it3 = it3) {
            j11 += ((zh) it3.next()).f5450b;
        }
        long j12 = j11;
        int i11 = 0;
        long j13 = 0;
        for (int size2 = arrayList2.size(); i11 < size2; size2 = size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            j13 += ((zh) list.get(((Number) obj2).intValue())).f5450b;
        }
        b0Var.f26124a = j12 - j13;
        kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
        a0Var.f26120a = -1;
        int size3 = arrayList2.size();
        int i12 = 0;
        while (i12 < size3) {
            int i13 = i12 + 1;
            int iIntValue2 = ((Number) arrayList2.get(i12)).intValue();
            zh zhVar = (zh) list.get(iIntValue2);
            File file5 = (File) arrayList.get(iIntValue2);
            file5.delete();
            try {
                kotlin.jvm.internal.b0 b0Var2 = new kotlin.jvm.internal.b0();
                File file6 = fileG;
                int i14 = size3;
                i0Var.invoke(zhVar.f5449a, new yh(file5, b0Var2, zhVar, strE, b0Var, spec, onProgress, a0Var, cVar2));
                file2 = file5;
                try {
                    if (b0Var2.f26124a != zhVar.f5450b) {
                        throw new IllegalStateException(strE + " download was interrupted. Please retry.");
                    }
                    if (!kotlin.jvm.internal.m.a(e(file2), zhVar.f5451c)) {
                        throw new IllegalStateException(strE + " download is damaged. Please retry.");
                    }
                    b0Var.f26124a += b0Var2.f26124a;
                    fileG = file6;
                    onProgress = cVar;
                    i12 = i13;
                    size3 = i14;
                } catch (Exception e10) {
                    e = e10;
                    file2.delete();
                    throw e;
                }
            } catch (Exception e11) {
                e = e11;
                file2 = file5;
            }
        }
        File file7 = fileG;
        try {
            cVar2.invoke(qf.c.b(new Object[]{Integer.valueOf(i4)}, R.string.t_4517d4d713, "Preparing Java %1$s runtime..."));
            b(file, strE, arrayList);
            if (!file7.isFile()) {
                throw new IllegalStateException(strE + " class library is incomplete.");
            }
            int size4 = arrayList.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj3 = arrayList.get(i15);
                i15++;
                ((File) obj3).delete();
            }
        } catch (Throwable th2) {
            int size5 = arrayList.size();
            int i16 = 0;
            while (i16 < size5) {
                Object obj4 = arrayList.get(i16);
                i16++;
                ((File) obj4).delete();
            }
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public final boolean d(Context context, w wVar) {
        kotlin.jvm.internal.m.f(context, "context");
        File cacheDir = context.getCacheDir();
        kotlin.jvm.internal.m.e(cacheDir, "getCacheDir(...)");
        ai spec = (ai) wf.z.m0(wVar, f3318b);
        androidx.room.i0 i0Var = new androidx.room.i0(2, this, bi.class, "httpFetch", "httpFetch(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0, 3);
        kotlin.jvm.internal.m.f(spec, "spec");
        for (zh zhVar : spec.f3248c) {
            String str = zhVar.f5449a;
            String str2 = zhVar.f5451c;
            long j = zhVar.f5450b;
            File file = new File(cacheDir, sg.k.M0('/', str, str));
            if (!file.isFile() || file.length() != j || !kotlin.jvm.internal.m.a(e(file), str2)) {
                File file2 = new File(cacheDir, file.getName() + ".ahead");
                try {
                    kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
                    i0Var.invoke(zhVar.f5449a, new af.h0(2, file2, b0Var, zhVar));
                    if (b0Var.f26124a == j && kotlin.jvm.internal.m.a(e(file2), str2)) {
                        file.delete();
                        if (!file2.renameTo(file)) {
                            return false;
                        }
                        file2.delete();
                    }
                    file2.delete();
                    return false;
                } finally {
                    file2.delete();
                }
            }
        }
        return true;
    }
}
