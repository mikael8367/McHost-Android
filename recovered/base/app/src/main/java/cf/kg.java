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
public final class kg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kg f4166a = new kg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vf.k f4167b = j5.z(new af.w0(10));

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(7), 30);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:5: B:64:0x012c->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[LOOP:2: B:47:0x00d8->B:48:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    public final List a(File file, String mc2, q7 q7Var, String str, int i4) throws Throwable {
        File[] fileArrListFiles;
        ArrayList arrayList;
        int size;
        int i10;
        Set setS0;
        Set set;
        Iterator it;
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.20.1") && q7Var == q7.f4673b && str.equals("47.4.16") && i4 == 17) {
            File file2 = new File(file, "mods");
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file3 : fileArrListFiles) {
                    if (a4.a.w(file3, file3, "jar")) {
                        arrayList2.add(file3);
                    }
                }
                int size2 = arrayList2.size();
                if (1 <= size2 && size2 < 513) {
                    if (arrayList2.isEmpty()) {
                        arrayList = new ArrayList(wf.n.T(arrayList2, 10));
                        size = arrayList2.size();
                        i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            File file4 = (File) obj;
                            kotlin.jvm.internal.m.c(file4);
                            arrayList.add(d.m(file4, "SHA-256", new af.w0(8)));
                        }
                        setS0 = wf.m.S0(arrayList);
                        if (mc2.equals("1.20.1") && q7Var == q7.f4673b && str.equals("47.4.16") && i4 == 17 && setS0.contains("0062e9bc6212f028402cd67bc107b2cc4b19e0875022c2ab73403c7733bf2966")) {
                            set = setS0;
                            if ((set instanceof Collection) || !set.isEmpty()) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((Set) f4167b.getValue()).contains((String) it.next())) {
                                    }
                                }
                            }
                            List<wf> listF = f0.f(file, th.E(new yf("reviewed-client-animation-preserved-forge-data-200", 330100L, "0062e9bc6212f028402cd67bc107b2cc4b19e0875022c2ab73403c7733bf2966", th.F(new xf("META-INF/mods.toml", "007b237eea4884daa6de248e882317c4ce7eeb590045e7c2c60774365ab90f16", "a65051bd6b2fd3171aa07a5583a24a07dccb0712e5be348ab9c2787cfb34f39f", 4899, new androidx.room.h(1, this, kg.class, "transformDescriptor", "transformDescriptor$app_release([B)[B", 0, 14)), new xf("holdmyitems.mixins.json", "a2857aeefc3917a8dc8e9fd42b00c25e458928992581fdd1cfca3d9c72c8f555", "bd4ca71d2b4fa7cbbb00ed478deb75c2155693a3c8c428a08f452da3cc96465c", 404, new androidx.room.h(1, this, kg.class, "transformMixins", "transformMixins$app_release([B)[B", 0, 15))), 0, 224)));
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
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    arrayList4.add(((vf) it2.next()).f5102a);
                                }
                                arrayList3.add(new gh(str2, str3, str4, str5, arrayList4, wfVar.f5210f));
                            }
                            return arrayList3;
                        }
                    } else {
                        int size3 = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            Object obj2 = arrayList2.get(i11);
                            i11++;
                            File file5 = (File) obj2;
                            if (!file5.isFile() || Files.isSymbolicLink(file5.toPath()) || !kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                            }
                        }
                        arrayList = new ArrayList(wf.n.T(arrayList2, 10));
                        size = arrayList2.size();
                        i10 = 0;
                        while (i10 < size) {
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            File file6 = (File) obj3;
                            kotlin.jvm.internal.m.c(file6);
                            arrayList.add(d.m(file6, "SHA-256", new af.w0(8)));
                        }
                        setS0 = wf.m.S0(arrayList);
                        if (mc2.equals("1.20.1")) {
                            set = setS0;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((Set) f4167b.getValue()).contains((String) it.next())) {
                                    }
                                }
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((Set) f4167b.getValue()).contains((String) it.next())) {
                                    }
                                }
                            }
                            List<wf> listF2 = f0.f(file, th.E(new yf("reviewed-client-animation-preserved-forge-data-200", 330100L, "0062e9bc6212f028402cd67bc107b2cc4b19e0875022c2ab73403c7733bf2966", th.F(new xf("META-INF/mods.toml", "007b237eea4884daa6de248e882317c4ce7eeb590045e7c2c60774365ab90f16", "a65051bd6b2fd3171aa07a5583a24a07dccb0712e5be348ab9c2787cfb34f39f", 4899, new androidx.room.h(1, this, kg.class, "transformDescriptor", "transformDescriptor$app_release([B)[B", 0, 14)), new xf("holdmyitems.mixins.json", "a2857aeefc3917a8dc8e9fd42b00c25e458928992581fdd1cfca3d9c72c8f555", "bd4ca71d2b4fa7cbbb00ed478deb75c2155693a3c8c428a08f452da3cc96465c", 404, new androidx.room.h(1, this, kg.class, "transformMixins", "transformMixins$app_release([B)[B", 0, 15))), 0, 224)));
                            ArrayList arrayList5 = new ArrayList(wf.n.T(listF2, 10));
                            while (r0.hasNext()) {
                                if (wfVar.f5211g == 0) {
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            return arrayList5;
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }
}
