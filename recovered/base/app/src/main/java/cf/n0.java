package cf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f4369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f4370d;

    static {
        Set setW = wf.l.W(new String[]{"85bb5245abb723cee7c10ae471e811266a66e5f78bd4a09a35bf45e64d463d244989c6e4d301c2b97b896e7513d75fc8000460148554a245f6e630bdf9a68c45", "dc9bc65146f41cf99c46b46216dd3645be7c45cfeb2bc7cdceaa11bcd57771cdf2c30e84ce057f12b8dbf0d54fb808143cf46d92626370011ba5112bec18e720", "a9b461e9e28871002072337adc69e829f5a59c05a39ffe1f6a27df7daff392ac25c8e5a6c01ff340b3eef99cecc42b21c012766a7c87446ca442f9ea1b04aca6"});
        f4367a = setW;
        f4368b = wf.l.W(new String[]{"31938b7e849609892ffa1710e41f2e163d11876f824452540658c4b53cd13c666dbdad8d200989461932bd9952814c5943e64252530c72bdd5d8641775151500", "de9da2344043b3e9ef9fb7dbfff5f2577b06000c4f73f2a37959a80123141169084cece19133bd299b45feaaa4648bdaca2ea085684888cc8c55cc9134a477ca", "141b8c1358083b3804f4cd43c825050a32f0d96fd1502d6f880cf4f85dc8a79d781ab521dd30154d2ea4d7cae30c9e781ecd0b9138295fb2ca2513b667cf36de", "58645f07fab0d7f4fb34810023276c5d3e6a4ab58fee9c179060d5f8435d609b8c990b402a3e5be1769ff45b10fadf4db371b2ae7eb6db7b14095ebaab379aa9"});
        f4369c = wf.d0.I(wf.d0.F(setW, "a9b461e9e28871002072337adc69e829f5a59c05a39ffe1f6a27df7daff392ac25c8e5a6c01ff340b3eef99cecc42b21c012766a7c87446ca442f9ea1b04aca6"), "2bd2ed0cee22305b7ff49597c103a57c8fbe5f64be54a906796d48b589862626c951ff4cbf5cb1ed764a4d6479d69c3077594e693b7a291240eeea2bb3132b0c");
        f4370d = wf.l.W(new String[]{"38f0bec7967f9d354e46dacdbe7d284ef823270dc737a7388adde157c45a025e53d77e04a00a582900666b85402c461bee4b80345fc7f03edb5c2b96708442bd", "62a8d6d9f6135a0b7e201bc4ddfa696eb7231d3fb7831d6132778b34ae90051ceb05e106990a993ad42479f87dae41d4f7da60251e483c354538cad6bd1d7f34"});
    }

    public static m0 a(File file, String minecraft, q7 q7Var, String str, int i4) {
        vf.l lVar;
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        int i11;
        boolean z8;
        String str2;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (minecraft.equals("1.20.1") && i4 == 17) {
            if (q7Var == q7.f4673b && str.equals("47.4.0")) {
                lVar = new vf.l(f4370d, "d784f0b4def69f56f2d1c678bc49bd6e628af41697dce7e9f69b52437fee61fa", "/mchost-compat/chunk-requests-canary-1201.jar");
            } else {
                q7 q7Var2 = q7.f4674c;
                if (q7Var == q7Var2 && str.equals("0.16.11")) {
                    lVar = new vf.l(f4367a, "d2ad4dd4097607b8a56a45e6048b0cba97b476e6528fe2a8df05b110d81ab2ef", "/mchost-compat/chunk-requests-1201.jar");
                } else if (q7Var == q7Var2 && str.equals("0.17.2")) {
                    lVar = new vf.l(f4369c, "72509dbb7fe7d40b5919404db23c9c45cd31bcd753bf8f9c21b66db867545856", "/mchost-compat/chunk-requests-1201-loader0172.jar");
                } else if (q7Var == q7Var2 && str.equals("0.19.5")) {
                    lVar = new vf.l(f4368b, "97bee3fbc96f9cf462af9db8c5a75c33bce969c591ea08240ec90f6d926d05d2", "/mchost-compat/chunk-requests-1201-lithium0114.jar");
                }
            }
            Set set = (Set) lVar.f34455a;
            String str3 = (String) lVar.f34456b;
            String str4 = (String) lVar.f34457c;
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                File file2 = new File(file, "mods");
                if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file3 : fileArrListFiles) {
                        if (a4.a.w(file3, file3, "jar")) {
                            arrayList.add(file3);
                        }
                    }
                    int size = arrayList.size();
                    if (1 <= size && size < 513) {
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
                            long length = ((File) obj2).length();
                            if (1 <= length && length < 67108865) {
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
                            arrayList2 = arrayList2;
                        }
                        Set set2 = set;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it = set2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                String str5 = (String) it.next();
                                Collection collectionValues = linkedHashMap.values();
                                if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                                    i10 = 0;
                                } else {
                                    Iterator it2 = collectionValues.iterator();
                                    i10 = 0;
                                    while (it2.hasNext()) {
                                        if (kotlin.jvm.internal.m.a((String) it2.next(), str5) && (i10 = i10 + 1) < 0) {
                                            th.M();
                                            throw null;
                                        }
                                    }
                                }
                                if (i10 != 1) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                        if (z2) {
                            return null;
                        }
                        File file6 = new File(file2, "McHostChunkRequestLifecycle.jar");
                        if (file6.exists() || Files.isSymbolicLink(file6.toPath())) {
                            return null;
                        }
                        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 < 16 ? 16 : iJ1);
                        int size5 = arrayList.size();
                        int i15 = 0;
                        while (i15 < size5) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            File file7 = (File) obj4;
                            a4.a.p(file7, file7, "SHA-256", linkedHashMap2, obj4);
                        }
                        InputStream resourceAsStream = n0.class.getResourceAsStream(str4);
                        if (resourceAsStream == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        int i16 = 65537;
                        try {
                            byte[] bArr = new byte[65537];
                            int i17 = 0;
                            while (true) {
                                if (i17 >= i16) {
                                    i11 = i16;
                                    break;
                                }
                                i11 = i16;
                                int i18 = resourceAsStream.read(bArr, i17, i11 - i17);
                                if (i18 < 0) {
                                    break;
                                }
                                if (!(i18 > 0)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                i17 += i18;
                                i16 = i11;
                            }
                            if (!(1 <= i17 && i17 < i11)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, i17);
                            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(3), 30), str3)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!file6.createNewFile()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file6);
                            try {
                                fileOutputStream.write(bArrCopyOf);
                                fileOutputStream.getFD().sync();
                                if (!a4.a.A(fileOutputStream, file6, "SHA-256", str3)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (linkedHashMap2.isEmpty()) {
                                    z8 = true;
                                    break;
                                }
                                Iterator it3 = linkedHashMap2.entrySet().iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z8 = true;
                                        break;
                                    }
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    File file8 = (File) entry.getKey();
                                    if (!a4.a.x(file8, file8, "SHA-256", (String) entry.getValue())) {
                                        z8 = false;
                                        break;
                                    }
                                }
                                if (!z8) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                File[] fileArrListFiles2 = file2.listFiles();
                                kotlin.jvm.internal.m.c(fileArrListFiles2);
                                int i19 = 0;
                                for (File file9 : fileArrListFiles2) {
                                    if (a4.a.w(file9, file9, "jar")) {
                                        i19++;
                                    }
                                }
                                if (!(i19 == arrayList.size() + 1)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (q7Var == q7.f4673b) {
                                    str2 = "reviewed-canary-chunk-requests-1201";
                                } else if (str.equals("0.16.11")) {
                                    str2 = "reviewed-chunk-requests-1201";
                                } else {
                                    str2 = str.equals("0.17.2") ? "reviewed-chunk-requests-1201-loader0172" : "reviewed-chunk-requests-1201-lithium0114";
                                }
                                return new m0(str2, arrayList.size(), str3);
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
                }
            }
        }
        return null;
    }
}
