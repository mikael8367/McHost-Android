package cf;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hh f3909a = new hh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vf.k f3910b = j5.z(new af.w0(11));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vf.k f3911c = j5.z(new af.w0(12));

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(13), 30);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021e  */
    /* JADX WARN: Code duplicated, block: B:104:0x024d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0257  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:5: B:76:0x0163->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[LOOP:6: B:92:0x01a3->B:136:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[LOOP:2: B:47:0x00ec->B:48:0x00ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x013f  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0169  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:91:0x019f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e9  */
    public final List a(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        ArrayList arrayList;
        int size;
        int i10;
        Set setS0;
        int iHashCode;
        Set set;
        Iterator it;
        xf xfVar;
        yf yfVar;
        Set set2;
        Iterator it2;
        int i11 = 0;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (minecraft.equals("1.20.1") && q7Var == q7.f4673b && wf.l.W(new String[]{"47.2.21", "47.4.0", "47.4.20"}).contains(str) && i4 == 17) {
            File file2 = new File(file, "mods");
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
                ArrayList arrayList2 = new ArrayList();
                int length = fileArrListFiles.length;
                while (i11 < length) {
                    File file3 = fileArrListFiles[i11];
                    int i12 = i11;
                    if (a4.a.w(file3, file3, "jar")) {
                        arrayList2.add(file3);
                    }
                    i11 = i12 + 1;
                }
                int size2 = arrayList2.size();
                if (1 <= size2 && size2 < 513) {
                    if (arrayList2.isEmpty()) {
                        arrayList = new ArrayList(wf.n.T(arrayList2, 10));
                        i10 = 0;
                        for (size = arrayList2.size(); i10 < size; size = size) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            File file4 = (File) obj;
                            kotlin.jvm.internal.m.c(file4);
                            arrayList.add(d.m(file4, "SHA-256", new af.w0(8)));
                        }
                        setS0 = wf.m.S0(arrayList);
                        if (minecraft.equals("1.20.1") && q7Var == q7.f4673b && i4 == 17) {
                            iHashCode = str.hashCode();
                            if (iHashCode != 524171782) {
                                if (iHashCode != 524231363) {
                                    if (setS0.contains("e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b")) {
                                        set2 = setS0;
                                        if ((set2 instanceof Collection) || !set2.isEmpty()) {
                                            it2 = set2.iterator();
                                            while (it2.hasNext()) {
                                                if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                                }
                                            }
                                        }
                                        xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                        if (str.equals("47.2.21")) {
                                            yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                        } else {
                                            yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                        }
                                        List<wf> listF = f0.f(file, th.E(yfVar));
                                        ArrayList arrayList3 = new ArrayList(wf.n.T(listF, 10));
                                        for (wf wfVar : listF) {
                                            if (wfVar.f5211g == 0 || wfVar.f5212h) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            String str2 = wfVar.f5205a;
                                            String str3 = wfVar.f5206b;
                                            String str4 = wfVar.f5207c;
                                            String str5 = wfVar.f5208d;
                                            List list = wfVar.f5209e;
                                            ArrayList arrayList4 = new ArrayList(wf.n.T(list, 10));
                                            Iterator it3 = list.iterator();
                                            while (it3.hasNext()) {
                                                arrayList4.add(((vf) it3.next()).f5102a);
                                            }
                                            arrayList3.add(new gh(str2, str3, str4, str5, arrayList4, wfVar.f5210f));
                                        }
                                        return arrayList3;
                                    }
                                } else if (setS0.contains("e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b")) {
                                    set2 = setS0;
                                    if (set2 instanceof Collection) {
                                        it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                            }
                                        }
                                    } else {
                                        it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                            }
                                        }
                                    }
                                    xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                    if (str.equals("47.2.21")) {
                                        yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                    } else {
                                        yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                    }
                                    List<wf> listF2 = f0.f(file, th.E(yfVar));
                                    ArrayList arrayList5 = new ArrayList(wf.n.T(listF2, 10));
                                    while (r0.hasNext()) {
                                        if (wfVar.f5211g == 0) {
                                        }
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    return arrayList5;
                                }
                            } else if (str.equals("47.2.21") && setS0.contains("823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469")) {
                                set = setS0;
                                if ((set instanceof Collection) || !set.isEmpty()) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((Set) f3910b.getValue()).contains((String) it.next())) {
                                        }
                                    }
                                }
                                xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                if (str.equals("47.2.21")) {
                                    yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                } else {
                                    yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                }
                                List<wf> listF3 = f0.f(file, th.E(yfVar));
                                ArrayList arrayList6 = new ArrayList(wf.n.T(listF3, 10));
                                while (r0.hasNext()) {
                                    if (wfVar.f5211g == 0) {
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                                return arrayList6;
                            }
                        }
                    } else {
                        int size3 = arrayList2.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj2 = arrayList2.get(i13);
                            i13++;
                            File file5 = (File) obj2;
                            if (!file5.isFile() || Files.isSymbolicLink(file5.toPath()) || !kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                            }
                        }
                        arrayList = new ArrayList(wf.n.T(arrayList2, 10));
                        i10 = 0;
                        while (i10 < size) {
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            File file6 = (File) obj3;
                            kotlin.jvm.internal.m.c(file6);
                            arrayList.add(d.m(file6, "SHA-256", new af.w0(8)));
                        }
                        setS0 = wf.m.S0(arrayList);
                        if (minecraft.equals("1.20.1")) {
                            iHashCode = str.hashCode();
                            if (iHashCode != 524171782) {
                                if (iHashCode != 524231363) {
                                    if (setS0.contains("e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b")) {
                                        set2 = setS0;
                                        if (set2 instanceof Collection) {
                                            it2 = set2.iterator();
                                            while (it2.hasNext()) {
                                                if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                                }
                                            }
                                        } else {
                                            it2 = set2.iterator();
                                            while (it2.hasNext()) {
                                                if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                                }
                                            }
                                        }
                                        xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                        if (str.equals("47.2.21")) {
                                            yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                        } else {
                                            yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                        }
                                        List<wf> listF4 = f0.f(file, th.E(yfVar));
                                        ArrayList arrayList7 = new ArrayList(wf.n.T(listF4, 10));
                                        while (r0.hasNext()) {
                                            if (wfVar.f5211g == 0) {
                                            }
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        return arrayList7;
                                    }
                                } else if (setS0.contains("e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b")) {
                                    set2 = setS0;
                                    if (set2 instanceof Collection) {
                                        it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                            }
                                        }
                                    } else {
                                        it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (!((Set) f3911c.getValue()).contains((String) it2.next())) {
                                            }
                                        }
                                    }
                                    xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                    if (str.equals("47.2.21")) {
                                        yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                    } else {
                                        yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                    }
                                    List<wf> listF5 = f0.f(file, th.E(yfVar));
                                    ArrayList arrayList8 = new ArrayList(wf.n.T(listF5, 10));
                                    while (r0.hasNext()) {
                                        if (wfVar.f5211g == 0) {
                                        }
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    return arrayList8;
                                }
                            } else if (str.equals("47.2.21")) {
                                set = setS0;
                                if (set instanceof Collection) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((Set) f3910b.getValue()).contains((String) it.next())) {
                                        }
                                    }
                                } else {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((Set) f3910b.getValue()).contains((String) it.next())) {
                                        }
                                    }
                                }
                                xfVar = new xf("META-INF/mods.toml", "08b179ea0d3936b9da65424ad400f86d0c9206dbd04525df12a5d89e74505bac", "83ef433fc5032569083131c04a771e42625f974b24f6537e2375f5307177fffc", 834, new androidx.room.h(1, this, hh.class, "transform", "transform$app_release([B)[B", 0, 20));
                                if (str.equals("47.2.21")) {
                                    yfVar = new yf("reviewed-client-initializer-preserved-forge-data-141", 999646L, "823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469", th.E(new xf("META-INF/mods.toml", "a56d995747f107d58fbb9d0468796d275d3b581d49767d34f829ba2853cb1b51", "90c6e357fcbfa7c750a06d4aa4313ef335534c86546bcdc22d32fef930e68a7a", 834, new androidx.room.h(1, this, hh.class, "transform141", "transform141$app_release([B)[B", 0, 21))), 0, 224);
                                } else {
                                    yfVar = new yf("reviewed-client-initializer-preserved-forge-data-153", 1004144L, "e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b", th.E(xfVar), 0, 224);
                                }
                                List<wf> listF6 = f0.f(file, th.E(yfVar));
                                ArrayList arrayList9 = new ArrayList(wf.n.T(listF6, 10));
                                while (r0.hasNext()) {
                                    if (wfVar.f5211g == 0) {
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                                return arrayList9;
                            }
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }
}
