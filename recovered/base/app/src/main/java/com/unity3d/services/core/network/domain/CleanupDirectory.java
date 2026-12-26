package com.unity3d.services.core.network.domain;

import cf.jg;
import com.unity3d.ads.core.log.Logger;
import hg.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kb.a2;
import kotlin.jvm.internal.m;
import rg.b;
import rg.h;
import rg.l;
import rg.o;
import vf.g;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CleanupDirectory {
    private final Logger logger;

    public CleanupDirectory(Logger logger) {
        m.f(logger, "logger");
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g invoke$lambda$3(g gVar, File file) {
        m.f(gVar, "<destruct>");
        m.f(file, "file");
        return new g(Long.valueOf(((Number) gVar.f34445a).longValue() - file.length()), wf.m.B0((List) gVar.f34446b, file));
    }

    public final void invoke(File directory, int i4, long j) {
        m.f(directory, "directory");
        if (!directory.exists() || !directory.isDirectory()) {
            this.logger.debug("Directory does not exist or is not a directory: " + directory + ", nothing to clean up.");
            return;
        }
        h hVarC = l.C(hg.l.E(directory, k.f23454a), CleanupDirectory$invoke$cachedFiles$1.INSTANCE);
        rg.g gVar = new rg.g(hVarC);
        long length = 0;
        long length2 = 0;
        while (gVar.hasNext()) {
            length2 += ((File) gVar.next()).length();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rg.g gVar2 = new rg.g(hVarC);
        while (gVar2.hasNext()) {
            Object next = gVar2.next();
            if (((File) next).lastModified() + j < jCurrentTimeMillis) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            length += ((File) obj).length();
        }
        long j10 = length2 - length;
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ((File) obj2).delete();
        }
        long j11 = i4 * 1048576;
        if (j10 > j11) {
            Object obj3 = null;
            rg.k kVarI = a2.i(new o(new g(Long.valueOf(j10), t.f35060a), new b(wf.m.c0(arrayList2), new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return jg.i(Long.valueOf(((File) t10).lastModified()), Long.valueOf(((File) t11).lastModified()));
                }
            }, 2), new bf.b(8), null));
            while (kVarI.hasNext()) {
                Object next2 = kVarI.next();
                if (((Number) ((g) next2).f34445a).longValue() <= j11) {
                    obj3 = next2;
                    break;
                }
            }
            g gVar3 = (g) obj3;
            List list = arrayList2;
            if (gVar3 != null) {
                List list2 = (List) gVar3.f34446b;
                list = arrayList2;
                if (list2 != null) {
                    list = list2;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }
}
