package cf;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class tk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zg.d f4953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ug.b2 f4954b;

    static {
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        f4953a = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.util.Map] */
    public static void a(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.m.f(context, "context");
        File[] fileArrListFiles = new File(context.getCacheDir(), "wizard-paper").listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        int length = fileArrListFiles.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            File f10 = fileArrListFiles[i10];
            kotlin.jvm.internal.m.f(f10, "f");
            if (f10.isFile() && jCurrentTimeMillis - f10.lastModified() > 604800000) {
                arrayList.add(f10);
            }
            i10++;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((File) obj).delete();
        }
        Collection collectionValues = bi.f3318b.values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            List list = ((ai) it.next()).f3248c;
            ArrayList arrayList3 = new ArrayList(wf.n.T(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = ((zh) it2.next()).f5449a;
                arrayList3.add(sg.k.M0('/', str, str));
            }
            wf.r.Y(arrayList3, arrayList2);
        }
        Set setS0 = wf.m.S0(arrayList2);
        File[] fileArrListFiles2 = context.getCacheDir().listFiles();
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        ArrayList arrayList4 = new ArrayList();
        for (File file : fileArrListFiles2) {
            if (setS0.contains(file.getName())) {
                if (file.isFile() && jCurrentTimeMillis - file.lastModified() > 604800000) {
                    arrayList4.add(file);
                }
            }
        }
        int size2 = arrayList4.size();
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            ((File) obj2).delete();
        }
    }

    public static File b(Context context, xc download) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(download, "download");
        File file = new File(context.getCacheDir(), "wizard-paper");
        file.mkdirs();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(download.a());
        sb2.append('-');
        sb2.append(download.f5276a);
        sb2.append('-');
        return new File(file, l.c.f(download.f5277b, ".jar", sb2));
    }
}
