package cf;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xh f5301a = new xh();

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(19), 30);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b9 A[LOOP:2: B:41:0x00b7->B:42:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0140  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    public final List a(File file, String mc2, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        ArrayList arrayList;
        int size;
        int i10;
        List<wf> listF;
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.19.2") && q7Var == q7.f4674c && str.equals("0.14.22") && i4 == 17) {
            File file2 = new File(file, "mods");
            if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && (fileArrListFiles = file2.listFiles()) != null) {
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
                        Set setS0 = wf.m.S0(arrayList);
                        if (mc2.equals("1.19.2") && q7Var == q7.f4674c && str.equals("0.14.22") && i4 == 17 && setS0.contains("efed6d564e44cd0cb71f9d69478962dae6b60ced1112a3a2d6dd4bf6965d9e14") && setS0.contains("a39a8bee3c4a424c013ebad7b347675c31078a7abd656c9b26618c3f0dfec6bc")) {
                            listF = f0.f(file, th.E(new yf("reviewed-levelz-wthit-client-role-v1", 421367L, "efed6d564e44cd0cb71f9d69478962dae6b60ced1112a3a2d6dd4bf6965d9e14", th.E(new xf("fabric.mod.json", "51bb410129a8a12ce94a1518d75fd2a6b11804586127815fa228e85b4b02be93", "19b5afc012e576af14be1aa9b58d2e488940a7e048fd08d4e10f026b8568f0db", 1358, new androidx.room.h(1, this, xh.class, "transform", "transform$app_release([B)[B", 0, 23))), 0, 160)));
                            if (!listF.isEmpty()) {
                                for (wf wfVar : listF) {
                                    if (!wfVar.f5212h || wfVar.f5211g != 0 || !wfVar.f5210f) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                }
                            }
                            return listF;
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
                        Set setS1 = wf.m.S0(arrayList);
                        if (mc2.equals("1.19.2")) {
                            listF = f0.f(file, th.E(new yf("reviewed-levelz-wthit-client-role-v1", 421367L, "efed6d564e44cd0cb71f9d69478962dae6b60ced1112a3a2d6dd4bf6965d9e14", th.E(new xf("fabric.mod.json", "51bb410129a8a12ce94a1518d75fd2a6b11804586127815fa228e85b4b02be93", "19b5afc012e576af14be1aa9b58d2e488940a7e048fd08d4e10f026b8568f0db", 1358, new androidx.room.h(1, this, xh.class, "transform", "transform$app_release([B)[B", 0, 23))), 0, 160)));
                            if (!listF.isEmpty()) {
                                while (r1.hasNext()) {
                                    if (!wfVar.f5212h) {
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                            return listF;
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }
}
