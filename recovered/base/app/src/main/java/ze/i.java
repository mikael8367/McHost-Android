package ze;

import cf.pj;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f37323d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f37320a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wg.h f37321b = pj.c(32, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wg.h f37322c = pj.c(-1, 6, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicLong f37324e = new AtomicLong();

    public static void a(xe.g config, String str, String str2, String str3, String str4, int i4, List list, int i10, String str5, String str6, String str7, int i11) {
        String run;
        int iNextIndex;
        String str8;
        String strS0;
        String text = (i11 & 8) != 0 ? "" : str3;
        if ((i11 & 16) != 0) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            run = string;
        } else {
            run = str4;
        }
        int i12 = (i11 & 32) != 0 ? -1 : i4;
        int i13 = i11 & 64;
        List listI0 = wf.t.f35060a;
        List list2 = i13 != 0 ? listI0 : list;
        int length = 0;
        int i14 = (i11 & 128) != 0 ? 0 : i10;
        String str9 = (i11 & 256) != 0 ? null : str5;
        String str10 = (i11 & 512) != 0 ? null : str6;
        String str11 = (i11 & 1024) != 0 ? null : str7;
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(run, "run");
        m mVar = m.f37368a;
        String strC = m.c(text, str2);
        a8.g gVar = ff.f.f21752a;
        ff.f.n(config, strC, str, i14);
        List listJ0 = wf.m.J0(CommonGatewayClient.CODE_400, list2);
        ListIterator listIterator = listJ0.listIterator(listJ0.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (sg.k.e0((String) listIterator.previous(), "Server thread dump", false)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int iMin = iNextIndex < 0 ? 0 : Math.min(listJ0.size(), iNextIndex + 70);
        if (iNextIndex >= 0) {
            List listSubList = listJ0.subList(iNextIndex, iMin);
            ArrayList arrayList = new ArrayList();
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                String strD = m.d((String) it.next());
                if (strD != null) {
                    arrayList.add(strD);
                }
            }
            listI0 = wf.m.I0(arrayList, 40);
        }
        List listSubList2 = listJ0.subList(iMin, listJ0.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listSubList2.iterator();
        while (it2.hasNext()) {
            String strD2 = m.d((String) it2.next());
            if (strD2 != null) {
                arrayList2.add(strD2);
            }
        }
        Iterator it3 = listI0.iterator();
        while (it3.hasNext()) {
            byte[] bytes = ((String) it3.next()).getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            length += bytes.length + 1;
        }
        if (length > 8000) {
            strS0 = sg.k.T0(8000, wf.m.s0(listI0, "\n", null, null, null, 62));
            str8 = strC;
        } else {
            wf.k kVar = new wf.k();
            Iterator it4 = new sg.f(arrayList2).iterator();
            while (true) {
                ListIterator listIterator2 = (ListIterator) ((v0.c0) it4).f33910b;
                if (!listIterator2.hasPrevious()) {
                    str8 = strC;
                    break;
                }
                String str12 = (String) listIterator2.previous();
                byte[] bytes2 = str12.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                int length2 = bytes2.length + 1;
                str8 = strC;
                if (kVar.f35058c + listI0.size() >= 60 || (length = length + length2) > 8000) {
                    break;
                }
                kVar.addFirst(str12);
                strC = str8;
            }
            strS0 = wf.m.s0(wf.m.A0(kVar, listI0), "\n", null, null, null, 62);
        }
        if (f37321b.f(new h(config, str8, str, run, i12, strS0, i14, str9, str10, str11 != null ? sg.k.T0(128, str11) : null, 0L, null, 3072)) instanceof wg.n) {
            f37324e.incrementAndGet();
        }
    }

    public static void b(i iVar, xe.g config, String str, String run, int i4, String str2, long j, int i10) {
        String str3 = (i10 & 16) != 0 ? null : str2;
        long j10 = (i10 & 32) != 0 ? 0L : j;
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(run, "run");
        if (!n0.f37397d.contains(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (str.equals("SERVER_START_OBSERVED")) {
            a8.g gVar = ff.f.f21752a;
            ff.f.m(config, "running", j10);
        } else if (str.equals("SERVER_RUNNING_60S")) {
            a8.g gVar2 = ff.f.f21752a;
            ff.f.m(config, "running_60s", 0L);
        }
        f37321b.f(new h(config, str, str.equals("SERVER_START_ATTEMPT") ? "START_JVM" : "RUNNING", run, 0, null, i4, null, null, str3, j10, null, 2480));
    }

    public final synchronized void c(xe.g config, String run, boolean z2, int i4) {
        try {
            kotlin.jvm.internal.m.f(config, "config");
            kotlin.jvm.internal.m.f(run, "run");
            if (z2) {
                f37323d = run;
                b(this, config, "SERVER_START_ATTEMPT", run, i4, null, 0L, 48);
            } else if (!kotlin.jvm.internal.m.a(f37323d, run)) {
                return;
            } else {
                f37323d = null;
            }
            f37322c.f(new h(config, "UNCLEAN_EXIT", z2 ? "BEGIN" : "END", run, 0, null, i4, null, null, null, 0L, null, 4016));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
