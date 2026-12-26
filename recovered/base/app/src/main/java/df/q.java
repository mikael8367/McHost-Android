package df;

import android.os.Process;
import cf.kk;
import cf.n5;
import cf.oj;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f20117a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f20118b = new q();

    public static Object b(List list, androidx.room.h hVar, bf.b bVar, androidx.room.h hVar2, long j, af.d0 d0Var, kk kkVar) {
        return f20118b.a(list, hVar, bVar, hVar2, j, d0Var, 5000L, new c0(2, null, 0), kkVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:12:0x0039). Please report as a decompilation issue!!! */
    public static final Serializable c(List list, kg.c cVar, kotlin.jvm.internal.b0 b0Var, kg.e eVar, long j, kg.c cVar2, cg.c cVar3) {
        d0 d0Var;
        kg.c cVar4;
        long j10;
        kg.c cVar5;
        ArrayList arrayList;
        d0 d0Var2;
        kotlin.jvm.internal.b0 b0Var2;
        kg.e eVar2;
        long j11;
        kg.c cVar6;
        ArrayList arrayList2;
        if (cVar3 instanceof d0) {
            d0Var = (d0) cVar3;
            int i4 = d0Var.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d0Var.D = i4 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(cVar3);
            }
        } else {
            d0Var = new d0(cVar3);
        }
        Object obj = d0Var.C;
        bg.a aVar = bg.a.f2840a;
        int i10 = d0Var.D;
        if (i10 == 0) {
            n5.y(obj);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((Boolean) cVar.invoke(obj2)).booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
            cVar4 = cVar;
            j10 = j;
            cVar5 = cVar2;
            arrayList = arrayList3;
            d0Var2 = d0Var;
            b0Var2 = b0Var;
            eVar2 = eVar;
            if (!arrayList.isEmpty() || b0Var2.f26124a >= j10 || !((Boolean) cVar5.invoke(arrayList)).booleanValue()) {
                return arrayList;
            }
            Long l10 = new Long(250L);
            d0Var2.f19800a = cVar4;
            d0Var2.f19801b = b0Var2;
            d0Var2.f19802c = eVar2;
            d0Var2.f19803d = cVar5;
            d0Var2.f19804e = arrayList;
            d0Var2.f19805f = j10;
            d0Var2.D = 1;
            if (eVar2.invoke(l10, d0Var2) == aVar) {
                return aVar;
            }
            j11 = j10;
            cVar6 = cVar5;
            arrayList2 = arrayList;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j12 = d0Var.f19805f;
            arrayList2 = d0Var.f19804e;
            cVar6 = d0Var.f19803d;
            kg.e eVar3 = d0Var.f19802c;
            kotlin.jvm.internal.b0 b0Var3 = d0Var.f19801b;
            kg.c cVar7 = d0Var.f19800a;
            n5.y(obj);
            b0Var2 = b0Var3;
            j11 = j12;
            d0Var2 = d0Var;
            eVar2 = eVar3;
            cVar4 = cVar7;
        }
        long j13 = j11;
        b0Var2.f26124a += (long) 250;
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj3 = arrayList2.get(i11);
            i11++;
            if (((Boolean) cVar4.invoke(obj3)).booleanValue()) {
                arrayList4.add(obj3);
            }
        }
        cVar5 = cVar6;
        j10 = j13;
        arrayList = arrayList4;
        if (!arrayList.isEmpty()) {
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    public static List e(File serverDir) {
        ?? I;
        Integer num;
        int iMyPid = Process.myPid();
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        try {
            String canonicalPath = serverDir.getCanonicalPath();
            String[] list = new File("/proc").list();
            int i4 = 0;
            if (list == null) {
                list = new String[0];
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                kotlin.jvm.internal.m.c(str);
                Integer numA0 = sg.r.a0(str);
                if (numA0 != null) {
                    arrayList.add(numA0);
                }
            }
            kotlin.jvm.internal.m.c(canonicalPath);
            oj ojVar = new oj(14);
            oj ojVar2 = new oj(15);
            I = new ArrayList();
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != iMyPid && kotlin.jvm.internal.m.a(ojVar.invoke(Integer.valueOf(iIntValue)), canonicalPath) && (num = (Integer) ojVar2.invoke(Integer.valueOf(iIntValue))) != null && num.intValue() != iMyPid) {
                    I.add(obj);
                }
            }
        } catch (Throwable th2) {
            I = n5.i(th2);
        }
        boolean z2 = I instanceof vf.h;
        ?? r7 = I;
        if (z2) {
            r7 = wf.t.f35060a;
        }
        return (List) r7;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0131 A[LOOP:0: B:37:0x012b->B:39:0x0131, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object a(List list, androidx.room.h hVar, bf.b bVar, androidx.room.h hVar2, long j, af.d0 d0Var, long j10, c0 c0Var, cg.c cVar) throws Throwable {
        b0 b0Var;
        kg.e eVar;
        androidx.room.h hVar3;
        kg.e eVar2;
        long j11;
        List list2;
        kg.c cVar2;
        kg.e eVar3;
        kotlin.jvm.internal.b0 b0Var2;
        long j12;
        kg.c cVar3;
        List list3;
        kg.e eVar4;
        List list4;
        Iterator it;
        Object objC;
        if (cVar instanceof b0) {
            b0Var = (b0) cVar;
            int i4 = b0Var.H;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b0Var.H = i4 - Integer.MIN_VALUE;
            } else {
                b0Var = new b0(this, cVar);
            }
        } else {
            b0Var = new b0(this, cVar);
        }
        b0 b0Var3 = b0Var;
        Object objC2 = b0Var3.F;
        Object obj = bg.a.f2840a;
        int i10 = b0Var3.H;
        if (i10 == 0) {
            n5.y(objC2);
            kotlin.jvm.internal.b0 b0Var4 = new kotlin.jvm.internal.b0();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bVar.invoke(new Integer(((Number) it2.next()).intValue()), Boolean.FALSE);
            }
            oj ojVar = new oj(16);
            b0Var3.f19759a = list;
            b0Var3.f19760b = hVar;
            b0Var3.f19761c = bVar;
            b0Var3.f19762d = hVar2;
            b0Var3.f19763e = d0Var;
            b0Var3.f19764f = c0Var;
            b0Var3.C = b0Var4;
            b0Var3.D = j;
            b0Var3.E = j10;
            b0Var3.H = 1;
            if (c(list, hVar, b0Var4, c0Var, j, ojVar, b0Var3) != obj) {
                eVar = c0Var;
                hVar3 = hVar2;
                eVar2 = d0Var;
                j11 = j10;
                list2 = list;
                cVar2 = hVar;
                eVar3 = bVar;
                b0Var2 = b0Var4;
                j12 = j;
            }
            return obj;
        }
        if (i10 == 1) {
            j11 = b0Var3.E;
            j12 = b0Var3.D;
            b0Var2 = b0Var3.C;
            eVar = b0Var3.f19764f;
            eVar2 = b0Var3.f19763e;
            hVar3 = b0Var3.f19762d;
            eVar3 = b0Var3.f19761c;
            cVar2 = b0Var3.f19760b;
            list2 = b0Var3.f19759a;
            n5.y(objC2);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objC2);
                return objC2;
            }
            j11 = b0Var3.E;
            j12 = b0Var3.D;
            b0Var2 = b0Var3.C;
            eVar = b0Var3.f19764f;
            eVar2 = b0Var3.f19763e;
            eVar4 = b0Var3.f19761c;
            cVar3 = b0Var3.f19760b;
            list3 = b0Var3.f19759a;
            n5.y(objC2);
        }
        list4 = (List) objC2;
        if (list4.isEmpty()) {
            return wf.t.f35060a;
        }
        kg.c cVar4 = cVar3;
        eVar2.invoke(list4, new Long(b0Var2.f26124a));
        it = list4.iterator();
        while (it.hasNext()) {
            eVar4.invoke(new Integer(((Number) it.next()).intValue()), Boolean.TRUE);
        }
        b0Var2.f26124a = 0L;
        oj ojVar2 = new oj(17);
        b0Var3.f19759a = null;
        b0Var3.f19760b = null;
        b0Var3.f19761c = null;
        b0Var3.f19762d = null;
        b0Var3.f19763e = null;
        b0Var3.f19764f = null;
        b0Var3.C = null;
        b0Var3.D = j12;
        b0Var3.E = j11;
        b0Var3.H = 3;
        List list5 = list3;
        objC = c(list5, cVar4, b0Var2, eVar, j11, ojVar2, b0Var3);
        if (objC != obj) {
            return obj;
        }
        return objC;
        bf.p pVar = new bf.p(hVar3, 3);
        b0Var3.f19759a = list2;
        b0Var3.f19760b = cVar2;
        b0Var3.f19761c = eVar3;
        b0Var3.f19762d = null;
        b0Var3.f19763e = eVar2;
        b0Var3.f19764f = eVar;
        b0Var3.C = b0Var2;
        b0Var3.D = j12;
        b0Var3.E = j11;
        b0Var3.H = 2;
        kg.c cVar5 = cVar2;
        List list6 = list2;
        objC2 = c(list6, cVar5, b0Var2, eVar, j12 + 25000, pVar, b0Var3);
        cVar3 = cVar5;
        if (objC2 != obj) {
            kg.e eVar5 = eVar3;
            list3 = list6;
            eVar4 = eVar5;
            list4 = (List) objC2;
            if (list4.isEmpty()) {
                return wf.t.f35060a;
            }
            kg.c cVar6 = cVar3;
            eVar2.invoke(list4, new Long(b0Var2.f26124a));
            it = list4.iterator();
            while (it.hasNext()) {
                eVar4.invoke(new Integer(((Number) it.next()).intValue()), Boolean.TRUE);
            }
            b0Var2.f26124a = 0L;
            oj ojVar3 = new oj(17);
            b0Var3.f19759a = null;
            b0Var3.f19760b = null;
            b0Var3.f19761c = null;
            b0Var3.f19762d = null;
            b0Var3.f19763e = null;
            b0Var3.f19764f = null;
            b0Var3.C = null;
            b0Var3.D = j12;
            b0Var3.E = j11;
            b0Var3.H = 3;
            List list7 = list3;
            objC = c(list7, cVar6, b0Var2, eVar, j11, ojVar3, b0Var3);
            if (objC != obj) {
                return objC;
            }
        }
        return obj;
    }

    public o d(String url, String str, String str2) throws IOException {
        byte[] bytes;
        String str3;
        int iIntValue;
        kotlin.jvm.internal.m.f(url, "url");
        HttpUrl.f28952k.getClass();
        HttpUrl httpUrlC = HttpUrl.Companion.c(url);
        int i4 = httpUrlC.f28958e;
        String str4 = httpUrlC.f28957d;
        if (!kotlin.jvm.internal.m.a(httpUrlC.f28954a, "http") || httpUrlC.f28955b.length() != 0 || httpUrlC.f28956c.length() != 0 || httpUrlC.f28961h != null) {
            throw new IllegalArgumentException("Router must use a private local HTTP endpoint.");
        }
        InetAddress[] allByName = InetAddress.getAllByName(str4);
        kotlin.jvm.internal.m.c(allByName);
        if (allByName.length != 0) {
            for (InetAddress address : allByName) {
                kotlin.jvm.internal.m.f(address, "address");
                byte[] address2 = address.getAddress();
                kotlin.jvm.internal.m.e(address2, "getAddress(...)");
                ArrayList arrayList = new ArrayList(address2.length);
                for (byte b10 : address2) {
                    arrayList.add(Integer.valueOf(b10 & 255));
                }
                if (arrayList.size() == 4 && (((Number) arrayList.get(0)).intValue() == 10 || ((((Number) arrayList.get(0)).intValue() == 172 && 16 <= (iIntValue = ((Number) arrayList.get(1)).intValue()) && iIntValue < 32) || (((Number) arrayList.get(0)).intValue() == 192 && ((Number) arrayList.get(1)).intValue() == 168)))) {
                }
            }
            if (str2 != null) {
                for (int i10 = 0; i10 < str2.length(); i10++) {
                    char cCharAt = str2.charAt(i10);
                    if (cCharAt == '\r' || cCharAt == '\n') {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
            }
            if (str != null) {
                bytes = str.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            Socket socket = new Socket();
            try {
                socket.setSoTimeout(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                socket.connect(new InetSocketAddress((InetAddress) wf.l.I(allByName), i4), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(httpUrlC.b());
                String strD = httpUrlC.d();
                if (strD != null) {
                    str3 = '?' + strD;
                    if (str3 == null) {
                        str3 = "";
                    }
                } else {
                    str3 = "";
                }
                sb2.append(str3);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str == null ? "GET" : "POST");
                sb3.append(' ' + string + " HTTP/1.1\r\n");
                sb3.append("Host: " + str4 + ':' + i4 + "\r\nConnection: close\r\nAccept-Encoding: identity\r\n");
                if (bytes != null) {
                    sb3.append("Content-Type: text/xml; charset=utf-8\r\nContent-Length: " + bytes.length + "\r\n");
                }
                if (str2 != null) {
                    sb3.append("SOAPAction: \"" + str2 + "\"\r\n");
                }
                sb3.append("\r\n");
                String string2 = sb3.toString();
                OutputStream outputStream = socket.getOutputStream();
                byte[] bytes2 = string2.getBytes(sg.a.f32173b);
                kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                outputStream.write(bytes2);
                if (bytes != null) {
                    outputStream.write(bytes);
                }
                outputStream.flush();
                vf.g gVarB = a0.b(new BufferedInputStream(socket.getInputStream()));
                socket.close();
                return new o(((Number) gVarB.f34445a).intValue(), (String) gVarB.f34446b);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(socket, th2);
                    throw th3;
                }
            }
        }
        throw new IllegalArgumentException("Router endpoint is not on a private network.");
    }
}
