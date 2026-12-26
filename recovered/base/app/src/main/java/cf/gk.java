package cf;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f3826a = new sg.i("-Xm[sxn][0-9]+[kKmMgG]?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f3827b = new sg.i("-D(fml|forge|neoforge|fabric|mixin|log4j2|terraforged|crafttweaker|mcp)\\.[A-Za-z0-9_.-]{1,80}=[A-Za-z0-9_.:,+-]{0,80}");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f3828c = wf.l.W(new String[]{"-Dfml.queryResult", "-Dlog4j2.formatMsgNoLookups", "-Dfile.encoding"});

    public static void a(File file, File file2) throws IOException {
        File file3 = new File(file2, "user_jvm_args.mchost-original.txt");
        if (file3.exists()) {
            file3.delete();
        }
        Files.move(file.toPath(), file3.toPath(), new CopyOption[0]);
    }

    public static void b(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        File file = new File(root, "user_jvm_args.txt");
        if (!file.isFile() || Files.isSymbolicLink(file.toPath())) {
            return;
        }
        if (file.length() > 65536) {
            a(file, root);
            th.E("(oversized file)");
            return;
        }
        fk fkVarC = c(hg.l.A(file));
        List list = fkVarC.f3729a;
        if (list.isEmpty() && fkVarC.f3730b.isEmpty()) {
            return;
        }
        a(file, root);
        File file2 = new File(root, ".mchost-author-jvm.txt");
        if (list.isEmpty()) {
            file2.delete();
        } else {
            hg.l.H(file2, wf.m.s0(list, "\n", null, null, null, 62));
        }
    }

    public static fk c(String str) {
        try {
            ArrayList arrayListC = ze.c(str);
            ArrayList arrayList = new ArrayList();
            int size = arrayListC.size();
            int i4 = 0;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListC.get(i10);
                i10++;
                String str2 = (String) obj;
                if (f3827b.e(str2) && !f3828c.contains(sg.k.P0(str2, '='))) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList.get(i11);
                i11++;
                if (hashSet.add(sg.k.P0((String) obj2, '='))) {
                    arrayList2.add(obj2);
                }
            }
            List listI0 = wf.m.I0(arrayList2, 32);
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayListC.size();
            while (i4 < size3) {
                Object obj3 = arrayListC.get(i4);
                i4++;
                String str3 = (String) obj3;
                if (!listI0.contains(str3) && !f3826a.e(str3)) {
                    arrayList3.add(obj3);
                }
            }
            return new fk(listI0, arrayList3);
        } catch (sc unused) {
            return new fk(wf.t.f35060a, th.E("(unreadable file)"));
        }
    }

    public static String d(File file) {
        File file2 = new File(file, "user_jvm_args.mchost-original.txt");
        if (!file2.isFile() || file2.length() > 65536) {
            return null;
        }
        fk fkVarC = c(hg.l.A(file2));
        List list = fkVarC.f3729a;
        List list2 = fkVarC.f3730b;
        if (list2.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("AUTHOR_JVM_OPTIONS: McHost sets memory and garbage collection on the phone; left out: ");
        sb2.append(sg.k.T0(240, wf.m.s0(list2, " ", null, null, null, 62)));
        sb2.append(!list.isEmpty() ? "; kept: ".concat(sg.k.T0(160, wf.m.s0(list, " ", null, null, null, 62))) : "");
        return sb2.toString();
    }
}
