package cf;

import android.content.Context;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z6 f4753b;

    public r8(Context context, z6 z6Var) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f4752a = context;
        this.f4753b = z6Var;
    }

    /* JADX WARN: Code duplicated, block: B:233:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:251:0x0612  */
    /* JADX WARN: Code duplicated, block: B:254:0x061f A[Catch: CancellationException -> 0x0071, Exception -> 0x0630, TRY_LEAVE, TryCatch #1 {Exception -> 0x0630, blocks: (B:252:0x0619, B:254:0x061f), top: B:281:0x0619 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x062b  */
    /* JADX WARN: Code duplicated, block: B:259:0x062f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x036d -> B:111:0x02ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:230:0x05b2 -> B:231:0x05bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:251:0x0612 -> B:281:0x0619). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:261:0x0638 -> B:260:0x0630). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0137 -> B:73:0x01d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0168 -> B:50:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(cf.k8 r30, java.lang.String r31, cf.q7 r32, java.io.File r33, cg.c r34) {
        /*
            Method dump skipped, instruction units count: 1714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.r8.a(cf.k8, java.lang.String, cf.q7, java.io.File, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(File file, kg.c cVar, cg.c cVar2) {
        q8 q8Var;
        ArrayList arrayList;
        File file2;
        File file3;
        if (cVar2 instanceof q8) {
            q8Var = (q8) cVar2;
            int i4 = q8Var.f4683f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q8Var.f4683f = i4 - Integer.MIN_VALUE;
            } else {
                q8Var = new q8(this, cVar2);
            }
        } else {
            q8Var = new q8(this, cVar2);
        }
        Object obj = q8Var.f4681d;
        Object obj2 = bg.a.f2840a;
        int i10 = q8Var.f4683f;
        if (i10 == 0) {
            n5.y(obj);
            File file4 = new File(file, ".mchost-loader-backup");
            hg.l.u(file4);
            if (!file4.mkdirs()) {
                throw new IllegalStateException("Check failed.");
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            arrayList = new ArrayList();
            for (File file5 : fileArrListFiles) {
                if ((file5.isFile() && (hg.l.v(file5).equalsIgnoreCase("jar") || kotlin.jvm.internal.m.a(file5.getName(), ".mchost-forge1122.json"))) || (file5.isDirectory() && wf.l.W(new String[]{"libraries", "versions", ".fabric"}).contains(file5.getName()))) {
                    arrayList.add(file5);
                }
            }
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj3 = arrayList.get(i11);
                i11++;
                File file6 = (File) obj3;
                Files.move(file6.toPath(), new File(file4, file6.getName()).toPath(), new CopyOption[0]);
            }
            try {
                q8Var.f4678a = file;
                q8Var.f4679b = file4;
                q8Var.f4680c = arrayList;
                q8Var.f4683f = 1;
                if (cVar.invoke(q8Var) == obj2) {
                    return obj2;
                }
                file2 = file;
                file3 = file4;
                hg.l.u(file3);
                return vf.r.f34459a;
            } catch (Throwable th2) {
                th = th2;
                file2 = file;
                file3 = file4;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = q8Var.f4680c;
            file3 = q8Var.f4679b;
            File file7 = q8Var.f4678a;
            try {
                n5.y(obj);
                arrayList = arrayList2;
                file2 = file7;
                try {
                    hg.l.u(file3);
                    return vf.r.f34459a;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                arrayList = arrayList2;
                file2 = file7;
            }
        }
        File[] fileArrListFiles2 = file2.listFiles();
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file8 : fileArrListFiles2) {
            if (arrayList == null || !arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj4 = arrayList.get(i12);
                    i12++;
                    if (kotlin.jvm.internal.m.a(((File) obj4).getName(), file8.getName())) {
                        arrayList3.add(file8);
                        break;
                    }
                }
            }
        }
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj5 = arrayList3.get(i13);
            i13++;
            File file9 = (File) obj5;
            kotlin.jvm.internal.m.c(file9);
            hg.l.u(file9);
        }
        File[] fileArrListFiles3 = file3.listFiles();
        if (fileArrListFiles3 == null) {
            fileArrListFiles3 = new File[0];
        }
        for (File file10 : fileArrListFiles3) {
            Files.move(file10.toPath(), new File(file2, file10.getName()).toPath(), new CopyOption[0]);
        }
        hg.l.u(file3);
        throw th;
    }
}
